FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY *.java .
RUN javac Main.java Proceso.java
CMD ["java", "Main"]