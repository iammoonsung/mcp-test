### 개발 환경 실행 방법

1. 프로젝트 루트 디렉토리에서 다음 명령어를 실행합니다:

```bash
docker-compose up
```

2. 애플리케이션은 다음 주소에서 실행됩니다:
   - Spring Boot: http://localhost:8080
   - MySQL: localhost:3306
   - Redis: localhost:6379

### 테스트 환경 실행 방법

1. 프로젝트 루트 디렉토리에서 다음 명령어를 실행합니다:

```bash
docker-compose -f docker-compose-test.yml up
```

이 환경에서는 MySQL과 Redis를 사용하지 않고, H2 인메모리 데이터베이스를 사용합니다.
H2 Console은 http://localhost:8080/h2-console 에서 접근할 수 있습니다:
- JDBC URL: jdbc:h2:mem:testdb
- 사용자명: sa
- 비밀번호: (비어있음)

### 개발 환경 정지 방법 