Sistema básico de autenticación y autorización

Proyecto: M6Ae4Abro
Stack: Java 17 · Spring Boot 3.5.7 · Spring Security · Spring Data JPA · Thymeleaf · MySQL

1) ¿De qué se trata?

Una app web sencilla y clara para mostrar cómo funciona el inicio de sesión (autenticación) y el control de accesos por rol (autorización).
La idea es tener una experiencia cercana: entrar con usuario/contraseña, ver un panel general y, si tienes rol ADMIN, acceder a una zona exclusiva.

2) Arquitectura general

- Vistas (Thymeleaf): las pantallas: login.html, panel.html, perfil.html, admin.html.
- Seguridad (Spring Security): decide quién eres (autenticación) y qué puedes ver (autorización).
- Lógica de usuarios: un servicio que busca en la BD al usuario que intenta entrar (UserDetailsService).
- Persistencia (JPA + MySQL): la base de datos con la tabla usuarios (username, password en BCrypt, y role).

3) ¿Cómo funciona el login y los permisos?

Autenticación (entrar):
- La persona va a /login y escribe su usuario y contraseña en texto (ej: admin / admin123).
- El sistema busca al usuario en la tabla usuarios.
- Compara la contraseña escrita con el hash BCrypt guardado en BD.
- Si coincide, entra y lo redirige a /panel.

Autorización (qué puede ver):
- Todo lo que empiece con /admin/** es solo para rol ADMIN.
- Rutas /perfil/** y /panel/**: para cualquier usuario autenticado.
- Archivos estáticos y /login son públicos.

4) Retos y soluciones

Reto 1 — “No encuentro el PasswordEncoder”
- Qué pasó: Spring no arrancaba por falta de un bean PasswordEncoder.
- Solución: agregar un @Bean de BCryptPasswordEncoder en la configuración de seguridad.

Reto 2 — “Encoded password does not look like BCrypt”
- Qué pasó: el campo password en BD no tenía un hash válido (al copiar, a veces pegamos también “admin123 = ...”).
- Solución: guardar solo el hash que empieza con $2a$... y tiene 60 caracteres. En el login se escribe la contraseña normal, no el hash.

Reto 3 — Error en Thymeleaf con #request.isUserInRole
- Qué pasó: en Thymeleaf 3.1 + Spring 6 ya no viene #request por defecto.
- Solución: usar el dialecto thymeleaf-extras-springsecurity6 y reemplazar por sec:authorize y sec:authentication.

Reto 4 — 404 inicial (Whitelabel)
- Qué pasó: no había rutas mapeadas a las vistas.
- Solución: registrar view controllers simples para /login, /panel, /perfil, /admin, y redirigir / → /login.

Reto 5 — Tabla sin datos
- Qué pasó: sin usuarios en BD no hay con qué iniciar sesión.
- Solución: insertar usuarios con passwords en BCrypt (o sembrarlos automáticamente en desarrollo).