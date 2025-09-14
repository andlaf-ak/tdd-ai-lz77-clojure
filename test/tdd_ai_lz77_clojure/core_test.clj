(ns tdd-ai-lz77-clojure.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [tdd-ai-lz77-clojure.core :as core]))

(deftest main-test
  (testing "Main function exists and can be called"
    (is (nil? (core/-main)))))