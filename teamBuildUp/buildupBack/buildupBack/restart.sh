docker exec buildupback-app sh -c "pkill java || true"
docker exec -d buildupback-app sh -c "cd /app && ./gradlew bootRun"
