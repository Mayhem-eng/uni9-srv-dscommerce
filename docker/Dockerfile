# Estágio de Compilação
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Define variáveis para o Maven não travar em downloads
ENV MAVEN_OPTS="-Dhttp.keepAlive=false -Dmaven.wagon.http.pool=false -Dmaven.wagon.http.retryHandler.count=3"

WORKDIR /app

# Copia apenas o pom primeiro
COPY pom.xml .

# Tenta baixar as dependências básicas (se falhar aqui, saberemos que é rede)
RUN mvn dependency:resolve -B

# Copia o código e gera o jar
COPY src ./src
RUN mvn clean package -DskipTests -B

# Estágio de Execução
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/dscommerce.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]