(ns tdd-ai-lz77-clojure.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [tdd-ai-lz77-clojure.core :as core]))

(deftest lz77-compress-test
  (testing "Empty input returns empty output"
    (is (= [] (core/lz77-compress "")))))