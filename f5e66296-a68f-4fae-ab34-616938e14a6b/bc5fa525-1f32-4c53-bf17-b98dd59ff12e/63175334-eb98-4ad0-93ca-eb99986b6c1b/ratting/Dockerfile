# FROM openjdk:11-jre-slim
FROM eclipse-temurin:17-jdk
Expose 8081
# ADD target/ratting-0.0.1-SNAPSHOT.jar ratting-0.0.1-SNAPSHOT.jar

# ADD /home/runner/work/graphql/graphql/ratting/target/ratting-0.0.1-SNAPSHOT.jar ratting-0.0.1-SNAPSHOT.jar

ADD target/ratting-0.0.1-SNAPSHOT.jar ratting-0.0.1-SNAPSHOT.jar

# ADD /home/runner/.m2/repository/com/spring/graph/ratting/0.0.1-SNAPSHOT/ratting-0.0.1-SNAPSHOT.jar ratting-0.0.1-SNAPSHOT.jar
# /home/runner/.m2/repository/com/spring/graph/Prototype/0.0.1-SNAPSHOT/Prototype-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "ratting-0.0.1-SNAPSHOT.jar"]
