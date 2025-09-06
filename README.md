# Aplicación Web de Registro y Login de Usuarios

Esta es una aplicación web desarrollada con Spring Boot y Thymeleaf para la gestión de usuarios. Incluye un sistema de registro y autenticación basado en sesiones, gestionado por Spring Security.

## ✨ Características

-   **Framework:** Spring Boot 3.2.5
-   **Lenguaje:** Java 17
-   **Seguridad:** Spring Security (autenticación basada en formularios y sesiones)
-   **Motor de Plantillas:** Thymeleaf
-   **Gestión de Construcción:** Apache Maven
-   **Base de Datos:** H2 (En memoria)
-   **Servidor:** Tomcat embebido

## 🚀 Requisitos Previos

Para poder construir y ejecutar el proyecto, necesitarás tener instalado:

-   JDK (Java Development Kit) en su versión 17 o superior.
-   Apache Maven.

## ⚙️ Instalación y Ejecución

Sigue estos pasos para poner en marcha la aplicación en tu entorno local:

1.  **Clona el repositorio:**
    ```sh
    git clone <URL_DEL_REPOSITORIO>
    ```

2.  **Navega al directorio del proyecto:**
    ```sh
    cd servicio-web-caso
    ```

3.  **Ejecuta la aplicación con Maven:**
    ```sh
    mvn spring-boot:run
    ```

4.  Una vez iniciada, la aplicación estará disponible en `http://localhost:8082`.

## 🔧 Configuración

El archivo principal de configuración se encuentra en `src/main/resources/application.properties`.

-   **Puerto del servidor:** La aplicación se ejecuta en el puerto `8082`.
    ```properties
    server.port=8082
    ```
-   **Base de datos H2:** Se utiliza una base de datos en memoria. Los datos se perderán cada vez que se reinicie la aplicación.
    ```properties
    spring.datasource.url=jdbc:h2:mem:testdb
    ```
-   **Consola H2:** Puedes acceder a la consola de H2 para inspeccionar la base de datos en:
    `http://localhost:8082/h2-console`
    (Usa la URL de JDBC `jdbc:h2:mem:testdb`).

## 📖 Guía de Uso

La aplicación cuenta con las siguientes vistas:

---

### 1. Registro de Usuario

-   **Funcionalidad:** Permite a un nuevo usuario crear una cuenta.
-   **Ruta:** `/registro`
-   **Acceso:** Público.
-   **Descripción:** Un formulario solicita un correo electrónico y una contraseña. Al registrarse con éxito, el usuario es redirigido a la página de inicio de sesión.

---

### 2. Inicio de Sesión

-   **Funcionalidad:** Autentica a un usuario existente.
-   **Ruta:** `/login`
-   **Acceso:** Público.
-   **Descripción:** Un formulario solicita el correo y la contraseña del usuario. Si las credenciales son correctas, el usuario es redirigido a la página de bienvenida (`/home`).

---

### 3. Página de Inicio

-   **Funcionalidad:** Página de bienvenida para usuarios autenticados.
-   **Ruta:** `/home`
-   **Acceso:** Requiere autenticación.
-   **Descripción:** Muestra un mensaje de bienvenida con el correo del usuario y un botón para cerrar sesión.

---

### 4. Cierre de Sesión

-   **Funcionalidad:** Cierra la sesión del usuario actual.
-   **Ruta:** `/logout` (manejado por Spring Security)
-   **Acceso:** Requiere autenticación.
-   **Descripción:** El botón "Cerrar Sesión" en la página de inicio (`/home`) realiza un `POST` a `/logout`, invalida la sesión y redirige al usuario a la página de login.

---

## 🛠️ Construido con

-   [Spring Boot](https://spring.io/projects/spring-boot)
-   [Spring Security](https://spring.io/projects/spring-security)
-   [Thymeleaf](https://www.thymeleaf.org/)
-   [Apache Maven](https://maven.apache.org/)
-   [H2 Database](https://www.h2database.com)
