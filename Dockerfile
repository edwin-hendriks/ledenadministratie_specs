FROM bellsoft/liberica-runtime-container:jdk-all-23-musl

RUN addgroup -S -g 1000 xlrit && adduser -S -u 1111 app -G xlrit
USER app:xlrit
WORKDIR /home/app

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar app.jar"]
