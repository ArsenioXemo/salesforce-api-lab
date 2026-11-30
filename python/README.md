# Python — Salesforce REST API

## Requirements / Requisitos

Python 3.10+, `requests` and `python-dotenv`. Configure the root `.env` as described in the [main README](../README.md) / [guía en español](../README.es.md).

## Run / Ejecución

From the project root / Desde la raíz del proyecto (PowerShell):

```powershell
py -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r python/requirements.txt
.\.venv\Scripts\python.exe python/main.py
```

Linux/macOS:

```bash
python3 -m venv .venv
.venv/bin/python -m pip install -r python/requirements.txt
.venv/bin/python python/main.py
```

## How it works / Funcionamiento

`main.py` loads the root `.env` using its own file location, requests an OAuth token using `requests.post`, then calls the SOQL endpoint using `requests.get` and the returned instance URL. Both requests have a 30-second timeout. / Carga la configuración desde la ubicación del script, obtiene el token y ejecuta SOQL con el dominio devuelto. Maneja errores HTTP, de conexión y claves ausentes.

Expected output / Salida esperada (if five accounts are accessible):

```text
Consulta exitosa: 5 registros
```

If imports are unresolved, select the `.venv` interpreter in VS Code. / Si faltan imports, selecciona el intérprete `.venv` en VS Code. Do not print tokens or share `.env`.
