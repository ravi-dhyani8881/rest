# FROM openjdk:11-jre-slim
FROM eclipse-temurin:17-jdk
Expose 8081
# ADD target/rattingDemo-0.0.1-SNAPSHOT.jar rattingDemo-0.0.1-SNAPSHOT.jar

# ADD /home/runner/work/graphql/graphql/rattingDemo/target/rattingDemo-0.0.1-SNAPSHOT.jar rattingDemo-0.0.1-SNAPSHOT.jar

ADD target/rattingDemo-0.0.1-SNAPSHOT.jar rattingDemo-0.0.1-SNAPSHOT.jar

# ADD /home/runner/.m2/repository/com/spring/graph/rattingDemo/0.0.1-SNAPSHOT/rattingDemo-0.0.1-SNAPSHOT.jar rattingDemo-0.0.1-SNAPSHOT.jar
# /home/runner/.m2/repository/com/spring/graph/Prototype/0.0.1-SNAPSHOT/Prototype-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "rattingDemo-0.0.1-SNAPSHOT.jar"]
