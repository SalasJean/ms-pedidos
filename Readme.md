# ms-pedidos

## 1. Nombre del microservicio

**ms-pedidos**

---

## 2. Descripción

Microservicio encargado de la gestión de pedidos dentro de una arquitectura basada en Spring Boot.

Operaciones disponibles:

- Crear pedidos
- Listar pedidos
- Buscar pedidos por ID
- Actualizar el estado de un pedido
- Eliminar pedidos

---

## 3. Tecnologías utilizadas

| Tecnología   | Descripción                        |
| ------------ | ---------------------------------- |
| Java 17      | Lenguaje principal del proyecto    |
| Spring Boot  | Framework para desarrollo backend  |
| PostgreSQL   | Base de datos relacional           |
| Neon         | Servicio cloud de PostgreSQL       |
| Docker       | Contenerización del microservicio  |
| Render       | Plataforma de despliegue cloud     |

---

## 4. Endpoints disponibles

| Método | Endpoint                      | Descripción                      |
| ------ | ----------------------------- | -------------------------------- |
| POST   | `/api/pedidos`                | Crear un nuevo pedido            |
| GET    | `/api/pedidos`                | Listar todos los pedidos         |
| GET    | `/api/pedidos/{id}`           | Obtener un pedido por ID         |
| PATCH  | `/api/pedidos/{id}/estado`    | Actualizar estado de un pedido   |
| DELETE | `/api/pedidos/{id}`           | Eliminar un pedido               |

---

## 5. Variables de entorno

| Variable     | Descripción                        |
| ------------ | ---------------------------------- |
| `DB_URL`     | URL de conexión a PostgreSQL       |
| `DB_USERNAME`| Usuario de la base de datos        |
| `DB_PASSWORD`| Contraseña de la base de datos     |
| `PORT`       | Puerto donde se ejecutará el servicio |

---

## 6. Ejecución en local

### Requisitos previos

- Java 17 instalado
- Maven instalado
- PostgreSQL disponible
- Git instalado

### Pasos

1. Clonar el repositorio

   ```bash
   git clone https://github.com/usuario/ms-pedidos.git
   ```

2. Acceder al directorio del proyecto

   ```bash
   cd ms-pedidos
   ```

3. Construir el proyecto con Maven

   ```bash
   mvn clean package
   ```

4. Ejecutar la aplicación

   ```bash
   mvn spring-boot:run
   ```

---

## 7. Despliegue en Render

1. Subir el proyecto a GitHub.
2. Ingresar a [Render](https://render.com).
3. Crear un nuevo servicio de tipo **Web Service**.
4. Conectar el repositorio de GitHub.
5. Configurar las variables de entorno:

   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`
   - `PORT`

---

## 8. URL del servicio desplegado

```
https://ms-pedidos-vgle.onrender.com
```

---

## 9. Evidencias

### Crear pedido

![Crear pedido](./evidencias/crear-pedido.png)

### Listar pedidos

![Listar pedidos](./evidencias/listar-pedidos.png)

### Buscar por ID

![Buscar por ID](./evidencias/buscar-por-id.png)

### Actualizar estado

![Actualizar estado](./evidencias/actualizar-estado.png)

### Eliminar pedido

![Eliminar pedido](./evidencias/eliminar-pedido.png)

### Petición errónea

![Petición errónea](./evidencias/error-peticion.png)

### Base de datos en Neon

![Base de datos en Neon](./evidencias/tabla-neon.png)

## 10. Evidencias ya desplegada
### Listar pedidos
![img.png](evidencias/listar.png)
### Buscar por ID
![img.png](evidencias/find.png)
### Actualizar estado
![img.png](evidencias/update.png)
### Eliminar pedido
![img.png](evidencias/delete.png)
### Servicio desplegado en Render
![img.png](evidencias/deploy.png)