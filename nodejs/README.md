# Node.js — Salesforce REST API

## Requirements / Requisitos

Node.js 22+ (Node.js 24 available in the lab). No npm packages required. / No requiere paquetes npm.

Configure the root `.env` using the [main README](../README.md) / [guía en español](../README.es.md).

## Run / Ejecución

From the project root / Desde la raíz del proyecto:

```bash
node --version
node --env-file=.env nodejs/main.mjs
```

The command works in PowerShell and typical Linux/macOS shells. / El comando funciona en PowerShell y shells habituales de Linux/macOS.

## How it works / Funcionamiento

`main.mjs` uses native `fetch`, `URLSearchParams`, `process.env` and JSON parsing. It obtains the token and executes SOQL using the returned instance URL. Each request has a 30-second timeout; errors set a nonzero exit code. / Utiliza funcionalidades nativas, sin Axios ni Express.

Expected output / Salida esperada (if five accounts are accessible):

```text
Autenticacion exitosa
Consulta exitosa: 5 registros
```

If PowerShell blocks `npm.ps1`, no policy change is needed for this example: npm is not used. / Si PowerShell bloquea npm, no es necesario cambiar políticas. Never run this Client Credentials example in a browser or expose the secret in frontend code.
