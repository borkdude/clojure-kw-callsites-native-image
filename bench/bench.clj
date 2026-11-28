(ns bench
  (:require [criterium.core :as c]))

(defrecord R [a b])

(defn kw-invoke [m] (:a m))

(defn kw-get [m] (get m :a))

(defn run [label f x]
  (let [mean (-> (c/quick-benchmark* (fn [] (f x)) {}) :mean first)]
    (println (format "%-22s %6.2f ns" label (* 1e9 mean)))))

(defn -main [& _]
  (println "Clojure" (clojure-version)
           "direct-linking" (System/getProperty "clojure.compiler.direct-linking"))
  (let [r (->R 1 2)
        m {:a 1 :b 2}]
    (run "(:a record)" kw-invoke r)
    (run "(get record :a)" kw-get r)
    (run "(:a map)" kw-invoke m)
    (run "(get map :a)" kw-get m)))
