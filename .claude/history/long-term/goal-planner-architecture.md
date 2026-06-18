# goal-planner 아키텍처 장기 기억

최초 기록: 2026-06-18

---

## 프로젝트 목적

단순 목표 기록이 아닌, 사용자가 목표 달성 과정에서 현재 단계를 파악하고
중간 목표(Milestone)와 기록(ProgressRecord)을 통해 성장 과정을 관리하는 앱.

---

## 기술 스택

| 영역 | 기술 |
|------|------|
| Language | Java 17 |
| Framework | Spring Boot 4.0.6 |
| Build | Gradle (Groovy DSL) |
| ORM | Spring Data JPA |
| DB (개발) | H2 인메모리 |
| DB (운영) | MySQL |
| 뷰 | Thymeleaf + Bootstrap |
| 인증 | Spring Security |
| 유틸 | Lombok |

---

## 도메인 모델

```
User (1) ──── (N) Goal (1) ──── (N) Milestone
                        └──── (N) ProgressRecord
```

### Goal
- `progress`: 0~100 달성률
- `status`: GoalStatus enum (NOT_STARTED / IN_PROGRESS / COMPLETED / PAUSED)
- `startDate`, `targetDate`: 기간 관리

### Milestone
- `sequence`: 목표 내 순서 정렬 기준
- `completed`, `completedAt`: 완료 여부 및 시점

### ProgressRecord
- `progress`: 기록 시점의 달성률 스냅샷
- `recordDate`: 기록 날짜

---

## 패키지 구조 설계 결정

### 결정: 도메인별 분리 + 레이어별 하위 패키지
```
domain/
└── {도메인}/
    ├── entity/
    ├── repository/
    ├── service/
    ├── controller/
    ├── dto/
    └── enums/
```

### 이유
- 협업 시 도메인별로 파일이 분리되어 git 충돌 최소화
- 새 도메인 추가 시 기존 코드 영향 없이 확장 가능
- 레이어별 책임이 명확해 유지보수 용이

### 엔티티 공통 규칙
- `BaseEntity` 상속 필수 (createdAt, updatedAt JPA Auditing)
- `@NoArgsConstructor(access = PROTECTED)` + `@Builder`
- setter 없음, 상태 변경은 별도 메서드

---

## 테스트 전략

- `@SpringBootTest` + `@Transactional` 통합 테스트
- H2 실사용 (mock DB 사용하지 않음)
- 각 테스트 후 자동 롤백으로 데이터 격리

---

## Claude 설정 파일 구조

```
.claude/
├── CLAUDE.md          ← 프로젝트 가이드
├── settings.json      ← ./gradlew * 자동 허용
└── history/
    ├── index.md       ← 항상 읽는 기억 목차
    ├── short-term/    ← 일별, 간단 요약
    ├── mid-term/      ← 월별, 중간 상세
    └── long-term/     ← 주제별, 상세 기록
```
