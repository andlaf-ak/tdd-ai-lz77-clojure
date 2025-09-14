(ns tdd-ai-lz77-clojure.lz77-test
  (:require [clojure.test :refer [deftest is testing]]
            [tdd-ai-lz77-clojure.lz77 :as lz77]))

(deftest lz77-compress-test
  (testing "Empty input returns empty output"
    (is (= [] (lz77/lz77-compress ""))))
  
  (testing "Single character input returns literal token (0, 0, character)"
    (is (= [[0 0 \a]] (lz77/lz77-compress "a")))))