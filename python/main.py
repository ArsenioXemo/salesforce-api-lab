import os
from pathlib import Path

import requests
from dotenv import load_dotenv

load_dotenv(Path(__file__).resolve().parents[1] / '.env')


def main():
    base_url = os.environ['SF_BASE_URL'].rstrip('/')
    response = requests.post(
        f'{base_url}/services/oauth2/token',
        data={
            'grant_type': 'client_credentials',
            'client_id': os.environ['SF_CLIENT_ID'],
            'client_secret': os.environ['SF_CLIENT_SECRET'],
        },
        timeout=30,
    )
    response.raise_for_status()
    session = response.json()
    version = os.getenv('SF_API_VERSION', 'v65.0')
    result = requests.get(
        f"{session['instance_url']}/services/data/{version}/query",
        headers={'Authorization': f"Bearer {session['access_token']}"},
        params={'q': 'SELECT Id, Name FROM Account LIMIT 5'},
        timeout=30,
    )
    result.raise_for_status()
    print(f"Consulta exitosa: {result.json()['totalSize']} registros")


if __name__ == '__main__':
    try:
        main()
    except KeyError as error:
        raise SystemExit(f'Configuración o respuesta incompleta: {error}') from None
    except requests.HTTPError as error:
        raise SystemExit(f'Error HTTP: {error.response.status_code}') from None
    except requests.RequestException:
        raise SystemExit('Error de conexión HTTPS') from None
