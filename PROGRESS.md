# Progreso Knotes

## 2026-12-09 — v0.1.1

- Integrado el adaptador KUI v0.2.0: `KuiMetrics`/`kuiShapes` unen las formas de los tres temas (Minimalista, E-girl y Kawaii) a los tokens de KUI sin añadir dependencias runtime.
- Conservados `com.opennotes`, la firma debug persistente y la compatibilidad de actualización; versionCode 17, versionName 0.1.1.
- Eliminados del historial los artefactos generados de `build/` (`*.class`, `*.apk`, `*.aab`, `*.dex`, código KSP/Hilt generado). El `.gitignore` ya los excluía; quedan fuera del repositorio.
- Verificado: `assembleFdroidDebug` y `testFdroidDebugUnitTest`.

## Estado anterior

- Identidad Knotes sobre Open Notes 1.4.2, paquete `com.opennotes`, tres temas completos y selector de estilo/tema/color.
- Release v0.1.0 publicado con APK debug firmado con la clave debug persistente.

## Bloqueos

- Pruebas manuales en dispositivo a cargo del usuario; no se usan ADB ni emuladores para esa verificación.
- No se publica en Google Play.