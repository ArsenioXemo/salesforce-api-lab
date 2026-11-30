# Security Policy

[English](#english) | [Español](#español)

## English

### Supported versions

Security fixes are intended for the latest published release. Older releases are not guaranteed to receive fixes.

### Reporting a vulnerability

Please use the repository's GitHub Security tab and select **Report a vulnerability**, if private vulnerability reporting is enabled. Otherwise, contact the maintainer privately through an available contact channel. Do not disclose exploitable vulnerabilities or credentials in public issues.

Include the affected version, component, reproduction steps and potential impact. Remove credentials, tokens, customer data and corporate identifiers from all evidence. No response or remediation deadline is guaranteed.

### Secure usage

- This laboratory is intended for educational use. Test in an authorized Salesforce sandbox with synthetic data.
- Keep `.env` local and excluded from version control. Use `.env.example` only as a template.
- Never commit client secrets, access tokens, private keys, session IDs or real Salesforce responses.
- Use a dedicated integration user with least-privilege permissions and restrict OAuth scopes to those required.
- Use OAuth Client Credentials only in trusted server-side applications, never in browser code.
- Use HTTPS with certificate verification enabled. Do not log tokens or authentication responses.
- Before exporting Postman collections, clear local and shared credential values, tokens, saved responses and corporate URLs.
- Review dependencies and obtain them from trusted sources. Keep runtimes and dependencies updated.
- If credentials are exposed, revoke affected tokens, rotate secrets, review access logs and remove sensitive data from repository history. Deleting a file alone is insufficient.

### Scope

This policy covers the Python, Java, Node.js and Postman examples in this repository. Salesforce platform vulnerabilities should be reported through Salesforce's official security channels. Do not test systems without authorization.

## Español

### Versiones soportadas

Las correcciones de seguridad están destinadas a la última versión publicada. No se garantizan correcciones para versiones anteriores.

### Reporte de vulnerabilidades

Utiliza la pestaña Security de GitHub y selecciona **Report a vulnerability**, si el reporte privado está habilitado. En caso contrario, contacta al mantenedor de forma privada mediante un canal disponible. No publiques vulnerabilidades explotables ni credenciales en issues públicos.

Incluye la versión afectada, componente, pasos de reproducción e impacto potencial. Elimina credenciales, tokens, datos de clientes e identificadores corporativos de las evidencias. No se garantiza un plazo de respuesta o resolución.

### Uso seguro

- Este laboratorio tiene fines educativos. Realiza pruebas en un sandbox autorizado de Salesforce con datos sintéticos.
- Mantén `.env` en local y fuera del control de versiones. Utiliza `.env.example` únicamente como plantilla.
- Nunca publiques secretos de cliente, tokens de acceso, claves privadas, identificadores de sesión ni respuestas reales de Salesforce.
- Utiliza un usuario de integración dedicado con privilegios mínimos y limita los permisos OAuth a los necesarios.
- Utiliza OAuth Client Credentials únicamente en aplicaciones de servidor confiables, nunca en código ejecutado en el navegador.
- Utiliza HTTPS con validación de certificados habilitada. No registres tokens ni respuestas de autenticación en logs.
- Antes de exportar colecciones Postman, limpia credenciales locales y compartidas, tokens, respuestas guardadas y URLs corporativas.
- Revisa las dependencias, descárgalas de fuentes confiables y mantenlas actualizadas junto con los entornos de ejecución.
- Ante una exposición de credenciales, revoca los tokens afectados, rota los secretos, revisa los registros de acceso y elimina los datos sensibles del historial del repositorio. Borrar un archivo no es suficiente.

### Alcance

Esta política cubre los ejemplos Python, Java, Node.js y Postman del repositorio. Las vulnerabilidades de la plataforma Salesforce deben reportarse mediante sus canales oficiales de seguridad. No realices pruebas en sistemas sin autorización.
