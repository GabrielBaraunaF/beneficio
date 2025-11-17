FROM eclipse-temurin:17-jdk-alpine as ejb-builder

WORKDIR /ejb

RUN apk add --no-cache maven

COPY beneficio-ejb/pom.xml ./pom.xml
COPY beneficio-ejb/src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

RUN apk add --no-cache maven curl wget

RUN mkdir -p libs
COPY --from=ejb-builder /ejb/target/beneficio-ejb-0.0.1-SNAPSHOT.jar ./libs/beneficio-ejb.jar

COPY beneficio-backend/pom.xml .
COPY beneficio-backend/src ./src

RUN mvn clean package -DskipTests

EXPOSE 8090

ENV WILDFLY_HOST=localhost
ENV WILDFLY_PORT=8080

CMD ["java", "-jar", "target/beneficio-backend-0.0.1-SNAPSHOT.jar"]
