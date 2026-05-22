# MCP Demo Server

Et simpelt MCP (Model Context Protocol) server-projekt bygget i Java, som lader AI-værktøjer som Claude kalde custom kode direkte som tools.

Projektet er lavet som en del af [AIDA MCP Tutorial](https://aida.kursusmaterialer.dk/toolbox/mcp/mcp-tutorial/).

## Tools

| Tool | Beskrivelse |
|------|-------------|
| `add_numbers` | Lægger to heltal sammen og returnerer resultatet |
| `current_time` | Returnerer det aktuelle tidspunkt i ISO-8601 format |
| `get_profile` | Returnerer personlig profilinformation |

## Krav

- Java 17+
- Maven 3.6+
- Claude CLI

## Byg projektet

```bash
mvn package
```

JAR-filen oprettes i `target/mcp-demo-1.0-SNAPSHOT.jar`.

## Registrér serveren hos Claude

```bash
claude mcp add demo-server -- java -jar /FULL/STI/TIL/target/mcp-demo-1.0-SNAPSHOT.jar
```

Verificér at serveren er forbundet:

```bash
claude mcp list
```

## Test

```bash
mvn test
```

## Teknologi

- [MCP Java SDK](https://github.com/modelcontextprotocol/java-sdk) 1.1.0
- Jackson 3.x
- JUnit 5
- Maven Shade Plugin (fat JAR)
