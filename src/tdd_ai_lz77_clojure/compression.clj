(ns tdd-ai-lz77-clojure.compression
  "LZ77 compression implementation.")

(defn- find-match-length
  "Find the length of consecutive matching characters starting from position i."
  [input i]
  (loop [len 1]
    (let [current-pos (+ i len)
          prev-pos (dec current-pos)]
      (if (and (< current-pos (count input))
               (= (nth input current-pos) (nth input prev-pos)))
        (recur (inc len))
        len))))

(defn- matches-previous-char?
  "Check if character at position i matches the previous character."
  [input i]
  (and (pos? i)
       (= (nth input i) (nth input (dec i)))))

(defn- create-literal-token
  "Create a literal token for the given character."
  [char]
  [0 0 char])

(defn- create-match-token
  "Create a match token with offset 1 and given length and character."
  [length char]
  [1 length char])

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
          (if (matches-previous-char? input i)
            (let [match-length (find-match-length input i)]
              (recur (+ i match-length)
                     (conj result (create-match-token match-length current-char))))
            (recur (inc i)
                   (conj result (create-literal-token current-char)))))))))