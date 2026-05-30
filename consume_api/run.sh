#!/usr/bin/env bash
# 파일명: run.sh
# 설명: Gradle 빌드 후 Spring Boot 애플리케이션을 기본 프로파일로 실행 (간단 버전)

# 🛠️ 에러 발생 시 즉시 종료
set -e

# 📂 경로 설정
projectDir="$(pwd)"
jarRelativePath="build/libs"
jarNamePattern="comsume_api-0.0.1-SNAPSHOT.jar"

# 🔧 1. Gradle 빌드 수행
echo "🔧 Building Gradle..."
./gradlew build --quiet

# 🔍 2. JAR 파일 경로 확인
jarFile=$(find "$projectDir/$jarRelativePath" -maxdepth 1 -type f -name "$jarNamePattern" ! -name "*plain*" | head -n 1)

if [ -z "$jarFile" ]; then
    echo "❌ JAR file not found. ($jarRelativePath/$jarNamePattern)"
    exit 1
fi

# 🚀 3. JAR 실행
echo "🚀 Running JAR: $(basename "$jarFile")"
exec java -jar "$jarFile"
