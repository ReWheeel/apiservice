FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY .mvn .mvn
COPY mvnw pom.xml ./
COPY src ./src
# The cache mount keeps the Maven repository between builds
RUN --mount=type=cache,target=/root/.m2 sh ./mvnw -B -q package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S rewheel && adduser -S rewheel -G rewheel
COPY --from=build /app/target/apiservice-*.jar app.jar
USER rewheel
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
