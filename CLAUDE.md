# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository Overview

This is a polyglot monorepo containing multiple independent projects across different technology stacks:

- **fastmcp/**: Python FastMCP (Model Context Protocol) server
- **teamBuildUp/**: Team project with Spring Boot backend and React frontend
- **study/**: JPA and Spring Boot learning projects
- **gimbal/**: iOS gimbal control applications
- **codingtest/**: Java coding practice files
- **cvs/**: Additional projects
- **java/**: Java projects

## Project-Specific Commands

### FastMCP Server (fastmcp/)

**Technology**: Python 3.12+, FastMCP, Uvicorn

**Development**:
```bash
cd fastmcp
pip install -r requirements.txt
python server.py
```

**Docker**:
```bash
cd fastmcp
docker build -t fastmcp .
docker run -p 8000:8000 -e FASTMCP_AUTH_TOKEN=your-secret-token fastmcp
```

**Deployment**: Uses `uvicorn server:app --host 0.0.0.0 --port 8000`

**Architecture**:
- MCP server with Bearer token authentication middleware
- Tools: create_task, complete_task, list_tasks, health_check
- Resources: tasks://all, tasks://pending, tasks://completed, tasks://{task_id}
- Prompts: task_planning
- In-memory task database (Dict-based)

### VietMed Backend (teamBuildUp/vietmed-back/)

**Technology**: Spring Boot 3.3.3, Java 21, JPA, H2 Database, Lombok

**Build & Run**:
```bash
cd teamBuildUp/vietmed-back
./gradlew build
./gradlew bootRun
```

**Testing**:
```bash
./gradlew test
# Run single test class
./gradlew test --tests TagServiceTest
```

**Architecture**:
- Standard Spring Boot layered architecture: Controller → Service → Repository → Domain
- Domain entities: Member, Product, Tag, ProductTag (junction table)
- REST API controllers: ProductController, TagController
- JPA repositories with Spring Data JPA
- Request/Response DTOs in separate packages

### VietMed Frontend (teamBuildUp/vietmed-front-vite/)

**Technology**: React 18, Vite 5, ESLint

**Development**:
```bash
cd teamBuildUp/vietmed-front-vite
npm install
npm run dev
```

**Build**:
```bash
npm run build
npm run preview  # Preview production build
```

**Linting**:
```bash
npm run lint
```

### Spring Boot JPA Study Projects

Located in `study/` directory with multiple JPA learning projects:

**spring-boot-jpa-2/jpashop2-api-v20210805/**:
- Spring Boot 2.4.1, Java 11
- H2 database, Thymeleaf, Jackson Hibernate5 support
- Build: `cd study/spring-boot-jpa-2/jpashop2-api-v20210805 && ./gradlew build`
- Run: `./gradlew bootRun`
- Test: `./gradlew test`

**Other study projects** follow similar Gradle-based patterns

### iOS Gimbal Projects (gimbal/)

**Technology**: Swift, CocoaPods, WebRTC

**Setup**:
```bash
cd gimbal/BuildUpGimbal
pod install
# Open BuildUpGimbal.xcworkspace (not .xcodeproj) in Xcode
```

## Repository Architecture Patterns

### Spring Boot Projects Pattern
All Spring Boot projects in this repo follow a consistent structure:
- **Domain layer**: JPA entities with bidirectional relationships
- **Repository layer**: Spring Data JPA interfaces extending JpaRepository
- **Service layer**: Business logic with @Service annotation
- **Controller layer**: REST endpoints with @RestController
- **DTOs**: Separate Request/Response objects to decouple API from domain

### Testing Conventions
- JUnit 5 (Jupiter) is primary testing framework
- JUnit 4 Vintage Engine included for legacy test support
- Test files follow `*Test.java` naming convention
- Integration tests use Spring Boot Test annotations

### Build Tool Patterns
- **Gradle**: Spring Boot projects use Gradle with wrapper scripts (gradlew)
- **Maven**: Basic JPA projects use Maven (pom.xml)
- **npm**: React/Vite projects use npm
- **pip**: Python projects use requirements.txt
- **CocoaPods**: iOS projects use Podfile

## Important Notes

### Git Workflow
- Current branch: `test`
- Main branch not set (use appropriate branch name when creating PRs)
- Several compiled class files are tracked in git (*.class files in bin/main/)

### Database Configuration
- Most Spring Boot projects use H2 in-memory database
- Connection details typically in application.properties or application.yml

### Technology Version Alignment
When working across projects:
- teamBuildUp/vietmed-back: Java 21, Spring Boot 3.3.3
- study projects: Java 11, Spring Boot 2.4.1
- Ensure correct Java version when switching between projects
