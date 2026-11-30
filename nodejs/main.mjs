
const baseUrl = process.env.SF_BASE_URL;
const clientId = process.env.SF_CLIENT_ID;
const clientSecret = process.env.SF_CLIENT_SECRET;
const version = process.env.SF_API_VERSION || "v65.0";

async function main() {

    // 1. Autenticacion OAuth 2.0
    const authResponse = await fetch(
        `${baseUrl}/services/oauth2/token`,
        {
            method: "POST",
            body: new URLSearchParams({
                grant_type: "client_credentials",
                client_id: clientId,
                client_secret: clientSecret
            }),
            signal: AbortSignal.timeout(30000)
        }
    );

    if (!authResponse.ok) {
        throw new Error(`Error OAuth: ${authResponse.status}`);
    }

    const session = await authResponse.json();

    console.log("Autenticacion exitosa");

    // 2. Ejecutar consulta SOQL
    const soql = "SELECT Id, Name FROM Account LIMIT 5";

    const queryResponse = await fetch(
        `${session.instance_url}/services/data/${version}/query?q=${encodeURIComponent(soql)}`,
        {
            method: "GET",
            headers: {
                Authorization: `Bearer ${session.access_token}`,
                Accept: "application/json"
            },
            signal: AbortSignal.timeout(30000)
        }
    );

    if (!queryResponse.ok) {
        throw new Error(`Error SOQL: ${queryResponse.status}`);
    }

    const result = await queryResponse.json();

    console.log(`Consulta exitosa: ${result.totalSize} registros`);
}

main().catch(error => {
    console.error(error.message);
    process.exitCode = 1;
});
