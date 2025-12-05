# Dockerfile - Spring Boot 专用
FROM maven:3.8-eclipse-temurin-17 AS build
WORKDIR /workspace/app

# 复制依赖文件
COPY pom.xml .
COPY src src

# 构建应用
RUN mvn clean package -DskipTests

# 运行阶段
FROM eclipse-temurin:17-jre-alpine
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring
WORKDIR /app

# 复制构建的jar文件
COPY --from=build /workspace/app/target/*.jar app.jar

# 暴露端口
EXPOSE 8080

# 启动命令
ENTRYPOINT ["java", "-Xmx128m", "-jar", "app.jar"]