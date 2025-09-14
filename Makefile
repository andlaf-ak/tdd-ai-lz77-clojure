.PHONY: build run test check check-format format lint scan clean dev-setup install-hooks help

help:
	@echo "Available targets:"
	@echo "  build   - Compile the project"
	@echo "  run     - Run the application"
	@echo "  test    - Run tests"
	@echo "  check   - Run all checks (test, check-format, scan)"
	@echo "  check-format - Check code formatting using cljfmt"
	@echo "  format  - Fix code formatting issues"
	@echo "  lint    - Lint code using clj-kondo and eastwood"
	@echo "  scan    - Static code analysis (lint + kibit)"
	@echo "  clean   - Clean build artifacts"
	@echo "  dev-setup - Install all development requirements and Git hooks"
	@echo "  install-hooks - Install Git pre-commit hooks"

build:
	lein compile

run:
	lein run

test:
	@if lein test; then \
		echo "✅ All tests passed!"; \
	else \
		echo "❌ Tests failed!"; \
		exit 1; \
	fi

check: test check-format scan
	@echo "All checks completed!"

check-format:
	lein cljfmt check
	@echo "To fix formatting issues, run: make format"

format:
	lein cljfmt fix

lint:
	@echo "Running clj-kondo..."
	@if command -v clj-kondo >/dev/null 2>&1; then \
		clj-kondo --lint src test; \
	else \
		echo "clj-kondo not installed. Install with: brew install clj-kondo"; \
	fi
	@echo "Running eastwood..."
	lein eastwood

scan: lint
	@echo "Running kibit analysis..."
	lein kibit

clean:
	lein clean

dev-setup:
	@echo "Installing development requirements..."
	@echo "Installing Java (OpenJDK)..."
	brew install openjdk
	@echo "Installing Leiningen..."
	brew install leiningen
	@echo "Installing clj-kondo..."
	brew install borkdude/brew/clj-kondo
	@echo "Installing dependencies..."
	lein deps
	@echo "Installing Git hooks..."
	./scripts/install-hooks.sh
	@echo "Development setup complete!"
	@echo "Verify installation with:"
	@echo "  java -version"
	@echo "  lein version"
	@echo "  clj-kondo --version"

install-hooks:
	./scripts/install-hooks.sh