# Documento de Resumen Técnico: Integración y Despliegue
**Proyecto:** Gestión de Convenios (Caso 004D)  
**Aplicación Android:** `com.example.prueba_movil`  
**Backend:** Microservicio Spring Boot (`ventas-backend`) + Base de Datos H2  

---

## 1. Resumen Ejecutivo
Se completó el proceso de configuración, empaquetado firmado (`release`) e integración *end-to-end* entre la aplicación móvil Android y el microservicio backend en Spring Boot con persistencia en base de datos H2. La aplicación ahora compila e instala un APK firmado estable y sincroniza en tiempo real las operaciones CRUD entre el emulador Android y el servidor local.

---

## 2. Nuevas Configuraciones y Componentes Agregados

### 2.1. Firma Digital y Generación de APK `release` (Android)
En el archivo `app/build.gradle.kts` se incorporaron los siguientes ajustes para la compilación de producción:

* **Bloque `signingConfigs`:** Se vinculó el almacén de llaves `release-key.jks` con el alias `ventas_key` para firmar digitalmente cada versión `release`.
* **Bloque `buildTypes.release`:**
  * Se asoció la firma digital mediante `signingConfig = signingConfigs.getByName("release")`.
  * Se estableció `isMinifyEnabled = false` y `isShrinkResources = false` para garantizar la estabilidad total en tiempo de ejecución de **Room**, **Retrofit/Gson**, **CameraX** y **ML Kit**, evitando la eliminación o renombramiento de clases generadas por KSP.
* **Reglas de R8/ProGuard (`app/src/main/keepRules/rules.keep`):** Se documentaron y limpiaron reglas de retención para Room (`RoomDatabase`, `@Entity`), modelos/DTOs (`model.**`, `data.**`) y exclusión de advertencias de `org.slf4j.**`.
* **Empaquetado de Pruebas (`packaging`):** Se excluyeron archivos duplicados de licencia (`/META-INF/LICENSE.md` y `/META-INF/LICENSE-notice.md`) para permitir la ejecución limpia de pruebas con JUnit 5, Kotest y MockK.

### 2.2. Conexión de Red en la Aplicación Móvil (`RetrofitClient.kt`)
Se dejó operativa la comunicación HTTP desde el cliente móvil hacia servicios externos y hacia el backend local:

* **Cliente Microservicio Propio (`ventaApiService`):** Configurado con la URL base `http://10.0.2.2:8080/`, utilizando la dirección puente oficial del emulador Android hacia el `localhost:8080` del equipo anfitrión.
* **Cliente API Externa (`apiService`):** Integrado con `MockApiService` mediante Retrofit y `GsonConverterFactory`.

### 2.3. Backend Spring Boot y Persistencia en H2 (`ventas-backend`)
Se configuró y puso en marcha el servidor REST en el puerto **8080** conectado a una base de datos H2 con persistencia en disco:

* **Archivo `application.properties`:**
  * Puerto del servidor: `8080`.
  * Base de datos persistente en archivo local: `jdbc:h2:file:./data/ventasdb;AUTO_SERVER=TRUE`.
  * Credenciales configuradas: usuario `sa` y contraseña vacía.
  * Gestión automática del esquema: `spring.jpa.hibernate.ddl-auto=update` (creación automática de `tabla_ventas`).
  * Monitoreo SQL en tiempo real: `spring.jpa.show-sql=true`.
  * Consola web de administración H2 habilitada en `/h2-console`.

* **Endpoints REST disponibles (`VentaController` en `/api/ventas`):**

