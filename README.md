# Condapp (Spring Boot + Docker + Testcontainers)

## Run (Docker)
```powershell
docker build -t condapp:latest .
docker compose up -d
curl.exe http://localhost:8082/profile   # Current profile is dev
curl.exe http://localhost:8083/profile   # Current profile is production

Stop:
docker compose down --remove-orphans

Tests:
.\mvnw.cmd -q test