(ns tdd-ai-lz77-clojure.lz77
  "LZ77 compression algorithm implementation."
  (:require [tdd-ai-lz77-clojure.compression :as compression]
            [tdd-ai-lz77-clojure.decompression :as decompression]))

(defn lz77-compress
  "Compress input string using LZ77 algorithm."
  [input]
  (compression/lz77-compress input))

(defn lz77-decompress
  "Decompress LZ77 compressed tokens back to original string."
  [tokens]
  (decompression/lz77-decompress tokens))