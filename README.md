# Api-SmartParking - Servicio de Gestión de Usuarios

Esta es una aplicación web desarrollada con Spring Boot para la gestión de usuarios del sistema SmartParking. Incluye funcionalidades de registro, autenticación, visualización y actualización de perfiles de usuario, con seguridad gestionada por Spring Security.

## ✨ Características

-   **Framework:** Spring Boot 3.2.5
-   **Lenguaje:** Java 17
-   **Seguridad:** Spring Security (autenticación basada en formularios y sesiones)
-   **Base de Datos:** MySQL
-   **Acceso a Datos:** Spring Data JPA / Hibernate
-   **Motor de Plantillas:** Thymeleaf
-   **Gestión de Construcción:** Apache Maven
-   **Servidor:** Tomcat embebido

## 🚀 Requisitos Previos

-   JDK (Java Development Kit) en su versión 17 o superior.
-   Apache Maven.
-   Un servidor de base de datos MySQL activo.

## ⚙️ Instalación y Ejecución

1.  **Clona el repositorio:**
    ```sh
    git clone <URL_DEL_REPOSITORIO>
    ```

2.  **Navega al directorio del proyecto:**
    ```sh
    cd Api-SmartParking
    ```

3.  **Configura la base de datos** (ver sección siguiente).

4.  **Ejecuta la aplicación con Maven:**
    ```sh
    mvn spring-boot:run
    ```

5.  Una vez iniciada, la aplicación estará disponible en `http://localhost:8082`.

## 🔧 Configuración

El archivo principal de configuración se encuentra en `src/main/resources/application.properties`.

-   **Puerto del servidor:** La aplicación se ejecuta en el puerto `8082`.
    ```properties
    server.port=8082
    ```
-   **Base de datos MySQL:** Se debe configurar la conexión a la base de datos MySQL. La aplicación creará la base de datos `smartparking_db` si no existe.
    ```properties
    # Reemplaza 'root' y '215190' con tus credenciales de MySQL
    spring.datasource.url=jdbc:mysql://localhost:3306/smartparking_db?createDatabaseIfNotExist=true
    spring.datasource.username=root
    spring.datasource.password=215190
    ```
-   **Gestión de Esquema de BD:** La propiedad `spring.jpa.hibernate.ddl-auto=update` le indica a Hibernate que actualice el esquema de la base de datos (tablas, columnas, etc.) al arrancar la aplicación.

## 📖 Guía de Uso (Endpoints)

La aplicación cuenta con las siguientes vistas y funcionalidades:

---

### 1. Registro de Usuario (`/registro`)
-   **Acceso:** Público.
-   **Descripción:** Un formulario permite a un nuevo usuario crear una cuenta proporcionando sus datos personales (nombre, cédula, correo, etc.). Al registrarse con éxito, es redirigido a la página de inicio de sesión.

---

### 2. Inicio de Sesión (`/login`)
-   **Acceso:** Público.
-   **Descripción:** Un formulario solicita el correo y la contraseña. Si las credenciales son correctas, el usuario es autenticado y redirigido a la página de bienvenida (`/home`).

---

### 3. Página de Inicio (`/home`)
-   **Acceso:** Requiere autenticación.
-   **Descripción:** Muestra un mensaje de bienvenida y los datos del usuario autenticado. Proporciona un enlace para editar el perfil y un botón para cerrar sesión.

---

### 4. Edición de Perfil (`/perfil`)
-   **Acceso:** Requiere autenticación.
-   **Descripción:** Muestra un formulario con los datos editables del usuario (correo, celular) y un campo para una nueva contraseña. Los datos no editables como el nombre y la cédula también se muestran.

---

### 5. Actualización de Perfil (`/perfil/actualizar`)
-   **Acceso:** Requiere autenticación.
-   **Descripción:** Endpoint que procesa los datos del formulario de edición. Si el usuario cambia su correo, su sesión se invalida por seguridad y debe volver a iniciar sesión.

---

### 6. Cierre de Sesión (`/logout`)
-   **Acceso:** Requiere autenticación.
-   **Descripción:** Invalida la sesión del usuario actual y lo redirige a la página de login. Es manejado automáticamente por Spring Security.

---

## 🛠️ Construido con

-   [Spring Boot](https://spring.io/projects/spring-boot)
-   [Spring Security](https://spring.io/projects/spring-security)
-   [Thymeleaf](https://www.thymeleaf.org/)
-   [Apache Maven](https://maven.apache.org/)
-   [MySQL](https://www.mysql.com/)
