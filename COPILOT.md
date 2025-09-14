# GitHub Copilot Instructions for Clojure Projects

## Canonical Rules for a Clojure Project

1. **Project Structure**
   - Source code in `src/<project_namespace>/`
   - Tests in `test/<project_namespace>/`
   - Use `project.clj` for dependencies and build configuration
   - Use namespaces that match folder structure
   - Keep functions pure and data immutable
   - Prefer small, composable functions
   - Document public functions with docstrings
   - Use idiomatic Clojure (avoid Java interop unless necessary)
   - Format code with two spaces for indentation
   - Use Leiningen (`lein`) for building, testing, and running

2. **Version Control**
   - Commit early and often
   - Write clear, descriptive commit messages
   - Ignore build artifacts and environment files in `.gitignore`

3. **Testing**
   - Place unit tests in `test/`
   - Use `clojure.test` for writing tests
   - Name test namespaces with `*_test.clj`
   - Run tests with `lein test`

---

## Strict TDD Instructions

### TDD Cycle: Red, Green, Refactor

#### 1. **Red Phase**
- Write a failing test that describes the desired behavior
- Ensure the test fails for the expected reason
- Do not write any implementation code yet

#### 2. **Green Phase**
- Write the minimum code necessary to make the test pass
- Avoid over-engineering or adding extra features
- Run all tests to confirm the new test passes

#### 3. **Refactor Phase**
- Clean up the code without changing its behavior
- Remove duplication, improve readability, and optimize
- Ensure all tests still pass after refactoring
- Commit changes with a message indicating refactor

---

## Example Workflow

1. Add a new test in `test/<project_namespace>/core_test.clj`
2. Run `lein test` to see it fail (Red)
3. Implement the minimal code in `src/<project_namespace>/core.clj` (Green)
4. Run `lein test` to confirm it passes
5. Refactor code and tests for clarity and maintainability (Refactor)
6. Run `lein test` again to ensure all tests pass
7. Repeat the cycle for each new feature or bug fix

---

## Additional Tips
- Use REPL for interactive development and quick feedback
- Keep functions small and focused
- Write tests for edge cases and error conditions
- Use mocks/stubs for external dependencies
- Review code for idiomatic Clojure practices

---

_These instructions are designed to help you use GitHub Copilot and strict TDD to build robust, maintainable Clojure projects._
