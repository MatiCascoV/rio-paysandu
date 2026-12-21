# Política de privacidad de Mi Río UY

**Última actualización:** 6 de noviembre de 2026

## Quién la hace

**Mi Río UY** (identificador de la app: `uy.miriouy.app`) es una aplicación comunitaria que muestra el nivel
del río Uruguay en Paysandú. **No es una app oficial**: no tiene vínculo con CARU, el Cecoed, el Sinae ni
ningún organismo del Estado.

Responsable: **Matías Casco** (persona física, Uruguay).
Contacto de privacidad: **mcasco.paysandu@gmail.com**.

## Qué datos usa la app

**No hay cuentas, registro ni inicio de sesión.** La app no te pide nombre, correo, teléfono ni ningún dato
personal, no usa tu ubicación, no tiene publicidad y no usa Google Analytics ni informes de fallos.

**Primer arranque:** la primera vez que abrís la app te pregunto si querés avisos de crecida. «Activar avisos» prende el aviso urgente (desde alerta) y el resumen del día, y recién ahí la app pide el permiso de notificaciones y te suscribe a los temas. «Ahora no» deja todo apagado y sin suscripciones. Lo podés cambiar cuando quieras en la pestaña Avisos.

**Importante:** apagar los avisos quita las suscripciones a los temas, pero **no borra el identificador de instalación**: Firebase se lo asigna a la app desde que se abre y sigue hasta que la desinstales (o borres sus datos).

Lo único que la app hace por su cuenta fuera de tu teléfono es esto. (Aparte, hay dos cosas que pasan solo si vos las iniciás: el correo del botón «Reportar un problema» y el enlace a GitHub; se explican más abajo.)

| Dato | Para qué | Quién lo recibe |
|---|---|---|
| Un **identificador de instalación y un token de notificaciones** que genera Firebase Cloud Messaging (FCM) en tu teléfono **desde que abrís la app, aunque no actives ningún aviso** | Que Google pueda entregarte los avisos de nivel del río en ese teléfono, si los pedís | Google (Firebase). Yo, como autor de la app, **no recibo ni guardo** ese identificador. |
| Los **temas de avisos** a los que te suscribe la app **solo si elegís activarlos** (en la pantalla de primer arranque o en la pestaña Avisos; hasta que elegís, todo está apagado y no hay ninguna suscripción) («alerta-paysandu», «evacuacion-paysandu» y «resumen-paysandu»; según lo que elijas, la app te suscribe a uno de los dos temas urgentes y, si querés, al del resumen) | Mandarte solo los avisos que pediste | Google (Firebase). Son temas generales: no dicen quién sos. |
| Tu **dirección IP** y datos técnicos habituales de cualquier conexión (modelo de navegador/cliente, hora) | Descargar los datos del río, que están publicados en GitHub Pages (`maticascov.github.io`) | GitHub (Microsoft), que aloja los archivos. Yo no veo esos registros como un listado de usuarios. |

Los datos del río (altura, nivel, pronóstico) son de **CARU** (Comisión Administradora del Río Uruguay) y se
publican después de que un programa automático los lee y los valida. No son datos tuyos.

**Qué se guarda en tu teléfono (y no sale de él):** si activaste avisos urgentes o el resumen del día, desde
qué nivel querés el aviso, el modo claro/oscuro, el último nivel y día ya avisados (para no repetir avisos) y
una copia de los últimos datos descargados, para que la app muestre algo sin conexión. Se borra al desinstalar
la app o borrar sus datos.

**Permisos de Android:** `INTERNET` (bajar los datos) y `POST_NOTIFICATIONS` (mostrar los avisos; Android 13 o
superior te lo pregunta). La app no pide ubicación, contactos, cámara, micrófono ni almacenamiento. Para
mantener los avisos al día cuando la app está cerrada, Android puede ejecutar tareas cortas en segundo plano
(revisión cada 30 minutos); no recogen datos tuyos.

Los números de teléfono de emergencias de la app se marcan con tu aplicación de teléfono; la app no hace
llamadas por su cuenta. Los enlaces a CARU se abren en tu navegador, que tiene su propia política.

## Firebase y Google

Los avisos se entregan con **Firebase Cloud Messaging**, un servicio de **Google LLC**. Google actúa como
**encargado del tratamiento** (procesador) de lo necesario para entregar los avisos y puede tratar datos
técnicos del teléfono y de la conexión según sus propias condiciones:
<https://firebase.google.com/support/privacy>. Google puede procesar esos datos en servidores fuera de Uruguay
(por ejemplo, en Estados Unidos). **Google Analytics para Firebase está desactivado** en la app y no se usa el
identificador de publicidad.

Si tu teléfono no tiene servicios de Google, la app funciona igual: no recibe los avisos al instante, pero
revisa el río por su cuenta cada tanto.

## Reportar un problema

En la pestaña Avisos hay un botón **«Reportar un problema»**. Al tocarlo, la app abre **tu app de correo** con un
mensaje ya armado, dirigido a **mcasco.paysandu@gmail.com**. **Nada se envía solo:** el mensaje lo ves, lo podés
cambiar o borrar, y solo sale si vos tocás «Enviar» en tu correo. La app no manda nada a ningún servidor.

