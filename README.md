# Detekt for PHP

![Build](https://github.com/ImSuperlative/intellij-detekt-php/workflows/Build/badge.svg)
[![Version](https://img.shields.io/jetbrains/plugin/v/MARKETPLACE_ID.svg)](https://plugins.jetbrains.com/plugin/MARKETPLACE_ID)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/MARKETPLACE_ID.svg)](https://plugins.jetbrains.com/plugin/MARKETPLACE_ID)

<!-- Plugin description -->
A simple PhpStorm plugin that flags complex PHP code. Built to provide a fast feedback loop for users or AI-assisted development — so tools like Claude, Copilot, and Cursor can write cleaner, more maintainable code. No external dependencies required.

### Inspections

| Inspection                | Default   | What it checks                                             |
|---------------------------|-----------|------------------------------------------------------------|
| **Cyclomatic Complexity** | 10        | Independent execution paths through a method               |
| **Cognitive Complexity**  | 15        | How hard a method is to understand (SonarSource algorithm) |
| **Method Too Long**       | 30 lines  | Method length by lines of code or statement count          |
| **Too Many Parameters**   | 6 / 6     | Parameter count for functions and constructors             |
| **Nested Block Depth**    | 3         | Deeply nested control structures                           |
| **Too Many Methods**      | 15 (off)  | Method count per class                                     |
| **Class Too Large**       | 300 lines | Class size by lines of code or statement count             |
| **Complex Condition**     | 3         | Logical operators in a single condition                    |
| **Loop Jump Statements**  | 1         | break/continue statements per loop                         |
| **Return Count**          | 3         | return statements per function                             |
| **Throws Count**          | 2 (off)   | throw statements per function                              |

### Features

- **11 complexity inspections** — all running natively on PhpStorm's PHP parser
- **`detekt-php.json` config file** — share thresholds across your team via version control, with full JSON Schema autocompletion
- **Per-rule file excludes** — skip tests, migrations, or generated code globally or per inspection
- **Configurable thresholds** — tune every inspection via the config file or the IDE settings UI
- **Zero dependencies** — no PHPMD, PHPCS, Composer, or external CLI tools needed

### Inspired by

This plugin takes inspiration from the best static analysis tools across ecosystems:

- [detekt](https://detekt.dev) (Kotlin) — rule design, configuration structure, and overall approach
- [PHPMD](https://phpmd.org) — cyclomatic complexity, method length, class size, and parameter count rules
- [PHP_CodeSniffer](https://github.com/PHPCSStandards/PHP_CodeSniffer) — nesting depth metrics
- [tomasvotruba/cognitive-complexity](https://github.com/TomasVotruba/cognitive-complexity) — cognitive complexity for PHP (PHPStan extension)
- [SonarSource](https://www.sonarsource.com/docs/CognitiveComplexity.pdf) — the cognitive complexity algorithm specification
<!-- Plugin description end -->

## Configuration

Create a `detekt-php.json` in your project root. The plugin provides full [JSON Schema](https://github.com/ImSuperlative/intellij-detekt-php/blob/main/src/main/resources/schemas/detekt-php.schema.json) support with autocompletion and validation.

```json
{
  "exclude": {
    "paths": ["vendor/**", "*.generated.php"],
    "rules": {
      "CyclomaticComplexity": ["tests/**"],
      "ReturnCount": ["tests/**", "database/migrations/**"]
    }
  },
  "CyclomaticComplexity": {
    "threshold": 10
  },
  "CognitiveComplexity": {
    "threshold": 15
  },
  "MethodTooLong": {
    "threshold": 30,
    "countByLines": true
  },
  "TooManyParameters": {
    "functionThreshold": 6,
    "constructorThreshold": 8,
    "ignoreDefaultParameters": true
  },
  "NestedBlockDepth": {
    "threshold": 3
  },
  "TooManyMethods": {
    "active": false,
    "threshold": 15,
    "ignorePrivate": false
  },
  "ClassTooLarge": {
    "threshold": 300,
    "countByLines": true
  },
  "ComplexCondition": {
    "threshold": 3
  },
  "LoopWithTooManyJumpStatements": {
    "maxJumpCount": 1
  },
  "ReturnCount": {
    "maxReturnCount": 3
  },
  "ThrowsCount": {
    "active": false,
    "maxThrowCount": 2
  }
}
```

The config file overrides IDE inspection settings and can be committed to version control as the team-shared source of truth.

### Excludes

- **`exclude.paths`** — glob patterns to skip for all inspections
- **`exclude.rules`** — per-rule glob patterns (additive with paths)
- **`"active": false`** — disable any inspection entirely

### Options

| Option                    | Inspections                  | Description                                 |
|---------------------------|------------------------------|---------------------------------------------|
| `countByLines`            | MethodTooLong, ClassTooLarge | Count lines of code (default) or statements |
| `ignoreDefaultParameters` | TooManyParameters            | Skip parameters with default values         |
| `ignorePrivate`           | TooManyMethods               | Skip private methods when counting          |
| `constructorThreshold`    | TooManyParameters            | Separate threshold for `__construct`        |

## Installation

- Using the IDE built-in plugin system:

  <kbd>Settings</kbd> > <kbd>Plugins</kbd> > <kbd>Marketplace</kbd> > <kbd>Search for "Detekt for PHP"</kbd> > <kbd>Install</kbd>

- Manually:

  Download the [latest release](https://github.com/ImSuperlative/intellij-detekt-php/releases/latest) and install it using
  <kbd>Settings</kbd> > <kbd>Plugins</kbd> > <kbd>Gear icon</kbd> > <kbd>Install plugin from disk...</kbd>
