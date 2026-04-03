FROM openjdk:17
COPY target/wallet.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]