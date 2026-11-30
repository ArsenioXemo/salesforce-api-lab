# Java — Salesforce REST API

## Requirements / Requisitos

JDK 17+ (tested in the lab with JDK 26), Gson 2.13.2. No Maven or Spring Boot required. / No requiere Maven ni Spring Boot.

Configure the root `.env` using the [main README](../README.md) / [guía en español](../README.es.md). Use plain `KEY=value` entries without quotes or dotenv-specific syntax: Java uses `Properties.load`, not a full dotenv parser.

## Dependency / Dependencia

Download [gson-2.13.2.jar](https://repo.maven.apache.org/maven2/com/google/code/gson/gson/2.13.2/gson-2.13.2.jar) from Maven Central and place it in `java/lib/`. Do not commit the downloaded JAR.

## Run / Ejecución

From the project root / Desde la raíz del proyecto (PowerShell):

```powershell
javac -cp "java/lib/*" java/Main.java
java -cp "java;java/lib/*" Main
```

Linux/macOS:

```bash
javac -cp 'java/lib/*' java/Main.java
java -cp 'java:java/lib/*' Main
```

## How it works / Funcionamiento

`Main.java` reads `.env` from the working directory, uses the JDK `HttpClient` for OAuth and SOQL requests, and parses JSON with Gson. Non-200 responses raise an error. / Lee `.env` desde el directorio de trabajo, usa HTTP nativo y Gson para JSON.

Expected output / Salida esperada (if five accounts are accessible):

```text
Autenticacion exitosa
Consulta exitosa: 5 registros
```

If Gson is not found, verify the JAR and classpath. If `.env` is not found, run from the project root. / Verifica el JAR, classpath y directorio de trabajo. Do not commit `.class` files or credentials.
