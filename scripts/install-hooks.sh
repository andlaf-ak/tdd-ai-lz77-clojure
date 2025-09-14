#!/bin/bash

echo "Installing Git hooks..."

# Create .git/hooks directory if it doesn't exist
mkdir -p .git/hooks

# Copy pre-commit hook
cp .githooks/pre-commit .git/hooks/pre-commit
chmod +x .git/hooks/pre-commit

echo "✅ Git hooks installed successfully!"
echo "The pre-commit hook will now:"
echo "  1. Format code automatically"
echo "  2. Run all checks (tests, formatting, linting)"
echo ""
echo "To skip hooks temporarily, use: git commit --no-verify"