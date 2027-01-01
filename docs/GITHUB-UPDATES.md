# Actualizaciones y migración de Knotes

Knotes permanece como aplicación heredada para migrar notas a Notelva. El
nuevo canal GitHub usa el paquete independiente `es.koalasan.knotes`, versión 0.1.4
(código 20), variante `fdroid`; la de Play Store es un paquete distinto
(`com.opennotes.play`) y no incorpora el instalador externo. Las compilaciones debug añaden `.debug`; no consumen actualizaciones estables. El Knotes anterior (`com.opennotes`) permanece instalado y sus datos no se tocan.

En **Ajustes → Buscar actualizaciones**, únicamente a petición del usuario,
Knotes consulta la última publicación estable de `KoalaSan/Knotes`. No
envía notas, copias, credenciales ni datos biométricos. No realiza consultas
automáticas al iniciar ni en segundo plano.

Una futura publicación debe contener un APK de producción firmado con una
identidad estable y un archivo `update.json`:
```json
{
  "packageName": "es.koalasan.knotes",
  "versionCode": 20,
  "versionName": "0.1.4",
  "apkName": "Knotes-0.1.4.apk",
  "sha256": "<SHA-256 real del APK firmado>"
}
```
El tag debe ser `v0.1.4`, incremental respecto a v0.1.3. El manifiesto,
la URL canónica de GitHub, tamaño y SHA-256 se verifican antes de pedir
el instalador de Android. Se rechazan paquetes ajenos, versiones iguales
o inferiores y toda firma que no coincida con la ya instalada. El
usuario debe confirmar la descarga y la instalación.

## Limitación de las instalaciones anteriores

Los dos APK públicos de v0.1.3 (código 19) comparten el certificado
Android Debug SHA-256
`856821630fe808426032bbd5370769a603e80b069b0f88eed7280b1de64e0622`.
Se verificaron los APK reales con apksigner. No debe promoverse ese
certificado de desarrollo a firma estable. Android no permite sustituir
una instalación firmada con otra clave conservando sus datos privados.

Instalar Knotes GitHub junto al anterior, sin desinstalarlo, sin borrar datos
ni intentar sustituir la clave anterior. La nueva app tendrá almacenamiento
separado; el ZIP se usa únicamente si se elige transferir los datos.

Antes de cualquier migración: abrir en la versión anterior **Ajustes →
Copia de seguridad y restauración → Exportar notas** y guardar el ZIP
fuera de la app. El ZIP contiene notes.json e imágenes locales. La
importación existente conserva título, contenido, fechas y color, pero
no garantiza restaurar recordatorios, fijados u otros metadatos. No
desinstalar Knotes ni borrar datos hasta comprobar la importación en
Notelva y verificar contenido e imágenes. No se ha certificado aún que
Notelva importe el ZIP completo de Knotes. No enviar el ZIP a GitHub.

## Migración parcial, local y reversible a Notelva

Notelva no restaura el ZIP directamente: su código actual exige un JSON con
`format: "hikki-backup"` y `version: 1`. Se incluye el conversor local
`scripts/convert_knotes_to_notelva.py`, sin dependencias externas:

```bash
python3 scripts/convert_knotes_to_notelva.py knotes-backup.zip notelva-import.json
```

Conserva títulos, contenido (incluido Markdown), fechas y fijados. No
modifica ni extrae el ZIP. Informa cuántas imágenes, colores y
recordatorios quedarán únicamente en el original; no se transfieren a
Notelva y los enlaces Markdown a imágenes locales pueden no visualizarse.
Importar el JSON en Notelva eligiendo **combinar**, no reemplazar, y
verificar los resultados. El formato se comprobó contra el código de
Notelva y una prueba sintética sin datos personales; no se ha probado
aún la restauración real en el dispositivo del usuario.

## Comprobar la copia antes de importar

```bash
python3 scripts/validate_knotes_backup.py knotes-backup.zip
```

El validador local no modifica, extrae ni sube el archivo. Comprueba el
ZIP, las rutas, límites de tamaño, CRC y estructura de las notas, e
informa solo del SHA-256 y cantidades. Una copia válida no garantiza
que todas las funciones o recordatorios se restauren. Mantener el
Knotes anterior instalado y verificar los datos uno a uno antes de
tomar otras decisiones.
