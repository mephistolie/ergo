# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this
repository.

## Project Overview

Ergo is a Kotlin Multiplatform VPN / Proxy client targeting Android, built with Compose Multiplatform.
Core is (sing-box)[https://github.com/SagerNet/sing-box].
The project uses Gradle as its build system with Kotlin DSL.

**Package:** `proxy.ergo`
**Application ID:** `proxy.ergo`

## Build Commands

### Build Android Application
```shell
# macOS/Linux
./gradlew :composeApp:assembleDebug

# Windows
.\gradlew.bat :composeApp:assembleDebug
```

### Common Build Tasks
- `./gradlew build` - Assembles and tests the project
- `./gradlew clean` - Deletes the build directory
- `./gradlew assemble` - Assembles main outputs for all variants

## Testing Commands

### Run All Tests
```shell
./gradlew test
```

### Run Specific Test Variants
- `./gradlew testDebugUnitTest` - Run unit tests for debug build
- `./gradlew testReleaseUnitTest` - Run unit tests for release build

### Android Instrumentation Tests
- `./gradlew connectedAndroidTest` - Runs tests on connected devices
- `./gradlew connectedDebugAndroidTest` - Runs debug tests on connected devices

## Code Quality

### Kotlin formatting rules
- Use tab size `2` in all files.
- Maximum line length: 80 characters. If a line is longer, break it into multiple lines with logical 
expression splitting.
- In multi-line argument lists, parameter lists, collections, and annotations, a trailing comma is
required.
- Each file ends with empty line.
- Prefer Kotlin features and constructs over manual.
- Avoid deeply nested let/run/also chains; if an expression becomes hard to read, expand it into a
regular `if`/`when`.
- Constant and enum naming uses `PascalCase`.
- Annotations should be on separate line.
- Use explicit backing fields if suitable.
- Sealed interfaces should be preferred over sealed classes.
- Sealed inheritors usually should be placed in parent body. Parent name used as prefix to give
context, child name only defines specificity (e.g. `DnsServer.Https`). However if it's more readable
as separated classes, prefer that style.
- Class / interface body starts with empty line. Separate its properties by empty line, but
logically coupled can be grouped. Class constructor **doesn't contain empty lines** in common case.
Exception is serialized models. In this case 
- Companion object must be placed at end of the class / interface body.
- Prefer comprehensive objects naming still not too big.
- Do not use name for companion object.
- Always specify class of properties and functions without brackets.
- Always use named arguments in constructor calls.
- Keep imports clean.

# Imports
- Use only explicit imports.
- Do not use wildcard imports (import com.example.*).
- Remove unused imports.
- Group imports according to standard Kotlin/JetBrains rules (standard library, third-party
libraries, internal modules).

### Linting
- `./gradlew lint` - Runs lint on the default variant
- `./gradlew lintDebug` - Runs lint on debug variant
- `./gradlew lintFix` - Applies safe lint suggestions to source code
- `./gradlew check` - Runs all checks including lint and tests

## Architecture

### Project Structure
- `/composeApp` - The main application module containing all shared and platform-specific code
  - `src/androidMain/kotlin/proxy/ergo/` - Android-specific Kotlin code
    - `MainActivity.kt` - Entry point activity that sets up Compose content
    - `App.kt` - Main composable UI entry point with Material3 theming
    - `Platform.kt` - Android platform implementation
    - `Greeting.kt` - Platform-aware greeting logic
  - `src/androidMain/res/` - Android resources (drawables, mipmaps, values)
  - `src/androidMain/composeResources/` - Compose Multiplatform resources
- Current module and package structure is not final yet.
- At the moment, code is organized in single module by semantic meaning,
based on the current specifics of the project.
- Important:
 - When adding new code, follow the existing local logic of where similar code lives (place it next
 to related code).
 - Do not introduce rigid new patterns for splitting modules without a clear need. 
- A larger refactor of the architecture and module structure is planned later, therefore:
 - Write code so that it can be moved between modules relatively easily (minimize hard coupling).
 - Avoid cyclic dependencies and hard-coded links between layers.

### Key Technologies
- Decompose for components + MVI + Clean Architecture
- **Kotlin Multiplatform** - Cross-platform code sharing
- **Kotlin Serialization** - Serialization
- **Compose Multiplatform** - UI framework
- **Lifecycle ViewModel & Runtime Compose** - State management and lifecycle handling
- **DI** - Koin
- **Images** - Coil
- **DataStore (okio)** - Preferences

### Dependency Management
Dependencies are managed using Gradle Version Catalogs (`gradle/libs.versions.toml`).
Reference dependencies using `libs.` notation in build files.

### Build Configuration
- **Min SDK:** 24
- **Target SDK:** 36
- **Compile SDK:** 36
- **JVM Target:** 11
- **Kotlin Version:** 2.3.0
- **Compose Multiplatform Version:** 1.9.3
