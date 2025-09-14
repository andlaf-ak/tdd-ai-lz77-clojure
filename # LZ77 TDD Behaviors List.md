# LZ77 TDD Behaviors List

## Core Behaviors

### Basic Input/Output
- **A.** Empty input returns empty output
- **B.** Single character input returns literal token `(0, 0, character)`
- **C.** Two different characters return two literal tokens
- **D.** Two identical consecutive characters return literal then match token

### Simple Matching
- **E.** Three identical characters produce appropriate match token
- **F.** Pattern "ABAB" produces match reference for second "AB"
- **G.** Non-matching sequence followed by match handles both correctly
- **H.** Match at maximum search buffer distance is found

### Buffer Management
- **I.** Search buffer respects maximum size limit (sliding window)
- **J.** Look-ahead buffer respects maximum size limit
- **K.** Matches cannot extend beyond look-ahead buffer size
- **L.** Search buffer slides correctly as encoding progresses

### Match Optimization
- **M.** Longest match is always preferred over shorter matches
- **N.** Nearest match is chosen when multiple matches of same length exist
- **O.** Overlapping matches into look-ahead buffer work correctly (e.g., "AAAA")
- **P.** Match can reference pattern that includes itself (self-referential)

### Token Structure
- **Q.** Tokens contain correct `(offset, length, next_character)` format
- **R.** Offset correctly represents distance from current position
- **S.** Length correctly represents matched string length
- **T.** Next character after match is correctly included in token

### Edge Cases
- **U.** Repeating patterns with partial matches work correctly
- **V.** Very long repeated sequences produce optimal tokens
- **W.** Worst-case input (no matches) produces all literal tokens
- **X.** Patterns at buffer boundaries are handled correctly

### Integration
- **Y.** Encoded output can be decoded to match original input
- **Z.** Algorithm handles all ASCII characters including special characters