# Generar un APK descargable con EAS Build

Esta guía produce un **APK instalable** con exactamente el mismo código que se
ejecuta en Expo Go. No cambia pantallas, flujos, roles ni persistencia: solo
empaqueta la app en un archivo `.apk` independiente.

## Requisitos

- Node.js 20 o superior (se probó con Node v24).
- Una cuenta de Expo (https://expo.dev). El plan gratuito permite builds Android.
No se necesita Android Studio ni SDK de Android local: la compilación ocurre
en la nube de Expo.

## 1. Instalar EAS CLI y entrar a tu cuenta

Desde esta carpeta del proyecto, en tu terminal:

```bash
npm install
npx eas-cli@latest login
```

El comando abre el navegador para autenticarte. **No pegues contraseñas,
tokens ni secretos en el chat ni en el repositorio.**

Para comprobar la sesión:

```bash
npx eas-cli@latest whoami
```

Si dice `Not logged in`, repite el `login`.

## 2. Compilar el APK

```bash
npx eas-cli@latest build --platform android --profile preview
```

EAS hará estas preguntas la primera vez:

- *¿Deseas usar las credenciales de Expo para generar una keystore?* → responde **Yes**.
  EAS guarda la llave de firma en tu cuenta; no hace falta que veas ni copies
  la llave. Las builds posteriores de esta misma app usarán la misma firma,
  así que el APK se podrá actualizar encima del anterior.
- *¿Quieres publicar el proyecto en Expo?* → responde **No** si solo quieres
  el APK (o **Yes** si además quieres que aparezca en tu cuenta de Expo).

Al terminar, EAS muestra una URL de descarga y una página
`https://expo.dev/accounts/<tu-usuario>/projects/mi-primera-app/builds/...`.
Descarga el archivo `.apk` desde ahí. **Descárgalo pronto**: los artefactos de
build no se conservan indefinidamente.

También puedes descargarlo después con:

```bash
npx eas-cli@latest build:download
```

## 3. Instalar y probar en el celular

1. Pasa el `.apk` al teléfono (cable, Drive, correo, etc.).
2. Ábrelo en Android. Si aparece una advertencia de "fuente desconocida",
   acepta solo para este archivo y activa el permiso temporal.
3. La primera pantalla debe ser la misma de Expo Go: alta de la cuenta dueña.
4. Comprueba las mismas pantallas y flujos: inventario, pedidos, mermas,
   mantenimiento, costos y seguridad por rol.

### Diferencias esperadas (no son fallas)

- El APK **no depende de Expo Go**: incluye su propio runtime.
- Los datos son **locales al dispositivo y a la app instalada**. No se comparten
  con Expo Go ni con otro celular. Si quieres los mismos datos, crea otra vez
  la cuenta dueña y vuelve a cargar el inventario; no hay servidor conectado
  todavía (ver `README.md`, sección "Roadmap").
- El nombre que aparece en el launcher es `BoltStock Industrial`, según `app.json`.
- El paquete Android es `com.al07170560.boltstockindustrial`. Se eligió una
  identidad propia para poder instalar esta versión junto a cualquier APK
  anterior que usara el paquete genérico `com.anonymous.miprimeraapp` sin
  borrar los datos de esa instalación previa.

## 4. Rebuilds y versionado

`app.json` tiene `"version": "1.0.1"` y `eas.json` usa
`"appVersionSource": "local"`. Para una segunda entrega:

1. Sube la versión en `app.json` (por ejemplo `1.0.2`).
2. Repite el comando de build con `--profile preview`.
3. Descarga el nuevo APK e instálalo encima; la firma será la misma.

Si necesitas un `.aab` para Google Play, cambia el perfil:

```bash
npx eas-cli@latest build --platform android --profile production
```

## Solución rápida de problemas

| Síntoma | Acción |
| --- | --- |
| `Not logged in` | Corre `npx eas-cli@latest login` y vuelve a intentar. |
| `Project not found / slug` | Verifica que `app.json` tenga `"slug": "mi-primera-app"` y que estés en esta carpeta. |
| `EAS_BUILD_ANDROID_CREDENTIALS` o error de keystore | Acepta el uso de credenciales administradas por Expo en el primer build. |
| El APK instalado no actualiza datos de Expo Go | Es esperado: son almacenamientos separados. |
| El celular bloquea la instalación | Activa temporalmente "Instalar apps desconocidas" solo para este APK. |
| Build muy lento o falla por red | Repite el mismo comando; EAS reanuda desde caché cuando puede. |
