(ns tdd-ai-lz77-clojure.lz77
  "LZ77 compression algorithm implementation.")

(defn lz77-compress
  "Compress input string using LZ77 algorithm."
  [input]
  (if (empty? input)
    []
    (mapv (fn [char] [0 0 char]) input)))

(defn lz77-decompress
  "Decompress LZ77 compressed tokens back to original string."
  [tokens]
  nil)