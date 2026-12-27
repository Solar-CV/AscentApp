<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="assets/readme/hero-dark.png">
    <img src="assets/readme/hero.png" alt="AscentRoam — entrenamiento de altitud para Android" width="100%">
  </picture>
</p>

<br>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=com.ascentroam.app"><img src="assets/readme/btn-play.svg" height="46" alt="AscentRoam en Google Play"></a>&nbsp;
  <a href="https://github.com/Solar-CV/AscentApp/releases"><img src="assets/readme/btn-download.svg" height="46" alt="Descargar el APK"></a>&nbsp;
  <a href="https://ascentroam.com/support"><img src="assets/readme/btn-support.svg" height="46" alt="Apoyar AscentRoam"></a>&nbsp;
  <a href="https://ascentroam.com"><img src="assets/readme/btn-site.svg" height="46" alt="ascentroam.com"></a>
</p>

<br>

<p align="center"><sub>
<a href="README.md">English</a> · <a href="README.zh-CN.md">简体中文</a> · <a href="README.zh-TW.md">繁體中文</a> · <a href="README.ja.md">日本語</a> · <a href="README.de.md">Deutsch</a> · <b><a href="README.es.md">Español</a></b> · <a href="README.fr.md">Français</a> · <a href="README.it.md">Italiano</a> · <a href="README.ru.md">Русский</a> · <a href="README.sv.md">Svenska</a>
</sub></p>

Una app Android para quien empieza en alpinismo de altitud y escalada en hielo. El temario está ordenado por altitud: cada lección superada te sube un poco más arriba.

<p align="center"><sub><b>Versión actual v0.29.5 (versionCode 173) · Android 8.0+ · arm64-v8a · unos 40,3 MB</b></sub></p>

<p align="center">
  <img src="assets/readme/screen-path.png" width="186" alt="Pantalla de ruta: tarjeta de cumbre, banner de unidad y nodos de lección">&nbsp;
  <img src="assets/readme/screen-quiz.png" width="186" alt="Pregunta de elección única con cuatro opciones">&nbsp;
  <img src="assets/readme/screen-handbook.png" width="186" alt="Manual: filtros por categoría y tarjetas de artículo">&nbsp;
  <img src="assets/readme/screen-training.png" width="186" alt="Entrenamiento: recomendación del día y ejercicios">&nbsp;
</p>

<p align="center"><sub>Ruta · Pregunta · Manual · Entrenamiento — interfaz en inglés, tema claro</sub></p>

<br>

<img src="assets/readme/divider.svg" width="100%" alt="">

## La subida

Dos itinerarios de curso se cambian libremente. **Alta montaña** tiene seis unidades y 69 lecciones, desde la introducción a 5.000 m hasta 8.000 m — de 3.200 m a 8.848 m de principio a fin. **Senderismo** tiene cuatro unidades y 22 lecciones, desde la caminata de un día hasta las rutas largas — de 200 m a 5.630 m. Cada itinerario lleva su propio progreso, sus insignias y su cola de repaso.

La pantalla de inicio es una ruta desde el campo base hacia arriba, dividida en unidades de altitud (seis en alta montaña, cuatro en senderismo). Se pasa de una a otra deslizando en horizontal, dos unidades por página. Las lecciones se desbloquean en línea: apruebas una y se abre la siguiente. Los nodos muestran estrellas, la lección actual lleva un aviso de «empezar» y la última de cada unidad va marcada en oro.

Cada lección sigue el mismo ciclo: leer, responder, corregir lo fallado y volver más tarde.

<img src="assets/readme/loop-es.svg" width="100%" alt="">

El progreso no es un número guardado. Se recalcula a partir de las lecciones completadas, así que si más adelante se ajusta la curva de altitud, las partidas antiguas se recalculan en vez de quedarse atascadas.

## Montañas reales

<img src="assets/readme/peaks.png" width="100%" alt="">

El progreso de aprendizaje ya tiene forma: al subir se van desbloqueando cumbres reales, 88 en total, desde el Helan Shan a 3.600 m hasta el Everest a 8.848,86 m. Cada una lleva su propio mapa de terreno dibujado con datos reales de elevación: sombreado donde el modelo se sostiene y curvas de nivel donde no. La tarjeta muestra la altitud real, la cordillera y el puesto entre los ochomiles.

La tarjeta de arriba en la pantalla de ruta muestra siempre la cumbre que corresponde a tu altitud actual, y cuántos metros faltan. En «Perfil → altitud actual» está el atlas completo; las cumbres desbloqueadas abren su tarjeta, y cada una tiene un «Sobre esta montaña» escrito para lo que de verdad importa en el camino.

## 40 insignias en 3D

La colección Alpenglow renueva 39 insignias con relieves de estilo low poly. El **Gran Slam de alta montaña** conserva el modelo original del relieve del Everest. Tras tres días seguidos de estudio aparece una hoguera. A los siete días se convierte en farol, a los catorce en antorcha y a los treinta en ave de fuego.

<img src="assets/readme/badges.png" width="100%" alt="Las 40 insignias, con cumbres, material de montaña, el ave de fuego y el modelo del Everest">

Toca tu avatar en el perfil y abre la lista completa de insignias. Arrastra una que ya hayas ganado para darle la vuelta. El reverso de **Catorce cumbres** lleva grabados los nombres y las altitudes de los catorce ochomiles. Con dos dedos puedes ampliar y desplazar la imagen. Toca dos veces para volver al tamaño inicial.

<details>
<summary>Ver la colección y las dos caras de «Catorce cumbres»</summary>

<p align="center">
  <img src="assets/readme/screen-badge-wall.png" width="30%" alt="Colección con progreso de ejemplo">
  <img src="assets/readme/screen-badge-front.png" width="30%" alt="Anverso de Catorce cumbres">
  <img src="assets/readme/screen-badge-back.png" width="30%" alt="Nombres y altitudes en el reverso">
</p>
<p align="center"><sub>Interfaz en inglés con progreso de ejemplo</sub></p>
</details>

## Qué hay dentro

