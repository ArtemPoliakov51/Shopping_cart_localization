FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/shopping-cart-localization-1.0.0.jar app.jar

CMD ["java", "-jar", "app.jar"]