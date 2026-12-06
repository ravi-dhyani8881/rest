# FROM openjdk:11-jre-slim
FROM eclipse-temurin:17-jdk
Expose 8081
# ADD target/febeSchema-0.0.1-SNAPSHOT.jar febeSchema-0.0.1-SNAPSHOT.jar

# ADD /home/runner/work/graphql/graphql/febeSchema/target/febeSchema-0.0.1-SNAPSHOT.jar febeSchema-0.0.1-SNAPSHOT.jar

ADD target/febeSchema-0.0.1-SNAPSHOT.jar febeSchema-0.0.1-SNAPSHOT.jar

# ADD /home/runner/.m2/repository/com/spring/graph/febeSchema/0.0.1-SNAPSHOT/febeSchema-0.0.1-SNAPSHOT.jar febeSchema-0.0.1-SNAPSHOT.jar
# /home/runner/.m2/repository/com/spring/graph/Prototype/0.0.1-SNAPSHOT/Prototype-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "febeSchema-0.0.1-SNAPSHOT.jar"]