**Banco de preguntas.** 1.563 preguntas formales más 158 copias de repaso insertadas automáticamente, 1.721 elementos en pantalla. El volumen sube con la altitud: unas 15 preguntas por lección en la introducción de 5.000 m, 30 en las unidades técnicas de 7.000 m y 8 en senderismo.

Ocho tipos de pregunta: elección única, elección múltiple, ordenación, emparejamiento, rellenar huecos, cálculo, punto caliente (tocar un punto de la imagen) y escenario (un enunciado que se responde en varios pasos).

Al terminar una lección entras directamente a rehacer las que fallaste. Las que aciertas suman; el resto pasa al centro de repaso. El repaso usa repetición espaciada a 0, 1, 3, 7, 16 y 35 días. Las preguntas críticas para la seguridad llevan peso y exigen confirmar que lo has entendido antes de seguir.

**Manual.** 35 artículos largos, de 4 a 8 secciones cada uno, ordenados por material, técnica, medicina, salud, tiempo, meteorología, decisiones, criterio, seguridad, riesgo y rescate en aludes. El manual está filtrado por itinerario: las piezas de nieve y hielo solo aparecen en alta montaña, mientras que medicina de altura, hipotermia, navegación, acampada y liderazgo son comunes a los dos. Las fuentes son material médico y técnico público, tres documentos comerciales de guías y transcripciones editadas de siete libros chinos de montaña. Por acuerdo de producto, los libros chinos no se citan por título; los documentos de guías sí.

**Entrenamiento, repaso, perfil.** Entrenamiento recomienda la lección siguiente y ofrece cuatro ejercicios: un ritmo respiratorio 4-4 de cinco minutos, cuatro series de 30 segundos de cadencia de paso con crampones, un cuestionario de lista de material y otro de lectura de nubes. Los dos cuestionarios sacan preguntas de opción única de lecciones existentes, barajan las opciones en cada ronda y muestran la explicación justo después de responder. Repaso pone delante las preguntas que vencen hoy y los fallos críticos de seguridad. El perfil reúne la cabecera, la altitud actual, el resumen de capacidades, la entrada a las insignias, el área de cuenta y una entrada de comentarios. El engranaje abre los ajustes, el avatar la página de perfil.

**Ajustes.** La apariencia sigue al sistema o se fija en claro u oscuro, se guarda y la barra de estado acompaña. El idioma sigue al sistema o se elige a mano; interfaz y contenido cambian juntos, sin reiniciar. La sección del banco muestra la versión actual, busca actualizaciones y restaura el banco incluido. El modo desarrollador se esconde detrás del número de versión en «Acerca de»: siete toques. El apartado «Acerca de» incluye la política de privacidad, los términos del servicio (ambos legibles sin conexión), valorar la aplicación y copiar el enlace para compartir; Apoyar tiene una sola entrada que abre la página de apoyo en el navegador.

**Comentarios.** Perfil → Comentarios y sugerencias, entre la tarjeta de cuenta y el aviso de seguridad. Elige un tipo — problema, idea, corrección de contenido —, escribe el mensaje, deja opcionalmente un correo para la respuesta y adjunta opcionalmente el diagnóstico. El envío llega directo al mantenedor mediante Formspree; si no hay red, la pantalla ofrece mandar el mismo texto por correo y lo copia al portapapeles si no existe app de correo.

El diagnóstico está desactivado por defecto y cubre versión de la app, versión de Android, modelo del dispositivo, idioma, versión del banco, itinerario actual, cifras de progreso y la última excepción no capturada. Sin texto de lecciones, sin historial de respuestas, sin cuenta, sin portapapeles.

## Diez idiomas

Los textos de interfaz y el contenido del curso están en:

简体中文 (origen), 繁體中文, English, 日本語, Deutsch, Français, Español, Italiano, Русский, Svenska

Las diez lenguas están completas. Cada una tiene su capa de entrada, los resúmenes de lección, el cuerpo del manual y el banco de preguntas, y su conjunto de claves coincide con el inglés entrada por entrada — **10.727 / 10.727**, sin faltar, sin duplicar y sin claves huérfanas.

| Capa | Elementos | Las 9 lenguas traducidas |
|---|---|---|
| Entrada (lecciones, unidades, títulos del manual, picos) | 296 | 100 % |
| Puntos clave de las lecciones | 451 | 100 % |
| Cuerpo del manual | 378 | 100 % |
| Banco de preguntas (enunciado, opciones, explicación) | 9.602 | 100 % |

La terminología sigue el uso montañero de cada lengua en vez de traducir literalmente: sueco stegjärn / isyxa / standplats, alemán Steigeisen / Pickel, ruso кошки / ледоруб, italiano corda fissa / bloccante / sosta. Las dosis médicas, los niveles de alud, las pendientes y las temperaturas se trasladan sin cambios — solo se adapta el formato numérico, y las tres convenciones se mantienen separadas a propósito:

- Inglés, chino y japonés: `6.5 °C`, `5,000 m`
- Alemán, español e italiano: `6,5 °C`, `1.000 m` (coma decimal, punto de millar)
- Francés y sueco: `6,5 °C`, `5 000 m` (coma decimal, espacio de millar)

El trato al lector también cambia: el alemán usa la forma impersonal con *man*, el español tutea con *tú*, el francés trata de *vous*, el sueco y el italiano de *du* / *tu*, mientras que los resúmenes de lección son impersonales en todas.

Si algún elemento falta en el idioma elegido, el orden es: idioma elegido → inglés → chino original. Ese camino ya es solo una red de seguridad.

## Temario

**Alta montaña**

| Unidad | Altitud | Lecciones | Preguntas | Por lección |
|---|---|---|---|---|
| 5000M · Introducción | 5.000 m | 16 | 249 | 16 |
| 5000M · Progresión | 5.300 m | 12 | 221 | 18 |
| 6000M | 6.000 m | 15 | 336 | 22 |
| 7000M · Campamento técnico C3 | 7.000 m | 6 | 185 | 31 |
| 7000M · Campamento alto C4 | 7.500 m | 10 | 279 | 28 |
| 8000M | 8.000 m | 10 | 248 | 24 |

**Senderismo**