El mensaje viene con un espacio para que cuentes qué pasó y, debajo, unos «Datos técnicos» que podés borrar: versión
y build de la app, versión de Android, fecha y hora de tu teléfono con su zona horaria, la hora y el valor del último
dato del río que mostraba la app (y si estaba marcado como desactualizado), y si tenés prendidos el aviso urgente y
el resumen del día. **No** incluye tu identificador de Firebase ni el token de FCM, ningún identificador de
publicidad, tu ubicación, el modelo de tu teléfono, tus aplicaciones ni tu conexión.

Si lo enviás, tu correo viaja por tu proveedor de correo, y el mensaje, con tu dirección de correo, lo recibe y
conserva el responsable de la app, **solo para responderte y corregir el problema**. Esos correos se
conservan **6 meses** y después se borran. Podés pedir que te lo borren antes escribiendo a la misma dirección.

Debajo del botón hay también un enlace a **GitHub Issues** («También podés avisar en GitHub»). Ese enlace **abre
GitHub** en tu navegador: ahí hace falta una cuenta de GitHub, lo que escribas es un **reporte público** y lo trata
GitHub según su política (<https://docs.github.com/site-policy/privacy-policies/github-general-privacy-statement>).
No pongas datos personales en un reporte público.

## Cuánto tiempo se guardan los datos

- **Datos en tu teléfono:** hasta que desinstales la app o borres sus datos.
- **Identificador y token de FCM, y suscripción a temas:** los administra Google. El identificador y el token siguen
  hasta que desinstalás la app o borrás sus datos; apagar los interruptores en la pestaña Avisos solo quita las
  suscripciones a temas. Según la documentación de Firebase (consultada el 6/11/2026), Google considera «inactivo» un
  token si la app no se conectó en un mes y lo elimina por completo tras **270 días** sin actividad en Android
  (<https://firebase.google.com/docs/cloud-messaging/manage-tokens>).
- **Registros de GitHub Pages:** los conserva GitHub según su política:
  <https://docs.github.com/site-policy/privacy-policies/github-general-privacy-statement>.
- **Lo que yo guardo sobre vos:** nada, salvo los correos que me mandes vos con «Reportar un problema» (ver la sección
  siguiente). No tengo una base de datos de usuarios.

## Tus derechos (Ley 18.331 de Uruguay)

La Ley N.º 18.331 de Protección de Datos Personales y su decreto reglamentario (N.º 414/009) te reconocen, sobre
tus datos personales, los derechos de **acceso, rectificación, actualización, inclusión y supresión**, y a
iniciar la acción de *habeas data*. Como la app no me permite saber quién sos (no hay cuentas y no recibo tu
identificador de FCM), en la práctica casi no tengo datos tuyos para entregarte, corregirte o borrarte. Aun así:

- Escribime a **mcasco.paysandu@gmail.com** y te respondo dentro de los plazos legales (5 días hábiles).
- Para dejar de recibir avisos: apagá los interruptores en la pestaña Avisos (quita las suscripciones, pero el
  identificador sigue). Para que Google deje de tener el identificador: desinstalá la app o borrá sus datos.
- Los derechos sobre lo que tengan Google o GitHub los podés ejercer directamente ante ellos.
- Si creés que no se respetaron tus derechos, podés reclamar ante la **Unidad Reguladora y de Control de Datos
  Personales (URCDP)**: <https://www.gub.uy/unidad-reguladora-control-datos-personales>.

## Niños

La app **no está dirigida a menores de edad** (está pensada para personas de 18 años o más) y no recoge a sabiendas datos de nadie, tampoco de niños. Como no
hay cuentas, no sé la edad de quien la usa.

## Seguridad

Los datos del río y los avisos viajan por conexiones cifradas (HTTPS). La única excepción es el enlace «Ver en la
página de CARU», que lleva a la página de alturas de CARU (`http://190.0.152.194:8080`): CARU solo la publica sin
cifrar. Ese enlace no es tráfico de la app, se abre en tu navegador y la app lo avisa en pantalla, junto al botón
(«Esa página de CARU no usa conexión cifrada (http): no ingreses datos personales en ella»). Los avisos solo llevan un tipo y un
nivel; el texto lo arma la app con los datos publicados, y el mensaje no contiene datos personales.

## Esta app no reemplaza la alerta oficial

Mi Río UY es una ayuda comunitaria, con datos de CARU. **No reemplaza la alerta oficial**, que la dan el Sinae y
el Cecoed. Ante cualquier duda o peligro, comunicate con los canales oficiales o llamá al 911.

## Cambios en esta política

Si cambia lo que hace la app con los datos, voy a actualizar esta página y la fecha de arriba, y lo voy a
avisar en la ficha de la app. Las versiones anteriores quedan en el historial del repositorio. Esta política está publicada en
<https://github.com/MatiCascoV/rio-paysandu/blob/main/docs/play/03-politica-de-privacidad.md> (la misma URL que
abre la app y que se carga en Play Console).

## Contacto

**mcasco.paysandu@gmail.com** · Paysandú, Uruguay.
