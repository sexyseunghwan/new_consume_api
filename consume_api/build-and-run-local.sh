#!/usr/bin/env bash
# 파일명: build-and-run-local.sh
# 설명: Gradle 빌드 후 Spring Boot 애플리케이션을 local 프로파일로 실행

# 🛠️ 에러 발생 시 즉시 종료
set -e

# 📂 경로 설정
projectDir="$(pwd)"
jarRelativePath="build/libs"
jarNamePattern="comsume_api-0.0.1-SNAPSHOT.jar"

# 🎨 색상 코드
GREEN='\033[0;32m'
BLUE='\033[0;34m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 🔧 1. 기존 프로세스 종료 (선택사항)
echo -e "${YELLOW}🔍 Checking for existing Spring Boot processes...${NC}"
existingPid=$(lsof -ti:8080 2>/dev/null || true)
if [ -n "$existingPid" ]; then
    echo -e "${YELLOW}⚠️  Port 8080 is in use by PID: $existingPid${NC}"
    read -p "Do you want to kill this process? (y/n): " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        kill -9 $existingPid
        echo -e "${GREEN}✅ Process killed successfully.${NC}"
        sleep 2
    else
        echo -e "${RED}❌ Cannot start application. Port 8080 is in use.${NC}"
        exit 1
    fi
fi

# 🔧 2. Gradle Clean & Build 수행
echo -e "${BLUE}🔧 Cleaning and building with Gradle...${NC}"
./gradlew clean build --quiet

# 🔍 3. JAR 파일 경로 확인
echo -e "${BLUE}🔍 Searching for JAR file...${NC}"
jarFile=$(find "$projectDir/$jarRelativePath" -maxdepth 1 -type f -name "$jarNamePattern" ! -name "*plain*" | head -n 1)

if [ -z "$jarFile" ]; then
    echo -e "${RED}❌ JAR file not found. ($jarRelativePath/$jarNamePattern)${NC}"
    exit 1
fi

echo -e "${GREEN}✅ JAR file found: $(basename "$jarFile")${NC}"

# 🚀 4. JAR 실행
echo -e "${GREEN}🚀 Starting Spring Boot application in 'local' profile...${NC}"
echo -e "${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
exec java -jar "$jarFile" --spring.profiles.active=local
