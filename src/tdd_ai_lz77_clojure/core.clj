(ns tdd-ai-lz77-clojure.core
  (:require [tdd-ai-lz77-clojure.lz77 :as lz77])
  (:gen-class))

(defn -main
  "Main entry point for LZ77 compression application."
  [& _args]
  (println "LZ77 Compression Tool")
  (println "Example compression:")
  (println "Input: \"a\"")
  (println "Output:" (lz77/lz77-compress "a")))