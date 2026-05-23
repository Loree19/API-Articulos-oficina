# Proyecto API Artículos de Oficina

## Descripción
Proyecto realizado con Spring Boot y MySQL para gestionar artículos de oficina.

## Funciones
- Crear artículos
- Listar artículos
- Eliminar artículos
- Validar creación y eliminación

## Base de datos
MySQL

## Herramienta de versionamiento
Git

## Comandos Git
```bash
git init
git add .
git commit -m "Primer commit proyecto API"
```

## Ejecución
1. Crear la base de datos en MySQL:
```sql
CREATE DATABASE articulos_oficina;
```

2. Ejecutar el script `datos.sql`

3. Abrir el proyecto en IntelliJ o VS Code

4. Ejecutar:
```bash
mvn spring-boot:run
```

## Endpoints
GET:
http://localhost:8080/articulos

POST:
http://localhost:8080/articulos

DELETE:
http://localhost:8080/articulos/1