(ns build
  (:require [clojure.tools.build.api :as b]))

(def class-dir "target/classes")
(def uber-file "target/repro.jar")

(defn clean [_]
  (b/delete {:path "target"}))

(defn uber [{:keys [aliases]}]
  (clean nil)
  (let [basis (b/create-basis {:project "deps.edn" :aliases aliases})]
    (b/copy-dir {:src-dirs ["resources"] :target-dir class-dir})
    (b/javac {:basis basis :src-dirs ["src-java"] :class-dir class-dir})
    ;; default compiler settings, no direct linking
    (b/compile-clj {:basis basis :ns-compile '[repro.core] :class-dir class-dir})
    (b/uber {:class-dir class-dir :uber-file uber-file :basis basis
             :main 'repro.core})))
