FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY com ./com
COPY src/main/resources ./src/main/resources
RUN javac --release 17 --add-modules jdk.httpserver -d out com/recursiva/LaboratorioRecursivo.java \
    && cp -R src/main/resources/. out/

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/out ./out
ENV PORT=10000
EXPOSE 10000
ENTRYPOINT ["java", "--add-modules", "jdk.httpserver", "-cp", "out", "com.recursiva.LaboratorioRecursivo"]
