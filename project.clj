(defproject tdd-ai-lz77-clojure "0.1.0-SNAPSHOT"
  :description "A TDD implementation of LZ77 compression algorithm in Clojure"
  :url "http://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.11.1"]]
  :plugins [[lein-cljfmt "0.9.2"]
            [jonase/eastwood "1.4.2"]
            [lein-kibit "0.1.8"]]
  :eastwood {:exclude-linters [:no-ns-form-found]}
  :main ^:skip-aot tdd-ai-lz77-clojure.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})