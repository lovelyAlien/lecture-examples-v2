# 어떤 서비스든 이 파일 하나로 굽는다. 서비스 이름은 --build-arg 로 주입.
FROM eclipse-temurin:21-jre

ARG SERVICE
COPY ${SERVICE}/build/libs/app.jar /app.jar

# 컨테이너 메모리 제한(limits)의 75%까지만 힙으로 쓰도록 — k8s 리소스 제한과 협업
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "/app.jar"]
