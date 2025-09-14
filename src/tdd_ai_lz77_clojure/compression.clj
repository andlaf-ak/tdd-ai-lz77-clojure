(ns tdd-ai-lz77-clojure.compression
  "LZ77 compression implementation.")

(defn lz77-compress
  "Compress input string using LZ77 algorithm."
  [input]
  (if (empty? input)
    []
    (loop [i 0
           result []]
      (if (>= i (count input))
        result
        (let [current-char (nth input i)]
          (if (and (pos? i) (= current-char (nth input (dec i))))
            ;; Found a match with the previous character
            (recur (inc i) (conj result [1 1 current-char]))
            ;; No match, create literal token
            (recur (inc i) (conj result [0 0 current-char]))))))))