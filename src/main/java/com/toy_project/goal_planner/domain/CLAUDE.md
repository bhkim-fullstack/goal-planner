# domain 패키지

기능 단위로 도메인을 분리해 관리하는 패키지. 도메인별로 디렉토리를 나눔으로써 협업 시 git 충돌을 최소화하고, 새로운 도메인 추가 시 기존 코드에 영향 없이 확장할 수 있다.

## 도메인 내부 구조

각 도메인은 아래 하위 패키지로 구성한다.

```
domain/
└── {도메인명}/
    ├── controller/   # HTTP 요청 처리, 응답 반환
    ├── service/      # 비즈니스 로직
    ├── repository/   # DB 접근 (JPA Repository)
    ├── entity/       # JPA 엔티티
    ├── dto/          # 요청/응답 DTO
    └── enums/        # 해당 도메인 전용 enum
```

### 현재 도메인 목록

| 도메인 | 설명 |
|--------|------|
| `goal` | 목표 (진행도, 상태, 기간 관리) |
| `milestone` | 단계별 중간 목표 |
| `record` | 목표 진행 기록 |
| `user` | 사용자 |

## 새 도메인 추가 시 세팅 순서

1. `domain/{도메인명}/` 디렉토리 생성
2. 하위 패키지 `entity`, `repository`, `service`, `controller`, `dto` 생성
3. 각 패키지에 아래 기준으로 클래스 배치

### 패키지별 클래스 배치 기준

**entity/**
- JPA 엔티티 클래스 (`@Entity`)
- `BaseEntity` 상속 필수
- `@NoArgsConstructor(access = AccessLevel.PROTECTED)` + `@Builder` 패턴 사용

**repository/**
- `JpaRepository<Entity, Id>`를 상속하는 인터페이스
- 커스텀 쿼리가 필요한 경우 이 인터페이스에 메서드 추가

**service/**
- 비즈니스 로직 클래스 (`@Service`)
- `@RequiredArgsConstructor`로 Repository 주입
- 트랜잭션 단위로 메서드 구성 (`@Transactional`)

**controller/**
- HTTP 엔드포인트 클래스 (`@RestController` 또는 `@Controller`)
- URL 매핑은 `/api/{도메인명}` 형태를 기본으로 사용
- Service만 의존하며, Repository를 직접 호출하지 않는다

**dto/**
- 요청 DTO: `{도메인}CreateRequestDTO`, `{도메인}UpdateRequestDTO`
- 응답 DTO: `{도메인}ResponseDTO`
- 엔티티를 Controller/Service 밖으로 직접 노출하지 않는다