| Método HTTP | Ruta | Descripción | Rol / Uso Principal |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/ventas` | Obtiene el listado completo de ventas registradas. | Consulta general / Supervisor |
| `GET` | `/api/ventas/pendientes` | Filtra las ventas con estado `"Pendiente"`. | Digitador |
| `GET` | `/api/ventas/{id}` | Obtiene el detalle de una venta específica por ID. | Consulta individual |
| `POST` | `/api/ventas` | Crea una nueva venta (asigna `"Pendiente"` por defecto). | Vendedor |
| `PUT` | `/api/ventas/{id}` | Actualiza todos los campos de una venta existente. | Supervisor |
| `PATCH` | `/api/ventas/{id}/estado` | Cambia el estado de una venta (aprobar/rechazar). | Digitador |
| `DELETE` | `/api/ventas/{id}` | Elimina una venta por su identificador. | Supervisor |

*(Todos los endpoints cuentan con `@CrossOrigin(origins = "*")` habilitado).*

---

## 3. Incidentes Resueltos Durante la Integración

| Problema Detectado | Causa Raíz | Solución Aplicada |
| :--- | :--- | :--- |
| Cierre inmediato del APK (`keeps stopping` / error en `AppDatabase_Impl`) | Ofuscación de R8 eliminando o renombrando clases generadas por Room/KSP. | Desactivación controlada de minificación (`isMinifyEnabled = false`) en el bloque `release` de `app/build.gradle.kts`. |
| Error `R8: Missing class org.slf4j.impl.StaticLoggerBinder` | Referencia transitiva de librerías a SLF4J no presente en Android. | Se agregó `-dontwarn org.slf4j.**` en `rules.keep` y se estabilizó la compilación sin minificación R8. |
| Error `Unable to delete directory app\build` en `clean` | El proceso Gradle Daemon en Windows mantenía bloqueados archivos `.jar` en `lint-cache`. | Se detuvo el daemon con `.\gradlew --stop` y se ejecutó `.\gradlew assembleRelease`. |
| Error `INSTALL_FAILED_UPDATE_INCOMPATIBLE` al instalar APK | Conflicto de firmas digitales entre la versión previa `debug` y la nueva versión firmada `release`. | Desinstalación previa del paquete `com.example.prueba_movil` vía `adb uninstall` e instalación limpia del `app-release.apk`. |
| Error H2 `Wrong user name or password [28000-252]` al iniciar Spring Boot | Archivo previo `.mv.db` en la carpeta `./data` con credenciales desactualizadas o espacios en `application.properties`. | Eliminación de la carpeta `./data` para regenerar la base de datos limpia y estandarización de `application.properties`. |

---

## 4. Verificación de Funcionamiento (Entorno Activo)
Se comprobó exitosamente la conectividad en paralelo:
1. **Servidor Spring Boot:** Levantado en `http://localhost:8080` con Tomcat activo y creación automática de `tabla_ventas`.
2. **Visor de API y Base de Datos:** Acceso validado en `http://localhost:8080/api/ventas` y en la consola H2 (`http://localhost:8080/h2-console`).
3. **APK Firmado (`app-release.apk`):** Instalado en el emulador Pixel 6 y conectado en vivo al backend mediante `10.0.2.2:8080`, reflejando las operaciones en la consola de Hibernate y en la base de datos H2.

---

## 5. Lista de Verificación Final para la Entrega
Antes de cerrar el repositorio y subir la entrega, confirma estos puntos finales:

- [ ] **Respaldar el APK firmado:** Copiar `app/build/outputs/apk/release/app-release.apk` dentro de una carpeta `apk/` en la raíz del proyecto para asegurar que quede versionado en Git.
- [ ] **Evidencia de firma:** Tomar captura de pantalla donde aparezcan juntos `app-release.apk` y `release-key.jks`.
- [ ] **Cobertura de pruebas unitarias:** Ejecutar `VentaRepositoryTest`, `VentaViewModelTest` y `QrViewModelTest` con *Run with Coverage* para verificar el cumplimiento del umbral exigido (al menos 80%).
- [ ] **Flujo completo de roles:** Verificar creación (Vendedor), validación/rechazo (Digitador) y edición/eliminación (Supervisor) sincronizados con H2.
- [ ] **Documentación y Git:** Incorporar este resumen y las capturas en el `README.md`, subir los commits de todos los integrantes al repositorio y actualizar el tablero (Trello / AVA).