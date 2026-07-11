## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).

## Testing

Unit tests are written with JUnit 5 and run through Maven. Test sources live under `tests/java`
(mirroring the package of the class under test), and code coverage is measured with JaCoCo.

```bash
# Run all tests
mvn test

# Coverage report is written to:
#   target/site/jacoco/index.html
```

Note: the standalone teaching snippets under `src/OOPs/Overriding` intentionally redeclare the
same top-level classes, so they cannot be compiled together and are excluded from the Maven build
(they are still meant to be run individually from the editor).
