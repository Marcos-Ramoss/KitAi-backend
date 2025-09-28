@echo off
echo ====================================
echo    🎙️ INICIANDO SPEAKER
echo ====================================

echo.
echo ⏳ Subindo infraestrutura (MySQL + Redis)...
docker-compose up mysql redis -d

if %errorlevel% neq 0 (
    echo ❌ Erro ao subir containers Docker
    pause
    exit /b 1
)

echo ✅ Containers iniciados com sucesso!
echo.
echo ⏳ Aguardando MySQL inicializar (30 segundos)...
timeout /t 30 /nobreak > nul

echo.
echo ⏳ Verificando status dos containers...
docker-compose ps

echo.
echo ⏳ Iniciando backend Spring Boot...
echo 📍 URL da aplicação: http://localhost:8080
echo 📍 Swagger UI: http://localhost:8080/swagger-ui.html
echo 📍 Health Check: http://localhost:8080/actuator/health
echo.

cd backend
mvn spring-boot:run

echo.
echo 🎉 Speaker executado com sucesso!
pause