| Unidad | Altitud | Lecciones | Preguntas | Por lección |
|---|---|---|---|---|
| Caminatas de un día | 1.200 m | 5 | 40 | 8 |
| Varios días y acampada | 2.500 m | 9 | 93 | 10 |
| Senderismo de altura | 3.800 m | 5 | 44 | 8 |
| Rutas largas y emergencias | 4.500 m | 3 | 26 | 8 |

38 picos y rutas objetivo en total: 30 de alta montaña, desde Aotaina a 5.211 m hasta los catorce ochomiles; 8 de senderismo, desde el sendero de Huihang hasta la ruta de los Tres Pasos del Everest.

## Instalación

La aplicación ya está en Google Play: [instalarla desde la tienda](https://play.google.com/store/apps/details?id=com.ascentroam.app) es lo más sencillo y se actualiza sola. Si prefieres no usar la tienda, toma el APK ya compilado de [Releases](https://github.com/Solar-CV/AscentApp/releases); al empujar una etiqueta `v*`, GitHub Actions compila y adjunta uno nuevo.

- Paquete: `com.ascentroam.app` (el paquete del código sigue siendo `com.ascent.climb`)
- Mínimo: Android 8.0 (API 26), **solo arm64-v8a** — los móviles de solo 32 bits no pueden instalarlo
- El APK firmado ocupa unos 40,3 MB. Los modelos de las insignias ocupan 23,7 MB sin comprimir y unos 8,1 MB dentro del APK.
- Puedes actualizar una versión anterior de GitHub firmada con la misma clave sin perder tu progreso local. La aplicación de depuración actual tiene su propio identificador y guarda el progreso por separado.
- Permisos: red y estado de red — para comprobar actualizaciones del banco de preguntas y enviar comentarios. Todo funciona sin conexión; el banco incluido siempre está ahí

Pasa el APK al móvil, permite instalar desde orígenes desconocidos y toca instalar. En el primer arranque no hay que iniciar sesión.

## Arquitectura

<img src="assets/readme/arch-es.svg" width="100%" alt="">

Cada capa solo habla con la de abajo. La interfaz nunca lee el contenido directamente; el modelo de aprendizaje lo recalcula a partir del contenido; la capa de plataforma decide si existe un banco más nuevo y, si no, no interfiere.

- **Sin conexión primero.** El banco incluido va dentro del APK; la copia en línea solo sustituye la caché cuando es más nueva
- **El contenido son datos.** Lecciones, preguntas, manual y traducciones viven en `data/`, no en la interfaz: añadir una unidad es añadir entradas de datos y una línea en `Curriculum.kt`
- **Dos servicios opcionales.** Las actualizaciones del banco y la sincronización de cuenta pueden faltar; nada más depende de ellos

<details>
<summary><b>Estructura del proyecto</b></summary>

```
AscentApp/
├── import/                      Redacción de preguntas (Markdown, de libros impresos)
├── knowledge/                   Base de conocimiento de las fuentes impresas
├── tools/
│   ├── contentcheck/            Comprobaciones de contenido + exportación (JVM pura)
│   ├── i18ncheck.py             Cobertura por idioma en las cuatro capas
│   ├── qbank/build.mjs          Compilador Markdown → banco de preguntas
│   └── poc3d/                   Sincronía de modelos, recorte de iconos, horneado emisivo
└── app/src/main/
    ├── res/values*/             Textos de interfaz en 10 idiomas
    ├── assets/
    │   ├── badges/*.glb         40 modelos de insignia
    │   └── env/studio_ibl.ktx   Entorno IBL generado por código
    └── java/com/ascent/climb/
        ├── data/
        │   ├── Unit1~5.kt      Contenido de las lecciones principales
        │   ├── NewLessons.kt    Lecciones del temario nuevo
        │   ├── i18n/Pack*.kt    Traducciones de contenido (entrada / resumen / manual / banco)
        │   ├── Diagnostics.kt   Registro de fallos + instantánea del entorno para comentarios
        │   ├── FeedbackSender.kt  POST a Formspree (HttpURLConnection, sin dependencias)
        │   ├── BundledBank.kt   Ensamblado del pool de lecciones e inserción de repasos
        │   └── bank/            Configuración del banco, decodificación JSON, red, repositorio
        └── ui/                  Pantallas y componentes (Badge3DPoc.kt = escena Filament, encuadre, luces)
```

</details>

## Compilarlo tú mismo

Todo el conjunto de herramientas puede vivir en tu carpeta personal: sin Homebrew, sin Android Studio. Lo que usa esta máquina:

- `~/android-toolchain/jdk`: Temurin OpenJDK 17
- `~/android-toolchain/sdk`: Android SDK con platforms;android-36, build-tools;36.1.0, platform-tools
- `~/android-toolchain/gradle-8.11.1`: Gradle 8.11.1

```bash
export JAVA_HOME="$HOME/android-toolchain/jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
export ANDROID_HOME="$HOME/android-toolchain/sdk"

cd AscentApp
"$HOME/android-toolchain/gradle-8.11.1/bin/gradle" assembleDebug
```

El repositorio incluye además el wrapper de Gradle 8.11.1, así que una máquina sin Gradle también sirve:

```bash
cd AscentApp
./gradlew assembleDebug
```

El resultado queda en `app/build/outputs/apk/debug/app-debug.apk`.

Para Google Play, compila el App Bundle: `./gradlew bundleRelease` → `app/build/outputs/bundle/release/app-release.aab`. Un AAB no se puede instalar directamente en el teléfono; para instalar a mano sigue usándose el APK.

### Cambiar contenido

Para añadir preguntas a una lección existente, edita `data/Expansion*.kt`. Para una lección nueva, escribe `Lesson(...)` en `data/NewLessons.kt` y añade su id a la unidad correspondiente en `Curriculum.kt`. El orden y la pertenencia a unidades viven solo en `Curriculum.kt`.

Después lanza las comprobaciones:

```bash
bash tools/contentcheck/run.sh
python3 tools/i18ncheck.py
```

El primer script sincroniza el contenido de la app en un proyecto JVM puro, ejecuta la lógica de ensamblado real y revisa número de preguntas, progresión de dificultad, respuestas fuera de rango, preguntas vacías, lógica de desbloqueo y definiciones de logros; luego exporta `bank/bank.json` y `bank/manifest.json`. El segundo informa la cobertura por idioma en las cuatro capas y compara las claves. Ninguno necesita emulador.

Tras tocar el banco, sube `BUNDLED_VERSION` en `data/bank/BankConfig.kt`; si no, los clientes creerán que nada ha cambiado.

## Actualizaciones en línea del banco

El banco tiene tres capas: caché local, incluido y delta en línea. El orden de consulta es caché → incluido; la copia en línea solo sobrescribe la caché cuando es más nueva.

Así que un avión, un valle sin cobertura, un servidor caído, un JSON mal formado, un sha256 que no cuadra o una versión más vieja dejan todo como está. Las actualizaciones se comprueban en silencio tras arrancar, como mucho cada seis horas y solo si hay una URL configurada.

Para publicar un banco nuevo: cambia el contenido → sube `BUNDLED_VERSION` → ejecuta `contentcheck` → sube `bank/bank.json` y `bank/manifest.json` a un servidor o CDN → la app lo toma en el siguiente arranque, sin publicar versión.

Las versiones antiguas de la app no se rompen con un banco más nuevo. `minAppVersion` en `manifest.json` bloquea clientes demasiado viejos, los campos desconocidos se ignoran y una pregunta mal formada se salta en vez de ser fatal.

## De dónde viene el contenido

Dos corrientes principales alimentan las preguntas y el manual.

Las fuentes públicas incluyen la actualización de 2024 de las guías clínicas de la Wilderness Medical Society para el mal agudo de montaña, el CDC Yellow Book, material técnico del American Alpine Institute y del American Alpine Club, REI Expert Advice, las normas de equipo de UIAA y CE, y datos de aludes de avalanche.org.

Los tres documentos de guía de SEVEN SUMMIT TREKS — mal de altura, equipo y práctica general de expedición — son la segunda corriente.

Más adelante se editaron transcripciones corregidas de siete libros chinos de montaña para el manual. El conocimiento y los casos están reescritos con palabras propias y referencia de página; el texto escaneado no se guarda en el repositorio.

| Fuente | Se usa para |
|---|---|
| WMS / CDC / StatPearls | Preguntas y manual de medicina de altura |
| AAI / AAC / REI / BMC | Técnica de nieve, hielo y progresión |
| Normas UIAA / CE | Preguntas de material |
| avalanche.org | Criterio de aludes |
| Documentos de SEVEN SUMMIT TREKS | Manual h17–h22 y preguntas relacionadas |
| 7 libros chinos de montaña | Manual h23–h31 |

## Límite de seguridad

La app cubre solo teoría y preparación cognitiva. Las habilidades prácticas — nieve y hielo, cuerdas, escalada en hielo, rescate — deben enseñarse y evaluarse en el terreno por un instructor titulado.

Nada de esto es consejo médico. Las decisiones sobre medicación y primeros auxilios corresponden a un médico.

No se promete cumbre ni se garantiza ningún resultado de aclimatación.

Las lecciones marcadas como que requieren instructor lo dicen con claridad al terminar la teoría.

## Cambios recientes

<details>
<summary><b>Notas de versión, de la v0.29.5 a la v0.13</b></summary>

**v0.29.5 · Colección de insignias Alpenglow**

- Se han renovado 39 modelos y sus iconos. Se conservan el modelo del Everest, las insignias ganadas, los requisitos y los niveles de rareza.
- La cuadrícula queda alineada y el color del texto de rareza se adapta al tema. Se muestra una miniatura hasta que aparece la primera imagen 3D. Al cerrar el visor se liberan los recursos de la escena.

**v0.29.0: motor de renderizado actualizado, cuatro bloques planos**

- Compose y Material 3 suben de versión (1.7.3 → 1.11.3, 1.3.0 → 1.4.0): las listas largas se desplazan y las animaciones asientan mejor. La cadena de compilación, Kotlin y el SDK no cambian
- Cuatro bloques —la recomendación de hoy en Entrenamiento, la cola de Repaso, la fila de altitud en Ruta y la tarjeta de altitud en Perfil— dejan la textura de arcilla por color plano, la misma forma que las bandas de unidad. Sin sombra, borde ni brillo superior
- El resto de tarjetas sigue en arcilla; solo cambian estos bloques superiores
- Tamaño casi igual: 41,3 → 41,5 MB

**v0.28.8: ajustes completados, mapas de terreno para senderismo, dos correcciones**

- Los ajustes ya tienen lo que faltaba: términos del servicio (legibles sin conexión), valorar la aplicación, copiar el enlace para compartir y una entrada «Apoyar AscentRoam» que abre la página de apoyo en el navegador: dentro de la app no aparece ninguna plataforma de pago

- El teclado ya no levanta la barra de pestañas y el sol del tiempo arriba a la derecha queda centrado sobre la racha en lugar de tapar el icono de cuerda

- Las rutas de senderismo llevan mapa de terreno: 39 de las 44 muestran crestas, valles y costas, y el trazado de la ruta, en lugar del perfil de altitud. Las rutas largas van sobre un sombreado suave; las de cientos de kilómetros, como el Camino o el JMT, se dibujan como esquema con el trazado y las poblaciones clave

- Las 88 cumbres tienen un «Sobre esta montaña» y las 44 rutas un «Sobre esta ruta», en nueve idiomas; el atlas ordena primero tu región según el idioma de la interfaz

**v0.27.1 – v0.27.2: la interfaz sigue al tiempo**

- El fondo ahora refleja el cielo: despejado, cubierto, lluvia, tormenta o nieve. Despejado y cubierto son estáticos; lluvia / tormenta / nieve se mueven; de noche el sol pasa a ser luna y la paleta se vuelve oscura
- Ajustes → Apariencia tiene un interruptor «Fondo del tiempo»: activado sigue el tiempo de tu zona (una sola petición de ubicación aproximada), desactivado deja el cielo despejado. Viene apagado y no cambia nada más
- Los datos del tiempo vienen de Open-Meteo y se guardan en caché tres horas en el dispositivo; la política de privacidad lo recoge ya en dos puntos
- Todas las esquinas redondeadas se redibujaron como squircle (curvatura continua): chips, tarjetas, barra inferior. Tamaños y colores intactos: la esquina ya no «se detiene» donde el arco se junta con la recta

**v0.27.0: inicio de sesión con Google**

- La pantalla de acceso estrena «Continuar con Google»: Credential Manager devuelve un token de ID, el servidor lo verifica y el primer acceso crea la cuenta
- En ese primer acceso se traen el nombre y la foto de Google: la imagen se descarga, se recorta en cuadrado y se sube por la misma vía que un avatar elegido a mano
- Google es un atajo, no un requisito: el registro, el acceso y el restablecimiento por correo siguen igual, y la app funciona entera sin cuenta y sin conexión
- Si el teléfono no tiene servicios de Google Play, o si cancelas el selector de cuentas, verás una frase clara en lugar de un «no se pudo iniciar sesión» genérico

**v0.26.9: la barra inferior alemana ya no recorta texto**

- La pestaña de repaso usaba el título de la página («Wiederholung», 12 caracteres), más ancho que una casilla, así que la última letra se salía del fondo redondeado. Ahora la pestaña tiene su propia etiqueta corta y en alemán se lee «Üben»

**v0.26.7 – v0.26.8: la política se pone al día y los datos aprenden de quién son**

- La política de privacidad ya describe el formulario de comentarios de la app: se envían tu texto, un correo si decides darlo y —**solo si marcas la casilla**— datos de diagnóstico (versión de la app, versión de Android, modelo, idioma de la interfaz y último registro de fallo). Versión de los términos 2026-11-05; no hay que volver a aceptar
- Los avatares pertenecen a la cuenta: al cerrar sesión desaparece de la pantalla, y al entrar con otra cuenta se ve el suyo (o la inicial si no tiene), nunca el anterior
- Corregido un fallo silencioso: tras borrar y volver a subir un avatar, la revisión en la nube volvía a 1 y los demás dispositivos nunca recibían el nuevo
- El progreso también sabe de quién es: cerrar sesión conserva el progreso local y permite seguir sin conexión; volver a la misma cuenta fusiona como antes, y entrar en otra sustituye lo local por los datos de esa cuenta en vez de arrastrar el progreso anterior

**v0.26.6: privacidad antes de registrarse**

- Crear una cuenta ahora exige aceptar la política de privacidad. El texto completo (10 secciones) viaja dentro de la app y se lee sin conexión, sin WebView; en chino simplificado, tradicional e inglés, y el resto de idiomas muestra inglés
- Puedes releerla en Ajustes → Acerca de → Política de privacidad; al iniciar sesión o restablecer la contraseña no se vuelve a preguntar

**v0.26.4 – v0.26.5: dispositivos conectados y un splash que coincide con el icono**

- Ajustes → Cuenta ahora tiene **Dispositivos conectados**: plataforma, versión y último uso de cada sesión, con opción de revocar. También puedes revocar el dispositivo actual; el diálogo avisa de que se cerrará la sesión y el progreso se conserva
- La bandera de la cima en el splash salía como un triángulo alto y estrecho: la ruta tenía factor de escala en x pero no en y. Corregido para coincidir punto por punto con el icono; el antiguo `ic_splash_mark` se redibujó con la misma rejilla
- Los subtítulos largos ya no estiran las filas de Ajustes: título y subtítulo se limitan a una línea, y siete idiomas recibieron textos más cortos (en italiano se recortaba la propia versión)
- Se quitó el acceso a insignias de la pestaña «Perfil»; las insignias están en la página de perfil

**v0.25.0 – v0.26.3: cuentas en la nube y un nombre nuevo**

- Las cuentas ya son reales: registro e inicio de sesión por correo contra un backend alojado, sincronización de progreso y avatar, y «entra en otro dispositivo y lo recuperas». Sigue siendo opcional: la app funciona entera sin cuenta y sin conexión
- Perfil local: avatar con recorte 1:1 (zoom, arrastre, rotación) y nombre editable; se respeta la orientación EXIF, así que las fotos verticales ya no salen tumbadas
- Eliminar cuenta en Ajustes → Cuenta, con un diálogo que detalla qué se borra (registro en el servidor, progreso, insignias, avatar, nombre) y qué se conserva (tema, idioma, ruta)
- «Restablecer el progreso» pasa a Ajustes y pide confirmación; ya no borra de paso el nombre, el avatar ni el idioma
- De ASCENT a **AscentRoam** (ascentroam.com); el package id ahora es `com.ascentroam.app` — convive con la versión antigua, pero en el teléfono son dos apps distintas
**v0.24.0: listo para Google Play**

- Cada Release incluye ahora dos archivos: el APK para instalar a mano y `ascent-<tag>-release.aab` para Google Play
- Páginas de memoria de 16 KB: comprobado, no hay que cambiar nada. Las cuatro bibliotecas nativas (Filament, gltfio, filament-utils, androidx.graphics.path) alinean cada segmento `PT_LOAD` a 0x4000, y el APK las guarda sin comprimir y alineadas a 16 KB
- `targetSdk` 34 → 36 y `compileSdk` igual; AGP 8.5.2 → 8.9.2, Gradle 8.9 → 8.11.1. Desde API 35 el sistema impone edge-to-edge, así que la app llama a `enableEdgeToEdge()` y reserva los márgenes `safeDrawing` en el layout raíz en vez de confiar en los atributos de color de la barra de estado
- `tools/check_16k.py` y una comprobación en CI: una compilación que falle cualquiera de las dos, o que apunte por debajo de 35, ya no llega a publicarse
- La vista 3D solo muestra la información de fps, backend y bloom en modo desarrollador; los usuarios normales ya no ven esa línea
- Restablecer una insignia en el área de pruebas ahora pide confirmación (se retira a los 4 s), así un toque accidental ya no la borra
- La compilación debug usa su propio package id (`com.ascent.climb.debug`) y puede convivir con la versión release en el mismo teléfono

**v0.23.3: la lección de nubes crece**

- Montaña 6 → 18 preguntas, senderismo 5 → 12, cada pregunta con una foto distinta; la galería pasó de 7 a 31 imágenes (NOAA NESDIS y galerías públicas del NWS)
- Entran cirrocúmulos, altostratos, estratocúmulos, cúmulos congestus, agujeros con estela, fractus, arcus, nubes de pared, niebla de radiación en el valle y estelas de condensación; cada tipo lleva dos o tres fotos y pregunta primero el reconocimiento, luego la tendencia y por último qué hacer
- El fondo del ejercicio de tiempo pasa de 63 a 68. Al responder, la vista se detiene en la cabecera de la explicación, así una foto alta ya no sale de pantalla

**v0.23.0 – v0.23.2: ajuste inicial y lección de nubes**

- En el primer arranque solo se preguntan dos cosas: montaña o senderismo, y el idioma —se previsualiza al momento y se guarda al pulsar continuar
- Bloqueo en vertical; el interruptor «mostrar respuesta» del modo desarrollador cubre también los ejercicios
- Dos lecciones de lectura de nubes; la pantalla de ejercicios muestra las imágenes y las abre a pantalla completa

**v0.22.0: la pantalla de entrenamiento ya entrena**

- Dos ejercicios activos: un compás respiratorio 4-4 de cinco minutos (ciclo de 8 segundos con suavizado coseno) y cuatro series de 30 segundos de cadencia de paso con crampones (un paso cada 1,2 s, alternando pies)
- Ambos registran el tiempo **real**: si terminas antes se guarda lo practicado, no la duración completa; por debajo de 15 segundos no se registra nada
- Las de material y meteorología aparecen como «próximamente» en lugar de filas muertas

**v0.21.2: compilaciones firmadas en release** — el APK de Releases pasa a firma de release y R8: 30 MB en vez de 41 MB. En equipos con una build debug anterior hay que desinstalar primero, lo que borra los datos locales.

**v0.21.1: tres correcciones**

- El manual estaba vacío en todos los idiomas salvo los dos chinos. El filtro «Todo» guardaba su etiqueta traducida como valor del filtro; al cambiar de idioma ese valor no coincidía ni con el nuevo «Todo» ni con ninguna categoría, y los 35 artículos se filtraban
- En francés y español las etiquetas de la barra inferior se cortaban en pantallas estrechas: el indicador era casi un círculo y una palabra de 13 caracteres se salía. Ahora es un rectángulo redondeado y el tamaño se ajusta a la etiqueta más ancha
- El radio del marco exterior ya no recorta el primer y el último elemento seleccionado

**v0.20.19 – v0.21.0: superficies de arcilla**

- Las tarjetas son de arcilla: cuatro capas por tarjeta — sombra exterior, luz de borde, un breve brillo superior y un sombreado interior. La sombra se dibuja con `BlurMaskFilter` fuera de pantalla y se cachea por tamaño y radio. `Modifier.blur()` exige API 31 y el proyecto arranca en 26; `Modifier.shadow()` no puede hacer una sombra de dos capas con color
- Cinco pantallas rediseñadas: perfil, repaso, entrenamiento y manual, y luego la página «Mi». El brillo se recogió en un labio de 20 dp, el contorno pasó de 1 píxel físico a dp y la sombra se dividió en volumen más contacto — antes las tarjetas parecían semitransparentes porque el brillo se comía sus bordes
- Cada categoría del manual tiene su color (material azul acero, cuerdas turquesa, nieve y hielo índigo, medicina rojo, criterio ámbar, planificación verde, liderazgo magenta); las fichas son color plano sin degradado y la portada del detalle toma el color de la categoría
- Varios logros desbloqueados seguidos ya no se superponen: la vista 3D se reconstruye por id de logro y el fondo permanece opaco entre diálogos

**v0.20.18: nuevo diorama del Everest**

- El modelo de «Climbing Grand Slam» se rehízo pensando en el detalle: las banderas de oración pasan a 0,42 × 0,26 mm (antes invisibles en el móvil), sus cuerdas se apoyan en dos montones de piedra y cada bandera se comprueba contra la nieve, y las piezas pequeñas muestrean la malla del terreno en vez de lanzar rayos a toda la escena
- El icono viene del nuevo render hero; la pose y el encuadre no cambian

**v0.20.17: se acabó el giro accidental**

- Al levantar un dedo tras el pellizco se interpretaba como arrastre de un dedo, con el punto de referencia a un palmo de distancia: la insignia saltaba y ese salto pasaba al impulso. Ahora el gesto es una máquina de estados: al empezar el gesto de dos dedos se ignora el dedo restante, y el pellizco no deja inercia
- Con la vista ampliada nada se mueve solo, y volver a la cara frontal es un giro suave en vez de un salto

**v0.20.16: acércate a los detalles**

- El pellizco llegaba como máximo a 1,25×, así que los nombres de los picos y las alturas seguían ilegibles en el móvil. Ahora llega a 5,5×
- Con dos dedos a distancia fija, arrastrar desplaza la vista hasta las esquinas; con un dedo sigue girando. Doble toque restablece zoom y desplazamiento, y bajo el título de la insignia hay una breve guía de gestos

**v0.20.15: las cuarenta insignias ya son 3D**

- Llegan las seis últimas: Eight K Grad (birrete), Final Exam (medalla de cumbre con bandera), Five Zones (placa con suela de zapatilla), Fourteen Peaks (panorámica 2,5:1 de los catorce ochomiles), Two Tracks (bandeja de dos vías) y Full Route (un bloque de terreno del Everest, la única pieza que no es medalla)
- El icono de cada insignia es ahora el render del propio modelo, así que las ilustraciones dibujadas desaparecen del muro
- Full Route necesita su propia pose: se apoya en su base, así que se salta el giro de 90° de las medallas planas y se gira la placa hacia la cámara; su render está sobre gris, no negro, y el recorte se hace contra ese gris
- Modelos 34 → 40; paquete 39,4 → 40,6 MB

**v0.20.14: las insignias se abren en cualquier sitio**

- Ya no hace falta entrar en la zona de pruebas de desarrollo: toca cualquier insignia desbloqueada en «Mi perfil» o en el muro y se abre a pantalla completa. La vista se superpone a la app en vez de sustituir la página, así que al volver sigues donde estabas —con la posición de la lista— y la barra inferior queda tapada
- «Trail Finish» seguía mostrando el icono de reserva compartido aunque su modelo ya estaba; ahora apunta al icono renderizado
- «Two Tracks» tenía como icono la fotografía de una persona —un marcador heredado—. Ahora usa una placa dibujada (esmalte azul marino, borde de latón, dos rutas discontinuas al pico) y la foto ya no viaja en el paquete

**v0.20.13: seis modelos de insignia más**

- La biblioteca pasa de 28 a 34: 6.000 m de aprendizaje, regreso, huellas de siete días y de tres semanas, veinte carreras y un mosquetón en D para «la seguridad primero»; self_arrest reexportado
- El recorte de iconos ahora también elimina el fondo *encerrado* por la forma de la insignia: el agujero central del mosquetón y las perforaciones de una tarjeta troquelada salían como discos negros macizos. Cada región cerrada se juzga por separado: un color uniforme igual al fondo cuenta como agujero, los degradados se quedan. Paquete 38.5 → 39.4 MB

**v0.20.11: iluminación y fondo de la vista 3D de insignias**

- La vista del emblema usaba dos luces, así que el metal solo tenía un brillo curvo y el relieve quedaba plano. Ahora son cinco luces direccionales — clave, superior, relleno frontal, contorno y un rebote tenue desde abajo — con la iluminación total sin cambios: gana profundidad sin lavarse
- Un segundo fondo más oscuro (un atardecer synthwave desenfocado hasta dejar solo manchas de color) va con el modo oscuro. La píldora de arriba a la derecha alterna claro y oscuro, sigue el ajuste del sistema por defecto y recuerda la elección; solo afecta a esta pantalla

**v0.20.8 – v0.20.10: pantalla de inicio**

- La pantalla de inicio pasa a arcilla: un disco blanco con sombreado ceñido y de borde nítido, la marca del pico y, en lugar del eslogan anterior, una cita al azar de un montañero — Mallory, Whymper, Muir, Boukreev, Viesturs, Tabei, Messner, Lowe o Bonatti. Se desvanece a los 1,7 s y con movimiento reducido apenas aparece. Nada más de la app ha cambiado Desde la v0.20.9 el splash del sistema ya no muestra ningún logo: el tema de arranque es solo el mismo color de fondo, así que la pantalla de arcilla empieza sobre un campo blanco (o casi negro). Cada cita va en su idioma original

**v0.20.6 – v0.20.7: calidad de dibujado de las insignias**

- El bloom va por defecto a máxima calidad: 256 px, cuatro niveles, MEDIUM. La rebaja automática antigua juzgaba desde el primer fotograma, así que unos cientos de milisegundos compilando shaders bastaban para apagarlo el resto de la sesión. Ahora espera 2,5 s, tolera fotogramas de 50 ms (20 fps) durante tres ventanas seguidas y baja en dos pasos: completo → reducido → apagado
- 4x MSAA se activa donde el controlador lo admite, comprobando la capacidad antes de crear la swap chain; si el intento falla, se vuelve a dibujar sin MSAA y se recuerda el fallo, para que una insignia nunca deje de verse por un ajuste de antialiasing

**v0.20.4 – v0.20.5: correcciones pequeñas**

- El modo desarrollador es invisible hasta desbloquearlo: toda la sección de ajustes, incluido «Desactivado · toca 7 veces el número de versión», deja de dibujarse para el usuario normal. El contador de siete toques sigue funcionando, pero ya no cuenta en voz alta
- La posición de desplazamiento también sobrevive dentro de la zona de pruebas de logros: entrar en la vista 3D de una insignia y volver, y pasar de ajustes a la zona de pruebas y volver
- El diálogo de desbloqueo ya no se cierra con un toque perdido: el primer toque en el fondo solo lo arma y muestra «Toca otra vez para cerrar»; el segundo cierra. «Aceptar» y el gesto de atrás siguen cerrando en un paso

**v0.20.0 – v0.20.3: insignias 3D**

- 34 logros se dibujan en 3D en tiempo real (Filament 1.75, glTF, metal y esmalte PBR). Arrastra para girar, pellizca para acercar, se mece despacio al soltar; el movimiento automático se queda en la cara frontal porque el reverso de una medalla es una placa lisa
- Desde la v0.20.15 las cuarenta tienen modelo; la tarjeta inclinada queda como recurso para futuras insignias
- Los diálogos de desbloqueo y vista previa usan el mismo motor, con un pedestal claro detrás del modelo (un modelo oscuro sobre tarjeta oscura desaparece) y 56 cintas desde los dos bordes. «Reducir movimiento» desactiva las cintas
- La página de exhibición se apoya en un paisaje muy desenfocado, generado por código (27 KB): cielo, cuatro crestas, niebla, sin licencias de fotos
- Direcciones de arrastre invertidas según los comentarios; la escena se aclaró y luego se replegó un poco para que las partes emisivas conserven contraste
- Las luces creadas dentro de los modelos ya sobreviven: las entidades `KHR_lights_punctual` se añaden explícitamente a la escena (las entidades del asset glTF no las incluyen) y su intensidad se escala a la exposición de la escena — 54 cd junto a una luz principal de 66.000 lux son invisibles si no. `KHR_materials_emissive_strength` se hornea en `emissiveFactor` al compilar, y el bloom queda activo, desactivándose solo si el tiempo de fotograma supera los 28 ms
- La biblioteca de modelos pasó de 17 a 34 en este tramo: rachas, perfectos, repaso, retirada, fin de senderismo y tres reexportaciones; paquete 21 → 39 MB
- **Los iconos de insignia salen ahora de los modelos**: el render frontal se recorta de su fondo negro a un icono transparente de 256 px, así que el muro, el diálogo de desbloqueo y la vista 3D muestran el mismo objeto. Las ilustraciones de IA de esas insignias se descartaron
- Ganancia del foco simplificada a 5× (el foco propio del modelo apunta al cuerpo de la medalla, ninguna ganancia lo hace visible de frente — eso se arregla en el origen de Blender), bloom bajado a 0,05
- v0.20.3: la posición de una lista sobrevive al viaje a una pantalla secundaria (ajustes → idioma, manual → artículo, perfil → ajustes, repaso → lección), y volver de una lección ya no reinicia el paginador de la ruta a la primera página

**v0.19.25 – v0.19.30: trabajo en la app**

- Logros realineados con el banco de 89 lecciones. `full_route` ahora significa las 68 lecciones de alta montaña — antes decía 66 y se juzgaba contra el itinerario abierto, así que terminar solo senderismo daba el «gran slam teórico». `five_zones` pasó a «seis zonas», acorde con las seis unidades de alta montaña. Cinco logros de senderismo añadidos, 35 → **40**
- El progreso de logros se calcula sobre los dos itinerarios en vez de sobre el elegido, así que cambiar de itinerario ya no mueve la meta
- Iconos de itinerario redibujados como siluetas macizas — pico nevado y bota de montaña — sustituyendo los caracteres `▲` / `≡` de la hoja; las píldoras superiores llevan los mismos dos a 14 dp
- Logo de arranque reducido un 40 %
- Pantalla de comentarios en el perfil, que publica en Formspree con salida por correo y portapapeles; el gestor de fallos guarda las últimas cinco excepciones no capturadas en el almacenamiento privado de la app
- Perfil y portada contaban el total de lecciones completadas contra las del itinerario actual, mostrando «68 / 21» al cambiar; corregido

La v0.19 es la ampliación de contenido; la estructura del banco y la lógica de puntuación no cambian.

- Lecciones 47 → 89: alta montaña ahora 68 (unidades de 6000 / 7000 / 8000 m, los catorce ochomiles), más 21 lecciones nuevas de senderismo
- Preguntas 711 → 1.533 (9.422 claves), manual 31 → 35 artículos (enterramiento y reanimación en alud, el trío de aludes, cuerdas fijas, cruce de ríos), banco v15 → v19
- **Nueve idiomas completos en las cuatro capas de contenido**: inglés, chino tradicional, japonés, ruso, alemán, español, francés, sueco e italiano. Sus claves coinciden con el inglés (10.554 / 10.554), así que nada vuelve atrás en tiempo de ejecución
- El alemán usa la forma impersonal con man, el español tutea con tú, el francés trata de vous, el sueco y el italiano de du / tu; cada uno sigue sus convenciones numéricas — alemán, español e italiano escriben 1.000 m, francés y sueco 5 000 m, todos con coma decimal
- Se eliminaron claves huérfanas de ediciones anteriores (`q.l2#5.c`, `m15#17.c`, `m16#18.c`, `m16#22.c`, `m16#24.c`) en los nueve idiomas, dejando cada conjunto limpio e idéntico
- El chino tradicional pasa por OpenCC s2twp más una tabla de terminología, validado por regresión contra las traducciones existentes (cero diferencias); el japonés es traducción real, con un registro para el banco y otro para el manual
- `tools/i18n/` ofrece tres comandos (`status.py` / `prep.py` / `apply.py`) para los nueve idiomas; el chino tradicional tiene además `tw.py` y `tw_entry.py`
- El banco está repartido en archivos: un solo archivo Kotlin de unas 2.500 entradas tumba el compilador, así que cada una de las nueve lenguas se parte en tres (`Pack*Quiz.kt` / `Quiz2` / `Quiz3`)

De la v0.16 a la v0.18 todo fue trabajo multilingüe; la estructura del banco y la lógica de puntuación no cambiaron.

- Textos de interfaz divididos en 10 conjuntos `res/values*`; el idioma se fija a mano o sigue al sistema, con efecto inmediato
- Nueva capa de contenido `data/i18n/`, cuatro paquetes por idioma: entrada, puntos clave, cuerpo del manual, banco de preguntas. 4.727 elementos por idioma
- Las cuatro capas completas en los nueve idiomas traducidos (zh-TW, en, ja, de, fr, es, it, ru, sv); los ocho distintos del inglés verificados clave a clave contra el original, cero faltantes
- Terminología alineada con el uso de cada idioma; dosis, niveles de alud, pendientes y temperaturas sin tocar
- Añadido `tools/i18ncheck.py` para ver la cobertura de las cuatro capas con un comando — se acabó el «traducido, pero falta una lección»
- De paso se corrigieron varios textos: un error de coma antes de raya (140 en sueco, 5 en alemán y en español), dos respuestas de rellenar con comilla sobrante y tres decimales franceses

Antes:

- v0.15.1: limpieza de textos dentro de la app, fuera los marcadores literales `**`, reescritura de varias explicaciones, la pantalla de acceso deja de prometer una sincronización no implementada
- v0.15.0: nueve artículos más del manual a partir de libros chinos (h23–h31), nueva categoría «liderazgo en el medio natural», 22 → 31 artículos
- v0.14.0: seis artículos de guía de SEVEN SUMMIT TREKS
- v0.13.x: ajustes, página de perfil, muro de insignias; gesto de atrás en pantallas secundarias

</details>

## Apoyar AscentRoam

AscentRoam es un proyecto de aprendizaje de montaña desarrollado de forma independiente y abierto gratis. No hay anuncios ni desbloqueos de pago. Si te resulta útil y quieres que siga desarrollándose y manteniéndose, puedes apoyarlo voluntariamente a través de Afdian.

**Todo apoyo es una donación sin contrapartida**: no da funciones extra, contenido digital, insignias exclusivas ni ningún otro derecho. Todos los usuarios tienen siempre la misma experiencia. Cada aporte se destina a mantener el proyecto en marcha.

- [Afdian](https://afdian.com/a/ascent)
- [Ko-fi](https://ko-fi.com/ascentroam)

Gracias por caminar con nosotros.

<img src="assets/readme/divider.svg" width="100%" alt="">

## Licencia

PolyForm Noncommercial License 1.0.0 — solo uso no comercial. El uso comercial requiere permiso escrito aparte; véanse `LICENSE` y `NOTICE`.
