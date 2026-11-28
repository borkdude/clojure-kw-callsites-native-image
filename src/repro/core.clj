(ns repro.core
  (:gen-class))

(defn lookup [m] (:a m))

(defn -main [& _]
  (println "Clojure" (clojure-version))
  (println (lookup {:a 1})))
