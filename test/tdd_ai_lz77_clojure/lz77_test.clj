(ns tdd-ai-lz77-clojure.lz77-test
  (:require [clojure.test :refer [deftest is testing]]
            [tdd-ai-lz77-clojure.lz77 :as lz77]))

(deftest lz77-compress-test
  (testing "Empty input returns empty output"
    (is (= [] (lz77/lz77-compress ""))))

  (testing "Single character input returns literal token (0, 0, character)"
    (is (= [[0 0 \a]] (lz77/lz77-compress "a"))))

  (testing "Two different characters return two literal tokens"
    (is (= [[0 0 \a] [0 0 \b]] (lz77/lz77-compress "ab"))))

  (testing "Two identical consecutive characters return literal then match token"
    (is (= [[0 0 \a] [1 1 \a]] (lz77/lz77-compress "aa"))))

  (testing "Three identical consecutive characters produce appropriate match token"
    (is (= [[0 0 \a] [1 2 \a]] (lz77/lz77-compress "aaa")))))