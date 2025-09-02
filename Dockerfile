FROM eclipse-temurin:17
COPY target/secondapp.jar secondapp.jar
CMD [ "java","-jar","secondapp.jar" ]