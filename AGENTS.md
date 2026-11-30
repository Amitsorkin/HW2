# AGENTS.md

## Project

- Java assignment in package `il.ac.tau.cs.software1`; source uses Java 21 and is under `src/`, sanity tests under `test/`, and runtime assets under `resources/`.
- Use [README.md](README.md) for the assignment overview and asset descriptions.
- Part A is the bigram model in `src/il/ac/tau/cs/software1/bigram/`; Part B is inventory/Pacman code in `src/il/ac/tau/cs/software1/inventory/` and `src/il/ac/tau/cs/software1/pacman/`.

## Protected files

- Do not edit files in `test/`; they are sanity checks and are documented as immutable.
- Do not edit `.github/workflows/tests.yml`; it mirrors the required CI build and test process.
- Preserve assignment TODO contracts and public method signatures unless the assignment explicitly requires a change.

## Build and test

The CI workflow requires Java 21, JUnit 5, and LWJGL jars. The following commands match `.github/workflows/tests.yml`:

```sh
mkdir -p lib
curl -fsSL --retry 3 -o lib/junit.jar "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar"
for module in lwjgl lwjgl-glfw lwjgl-opengl lwjgl-stb; do
  curl -fsSL --retry 3 -o "lib/$module.jar" "https://repo1.maven.org/maven2/org/lwjgl/$module/3.3.6/$module-3.3.6.jar"
done
find src -name '*.java' > sources.txt
javac -encoding UTF-8 -cp "lib/*" -d out/main @sources.txt
find test -name '*.java' > test-sources.txt
javac -encoding UTF-8 -cp "out/main:lib/*" -d out/test @test-sources.txt
java -jar lib/junit.jar execute --class-path out/main:out/test --scan-class-path --fail-if-no-tests --disable-banner --details tree --details-theme ascii
```

Remove generated `sources.txt`, `test-sources.txt`, `out/`, and `lib/` outputs before considering repository cleanup; these paths are ignored or CI-local.

## Java conventions

- Keep package names aligned with directories and use existing interface/component patterns rather than inventing parallel abstractions.
- Use `Locale.ROOT` for locale-independent lowercase conversion when normalizing words.
- For file paths and resources, prefer paths rooted at the repository (`resources/...`) so tests run from the workspace root.
- Use `try-with-resources` or explicitly close readers/writers for new I/O implementations.
- Preserve the existing fields `mVocabulary` and `mBigramCounts` as used by bigram tests and implementation helpers.

## Validation

- Run the full JUnit scan after source changes; compilers and tests are the final project checks.
- When changing inventory or Pacman behavior, run the headless tests; do not assume a graphical display is available.
- Do not create windowing/application-specific tests unless the user explicitly requests them.
