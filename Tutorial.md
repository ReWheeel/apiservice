```sh
# Limpiar la base de datos
mvn flyway:clean

# Ejecutar migraciones
mvn flyway:migrate

# Reparar migraciones en caso de error
mvn flyway:repair 

# Verificar el estado de las migraciones
mvn flyway:info

# Limpiar el proyecto después de realizar cambios
mvn clean install

# Ejecutar el proyecto Spring Boot
mvn spring-boot:run
```
