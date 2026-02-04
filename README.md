# Inventory Config Service

Microservicio en Kotlin + Spring Boot que administra configuraciones internas de productos en inventario.  
Incluye seguridad con AWS Cognito (OAuth2 Resource Server) y auditoría de cambios en base de datos.

---

## Cómo ejecutar el servicio

# Clonar el repositorio
git clone https://github.com/<usuario>/examen_003_ae_apellido_nombre.git
cd examen_003_ae_apellido_nombre

# Configurar las variables de entorno necesarias (ver sección siguiente)

# Ejecutar el servicio
./gradlew bootRun

# El servicio quedará disponible en http://localhost:8080

---

##  Configuración de variables de entorno

# En application.yml o como variables de entorno del sistema:

spring:
datasource:
url: ${DB_URL:jdbc:postgresql://localhost:5432/inventorydb}
username: ${DB_USERNAME:postgres}
password: ${DB_PASSWORD:postgres}
jpa:
hibernate:
ddl-auto: update
show-sql: true

security:
oauth2:
resourceserver:
jwt:
issuer-uri: ${COGNITO_ISSUER_URI}

# Variables requeridas:
# DB_URL → URL de la base de datos PostgreSQL
# DB_USERNAME → usuario de la base
# DB_PASSWORD → contraseña de la base
# COGNITO_ISSUER_URI → issuer-uri del User Pool de Cognito
#   Ejemplo: https://cognito-idp.us-east-1.amazonaws.com/us-east-1_AbCdEfGhI
# COGNITO_CLIENT_ID → client id del App Client (si aplica)

---

## Cómo probar los endpoints?

# 1. Endpoint público (sin token)
curl -X GET http://localhost:8080/public/health

# Respuesta esperada:
# {
#   "status": "OK",
#   "timestamp": 1700000000000
# }

# 2. Endpoints autenticados (requieren JWT válido)
curl -X GET http://localhost:8080/api/rules \
-H "Authorization: Bearer <token>"

curl -X GET http://localhost:8080/api/rules/{id} \
-H "Authorization: Bearer <token>"

# 3. Endpoints solo administrador (requieren rol ADMIN en el token)
curl -X POST http://localhost:8080/api/rules \
-H "Authorization: Bearer <admin-token>" \
-H "Content-Type: application/json" \
-d '{
"name": "Rule A",
"description": "Test rule",
"isActive": true
}'

curl -X PUT http://localhost:8080/api/rules/{id} \
-H "Authorization: Bearer <admin-token>" \
-H "Content-Type: application/json" \
-d '{
"name": "Rule Updated",
"description": "Updated description",
"isActive": false
}'

curl -X PATCH http://localhost:8080/api/rules/{id}/toggle \
-H "Authorization: Bearer <admin-token>"


## Claims utilizados

# updatedBy → claim "sub" del JWT (identificador único del usuario en Cognito)
# rol ADMIN → claim "cognito:groups" (el grupo ADMIN debe estar asignado al usuario en Cognito)

### Ejemplo de payload JWT:
#### {
####   "sub": "12345678-abcd-efgh-ijkl-987654321",
####   "email": "usuario@example.com",
####   "cognito:groups": ["ADMIN"]
#### }
