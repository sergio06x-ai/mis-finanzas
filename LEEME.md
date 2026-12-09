# Mis Finanzas para Android

App personal para controlar ingresos, gastos, cuentas, tarjetas, créditos, inversiones, bienes, metas y pagos recurrentes. Incluye:

- **Widgets** para la pantalla de inicio: *Resumen del mes* (con botón **+ Gasto**) y *Próximos pagos*.
- **Recordatorios** en el celular un día antes y el mismo día de cada pago, a las 8:00 a. m.
- **Sincronización** entre el celular y el computador con tu cuenta de Firebase.

El asistente con IA y la lectura de extractos en PDF o imagen siguen disponibles en la versión de Mis Finanzas dentro de Claude.

---

## 0. Subir el proyecto a GitHub (una sola vez)

1. En <https://github.com/new> crea un repositorio **público** llamado `mis-finanzas`, **sin** README ni otros archivos.
2. Descomprime el .zip en tu computador. En la página del repositorio vacío pulsa **uploading an existing file** y arrastra **todo el contenido** de la carpeta `mis-finanzas`, incluida la carpeta `.github` (en Mac, si no la ves, pulsa Cmd + Shift + punto en Finder). Pulsa **Commit changes**.
3. En el repositorio: *Settings → Pages → Build and deployment → Source:* elige **GitHub Actions**.
4. En *Settings → Actions → General → Workflow permissions* elige **Read and write permissions** y guarda.

## 1. Crear tu proyecto de Firebase (una sola vez, unos 10 minutos)

1. Entra a <https://console.firebase.google.com> con tu cuenta de Google y pulsa **Crear un proyecto**. Ponle un nombre, por ejemplo `mis-finanzas`. Google Analytics no es necesario.
2. **Autenticación:** menú *Compilación → Authentication → Comenzar*. En *Método de acceso*, habilita **Correo electrónico/contraseña** y guarda.
3. **Base de datos:** menú *Compilación → Firestore Database → Crear base de datos*. Elige una ubicación (por ejemplo `southamerica-east1` o `nam5`) y el **modo de producción**.
4. **Reglas de seguridad:** en Firestore, pestaña *Reglas*, borra lo que hay, pega el contenido del archivo [`firestore.rules`](firestore.rules) y pulsa **Publicar**. Así cada persona solo puede ver sus propios datos.
5. **Configuración web:** en *Configuración del proyecto* (el engranaje) → *Tus apps* → ícono **</>** (Web). Ponle un nombre y regístrala. Firebase te muestra un bloque `firebaseConfig = { apiKey: ..., ... }`.
6. En este repositorio abre [`www/firebase-config.js`](www/firebase-config.js), pulsa el lápiz para editar, pega esos seis valores y guarda (*Commit changes*).

> La configuración web de Firebase no es secreta: lo que protege tus datos son las reglas del paso 4 y tu contraseña.

## 2. Descargar e instalar el APK

1. Cada vez que se guarda un cambio, GitHub compila la app solo (pestaña **Actions**, tarda unos 5 minutos).
2. Cuando termine, ve a **Releases** (a la derecha en la página principal del repositorio) y, **desde el celular**, descarga `MisFinanzas.apk`.
3. Ábrelo. Android te pedirá permitir la instalación desde esa app (Chrome o Archivos): acéptalo e instala.
4. Las siguientes versiones se instalan encima sin perder datos.

## 3. Primer uso

1. Abre Mis Finanzas y pulsa **Crear cuenta** con tu correo y una contraseña.
2. **Pasar tus datos desde la versión de Claude:** en Claude abre Mis Finanzas → *Ajustes → Copiar respaldo*. En la app del celular: *Ajustes → Restaurar respaldo*, pega el texto y confirma.
3. Acepta el permiso de **notificaciones** para recibir los recordatorios (se pueden apagar en *Ajustes*).

## 4. Agregar los widgets

Mantén presionado un espacio vacío de la pantalla de inicio → **Widgets** → **Mis Finanzas** → arrastra *Resumen del mes* o *Próximos pagos*. Se actualizan cada vez que abres la app o registras algo.

## 5. Usarla en el computador

- Si este repositorio es **público**, la versión web queda en `https://<tu-usuario>.github.io/<repositorio>/` con los mismos datos del celular.
- Si es **privado**, GitHub Pages no está disponible en el plan gratuito. Puedes abrir el archivo desde Firebase Hosting o hacer el repositorio público: el código no contiene tus datos.

---

### Estructura del proyecto

| Carpeta / archivo | Qué es |
|---|---|
| `www/index.html` | La app completa (HTML, estilos y lógica) |
| `www/firebase-config.js` | Tu configuración de Firebase |
| `src/firebase-entry.js` | Lo que se empaqueta de Firebase (`npm run build:web`) |
| `android/` | Proyecto Android (Capacitor 7) |
| `android/app/src/main/java/co/misfinanzas/app/` | Widgets (`ResumenWidget`, `ProximosWidget`) y el puente con la app (`WidgetBridgePlugin`) |
| `.github/workflows/compilar.yml` | Compilación automática del APK y publicación web |
| `firestore.rules` | Reglas de seguridad de la base de datos |

### Compilar en tu computador (opcional)

Requiere Node 22, JDK 21 y Android Studio.

```bash
npm ci
npm run sync          # empaqueta Firebase y copia la app a Android
npx cap open android  # abre Android Studio → Build → Build APK
```
