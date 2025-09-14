(ns tdd-ai-lz77-clojure.lz77-test
  (:require [clojure.test :refer [deftest is testing]]
            [tdd-ai-lz77-clojure.lz77 :as lz77]))

(deftest lz77-compress-test
  (testing "Empty input returns empty output"
    (is (= [] (lz77/lz77-compress ""))))

  (testing "Single character input returns literal token (0, 0, character)"
    (is (= [[0 0 \a]] (lz77/lz77-compress "a"))))

  (testing "Two different characters return two literal tokens"
    (is (= [[0 0 \a] [0 0 \b]] (lz77/lz77-compress "ab")))))

#_(deftest lz77-roundtrip-test
    (testing "Roundtrip compression and decompression"
      (let [tongue-twister "She sells seashells by the seashore. The shells she sells are surely seashells. So if she sells shells on the seashore, I'm sure she sells seashore shells. Peter Piper picked a peck of pickled peppers. A peck of pickled peppers Peter Piper picked. If Peter Piper picked a peck of pickled peppers, where's the peck of pickled peppers Peter Piper picked? How much wood would a woodchuck chuck if a woodchuck could chuck wood? He would chuck, he would, as much as he could, and chuck as much wood as a woodchuck would if a woodchuck could chuck wood."
            lorem-ipsum "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum. Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo."
            test-strings [tongue-twister lorem-ipsum]]

        (doseq [text test-strings]
          (let [compressed (lz77/lz77-compress text)
                decompressed (lz77/lz77-decompress compressed)]
            (testing (str "Roundtrip for text of length " (count text))
              (is (= text decompressed) "Decompressed text should match original")
              (is (< (count compressed) (count text)) "Compressed size should be smaller than original")))))))