# Salesforce API Integration Lab

Hands-on examples of Salesforce REST API integration using OAuth 2.0 Client Credentials and SOQL, with Python, Java and Node.js.

[Español](README.es.md)

## Architecture

```mermaid
sequenceDiagram
    participant App as Backend script
    participant SF as Salesforce
    App->>SF: POST /services/oauth2/token
    SF-->>App: access_token + instance_url
    App->>SF: GET /services/data/{version}/query
    SF-->>App: JSON response
```

All examples execute `SELECT Id, Name FROM Account LIMIT 5` and print only the record count.

## Prerequisites

- An authorized Salesforce sandbox and OAuth External Client App (or compatible Connected App).
- Enable Client Credentials Flow in app settings and policies; configure an authorized Run As user with API Enabled and read access to Account and the queried fields.
- OAuth scope `api`; preserve organizational IP and access policies.
- Python 3.10+, Java 17+ with Gson 2.13.2, or Node.js 22+ depending on the example. Java was exercised with JDK 26; Node.js 24 was available in the lab.

## Quick start (Windows PowerShell)

Open the project root in VS Code. Copy the configuration template once:

```powershell
Copy-Item .env.example .env
```

Edit `.env` locally:

```dotenv
SF_BASE_URL=https://your-domain.sandbox.my.salesforce.com
SF_CLIENT_ID=your_client_id
SF_CLIENT_SECRET=your_client_secret
SF_API_VERSION=v65.0
```

Use the authorized My Domain URL without a trailing slash. Select an API version supported by your org. Never share `.env`.

| Example | Instructions |
|---|---|
| Python | [python/README.md](python/README.md) |
| Java | [java/README.md](java/README.md) |
| Node.js | [nodejs/README.md](nodejs/README.md) |

## Optional: validate with Postman

Send a POST to `{{base_url}}/services/oauth2/token`, with No Auth and an `x-www-form-urlencoded` body containing `grant_type=client_credentials`, `client_id` and `client_secret`. Store secrets and the returned token locally in a private environment or approved vault. Then send a GET to the returned `instance_url` plus `/services/data/v65.0/query`, with Bearer Token authentication and query parameter `q` set to the SOQL above. No callback is used by this flow.

## Troubleshooting

| Error | Check |
|---|---|
| `no client credentials user enabled` | Flow policies and Run As user |
| `INVALID_SESSION_ID` / HTTP 401 | Fresh token, resolved Postman variable, returned instance URL |
| HTTP 403 | User permissions and organizational policies |
| `redirect_uri_mismatch` | Callback configuration for interactive OAuth only; not required for Client Credentials |

## Security and scope

Educational read-only query examples, not production-ready integrations. The `api` scope itself does not enforce read-only access. Use a dedicated least-privilege integration identity for persistent workloads. Keep secrets outside source control; exclude `.env`, virtual environments, compiled classes and downloaded JARs from public distributions. Rotate any exposed secret. No automatic retries, pagination or token renewal are implemented. Obtain authorization before publishing or connecting to corporate systems.

Official reference: [Salesforce REST API Developer Guide](https://developer.salesforce.com/docs/atlas.en-us.api_rest.meta/api_rest/intro_rest.htm).
