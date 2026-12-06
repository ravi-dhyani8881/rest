# FROM openjdk:11-jre-slim
FROM eclipse-temurin:17-jdk
Expose 8081
# ADD target/sail-0.0.1-SNAPSHOT.jar sail-0.0.1-SNAPSHOT.jar

# ADD /home/runner/work/graphql/graphql/sail/target/sail-0.0.1-SNAPSHOT.jar sail-0.0.1-SNAPSHOT.jar

ADD target/sail-0.0.1-SNAPSHOT.jar sail-0.0.1-SNAPSHOT.jar

# ADD /home/runner/.m2/repository/com/spring/graph/sail/0.0.1-SNAPSHOT/sail-0.0.1-SNAPSHOT.jar sail-0.0.1-SNAPSHOT.jar
# /home/runner/.m2/repository/com/spring/graph/Prototype/0.0.1-SNAPSHOT/Prototype-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "sail-0.0.1-SNAPSHOT.jar"]
