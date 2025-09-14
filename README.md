# TDD AI LZ77 Clojure

A Test-Driven Development implementation of the LZ77 compression algorithm in Clojure.

## Requirements

### Runtime Requirements
- **Java 8+** - Required for Clojure runtime
- **Clojure 1.11.1+** - Functional programming language

### Build Tools
- **Leiningen** - Build automation and dependency management
  - Install via Homebrew: `brew install leiningen`
  - Or download from: https://leiningen.org/

### Development Tools (Optional but Recommended)
- **clj-kondo** - Clojure linter for static analysis
  - Install via Homebrew: `brew install clj-kondo`
  - Used by `make lint` and `make scan` targets

## Installation

1. **Install Java** (if not already installed):
   ```bash
   brew install openjdk
   ```

2. **Install Leiningen**:
   ```bash
   brew install leiningen
   ```

3. **Install clj-kondo** (optional):
   ```bash
   brew install borkdude/brew/clj-kondo
   ```

4. **Verify installation**:
   ```bash
   lein version
   java -version
   clj-kondo --version  # if installed
   ```

## Project Structure

```
tdd-ai-lz77-clojure/
├── project.clj           # Project configuration and dependencies
├── Makefile             # Build automation
├── src/
│   └── tdd_ai_lz77_clojure/
│       └── core.clj     # Main application code
├── test/
│   └── tdd_ai_lz77_clojure/
│       └── core_test.clj # Test files
└── target/              # Compiled output (generated)
```

## Available Commands

Run `make help` to see all available targets:

- `make build` - Compile the project
- `make run` - Run the application
- `make test` - Run tests
- `make check` - Run all checks (test, check-format, scan)
- `make check-format` - Check code formatting using cljfmt
- `make format` - Fix code formatting issues
- `make lint` - Lint code using clj-kondo and eastwood
- `make scan` - Static code analysis (lint + kibit)
- `make clean` - Clean build artifacts
- `make dev-setup` - Install all development requirements and Git hooks
- `make install-hooks` - Install Git pre-commit hooks

## Getting Started

### Quick Setup
1. Clone the repository
2. Run: `make dev-setup` (installs all requirements and Git hooks)
3. Run tests: `make test`
4. Run the application: `make run`

### Manual Setup
1. Clone the repository
2. Install requirements (see Installation section)
3. Install Git hooks: `make install-hooks`
4. Run tests: `make test`
5. Run the application: `make run`

## Development Workflow

1. **Run all checks**: `make check`
2. **Format code**: `make format`
3. **Run tests**: `make test`
4. **Run static analysis**: `make scan`

## Git Hooks

The project includes pre-commit hooks that automatically:
1. Format code using `make format`
2. Run all checks using `make check`

Install with: `make install-hooks`

To skip hooks temporarily: `git commit --no-verify`

## Dependencies

### Runtime Dependencies
- `org.clojure/clojure "1.11.1"` - Core Clojure library

### Development Dependencies (Leiningen Plugins)
- `lein-cljfmt "0.9.2"` - Code formatting
- `jonase/eastwood "1.4.2"` - Clojure linter
- `lein-kibit "0.1.8"` - Static code analyzer

All dependencies are automatically managed by Leiningen and defined in `project.clj`.