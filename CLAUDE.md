# ArchAPI AsciiDoc Maven Plugin

This is a Maven plugin for generating documentation from AsciiDoc sources. It's designed to work with Java 1.8 and Maven.

## Project Structure

```
.
├── pom.xml                 # Maven project configuration
├── src/
│   ├── main/
│   │   └── java/           # Main source code
│   │       └── com/
│   │           └── example/
│   │               └── AsciiDocMojo.java  # Main plugin class
│   └── test/
│       └── java/           # Test source code
├── target/                 # Build output directory
└── README.md               # Project documentation
```

## Prerequisites

- Java 1.8 or higher
- Maven 3.0 or higher
- Git for version control

## Code conventions

- Add final for method params, local variables and fields if it is possible.
- Add @NonNull annotations from LomBook to local variables and fields if it is possible.
- Add a Javadoc comment describing the test class.


## Building the Plugin

To build the plugin, run:

```bash
mvn clean package
```

This will compile the code and create a JAR file in the `target` directory.

## Development Setup

1. Clone the repository:
   ```bash
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```bash
   cd archapi-asciidoc-maven-plugin
   ```

3. Build the project:
   ```bash
   mvn clean install
   ```

## Usage

The plugin can be configured in your Maven `pom.xml` file:

```xml
<plugin>
    <groupId>com.example</groupId>
    <artifactId>archapi-asciidoc-maven-plugin</artifactId>
    <version>1.0.0</version>
    <configuration>
        <!-- Configuration parameters -->
    </configuration>
</plugin>
```

## Testing

To run tests, use:

```bash
mvn test
```

## Code Quality

This project follows standard Maven conventions and Java 1.8 practices. The code is organized according to Maven's standard directory layout.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.