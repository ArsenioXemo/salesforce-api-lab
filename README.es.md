# Salesforce API Integration Lab

Laboratorio educativo de integración con Salesforce REST API mediante OAuth 2.0 Client Credentials y SOQL en Python, Java y Node.js.

[English](README.md)

## Arquitectura

```mermaid
sequenceDiagram
    participant App as Script backend
    participant SF as Salesforce
    App->>SF: POST /services/oauth2/token
    SF-->>App: access_token + instance_url
    App->>SF: GET /services/data/{version}/query
    SF-->>App: Respuesta JSON
```

Los tres ejemplos ejecutan `SELECT Id, Name FROM Account LIMIT 5` e imprimen únicamente el número de registros.

## Requisitos

- Sandbox autorizado y External Client App (o Connected App compatible).
- Client Credentials Flow habilitado en configuración y políticas, usuario Run As autorizado, permiso API Enabled y lectura de Account y los campos consultados.
- Scope `api`, respetando restricciones de IP y políticas corporativas.
- Python 3.10+, Java 17+ con Gson 2.13.2 o Node.js 22+, según el ejemplo. Java se probó con JDK 26; Node.js 24 estaba disponible en el laboratorio.

## Inicio rápido (PowerShell)

Abre la raíz del proyecto en VS Code y crea el archivo de configuración una sola vez:

```powershell
Copy-Item .env.example .env
```

Edita `.env` localmente:

```dotenv
SF_BASE_URL=https://your-domain.sandbox.my.salesforce.com
SF_CLIENT_ID=your_client_id
SF_CLIENT_SECRET=your_client_secret
SF_API_VERSION=v65.0
```

Utiliza el My Domain autorizado sin barra final y una versión de API disponible en tu organización. No compartas `.env`.

| Ejemplo | Instrucciones |
|---|---|
| Python | [python/README.md](python/README.md) |
| Java | [java/README.md](java/README.md) |
| Node.js | [nodejs/README.md](nodejs/README.md) |

## Prueba opcional con Postman

Envía POST a `{{base_url}}/services/oauth2/token`, con No Auth y Body `x-www-form-urlencoded`: `grant_type=client_credentials`, `client_id` y `client_secret`. Conserva secretos y token en un entorno privado o almacén autorizado. Ejecuta GET al `instance_url` devuelto más `/services/data/v65.0/query`, con Bearer Token y parámetro `q` con la consulta anterior. Este flujo no utiliza callback.

## Diagnóstico

| Error | Revisar |
|---|---|
| `no client credentials user enabled` | Políticas del flujo y usuario Run As |
| `INVALID_SESSION_ID` / HTTP 401 | Token vigente, variable resuelta y dominio devuelto |
| HTTP 403 | Permisos y políticas de acceso |
| `redirect_uri_mismatch` | Callback de OAuth interactivo; no aplica a Client Credentials |

## Seguridad y alcance

Ejemplos educativos de consulta, no integraciones listas para producción. El scope `api` no limita por sí mismo a solo lectura. Utiliza una identidad dedicada de mínimo privilegio para procesos permanentes. Excluye `.env`, entornos virtuales, clases compiladas y JAR descargados de la distribución pública. Rota cualquier secreto expuesto. No se implementan reintentos, paginación ni renovación automática de tokens. Obtén autorización antes de publicar o conectar sistemas corporativos.

Referencia: [Salesforce REST API Developer Guide](https://developer.salesforce.com/docs/atlas.en-us.api_rest.meta/api_rest/intro_rest.htm).
