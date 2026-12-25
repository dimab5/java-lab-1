FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
COPY src/ src/
RUN mvn --batch-mode --no-transfer-progress verify

FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app
COPY --from=build /build/target/calculator-*.jar calculator.jar
USER 10001:10001
ENTRYPOINT ["java", "-cp", "calculator.jar", "com.calculator.Main"]
