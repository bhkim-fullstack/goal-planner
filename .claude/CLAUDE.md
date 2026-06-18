# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 규칙 1 — 기억 시스템

### 세션 시작 시 (필수)
1. `.claude/history/index.md` 읽기
2. `short-term/` 에서 날짜 기준 최신 파일 1개 읽기
3. mid-term · long-term은 현재 작업과 관련된 파일만 골라서 읽기

### 작업 중 (중요한 변경 완료 시마다)
- `short-term/YYYY-MM-DD.md` 에 해당 날짜 섹션 추가 또는 업데이트 (시간, 제목, 한 줄 요약)
- 설계 결정 · 아키텍처 변경이 있으면 `long-term/` 해당 파일도 업데이트
- `index.md` 목차가 실제 파일과 다르면 동기화

### 주기적 정리 기준
- short-term 파일이 7일치 이상 쌓이면 → `mid-term/YYYY-MM.md`로 병합 후 오래된 short-term 삭제
- mid-term에 같은 주제가 반복되면 → `long-term/` 해당 파일로 통합

---

## 규칙 2 — 패키지별 CLAUDE.md 동기화

이 프로젝트의 각 패키지에는 고유한 CLAUDE.md가 있다.
해당 패키지의 코드를 변경할 때 아래 규칙을 따른다.

| 패키지 | CLAUDE.md 위치 |
|--------|---------------|
| config | `src/main/java/.../config/CLAUDE.md` |
| domain | `src/main/java/.../domain/CLAUDE.md` |

**변경 감지 기준:**
- 새 파일(클래스·인터페이스·enum) 추가 → 해당 CLAUDE.md의 목록 또는 구조 섹션 업데이트
- 패키지 구조 변경 → 관련 CLAUDE.md의 구조 설명 수정
- 규칙이 바뀌는 결정(네이밍, 의존 방향 등) → 해당 CLAUDE.md에 반영

**변경하지 않아도 되는 경우:**
- 기존 클래스 내부 로직만 수정할 때
- CLAUDE.md에 이미 올바르게 기술된 규칙 범위 안의 작업일 때

## 프로젝트 개요

목표 관리 애플리케이션. 단순 목표 기록이 아닌, 사용자가 목표 달성 과정에서 현재 단계를 파악하고 중간 목표(Milestone)와 기록(ProgressRecord)을 통해 성장 과정을 관리하는 것이 핵심.

## 명령어

```bash
# 빌드
./gradlew build

# 테스트 전체 실행
./gradlew test

# 단일 테스트 클래스 실행
./gradlew test --tests "com.toy_project.goal_planner.goal.GoalRepositoryTest"

# 단일 테스트 메서드 실행
./gradlew test --tests "com.toy_project.goal_planner.goal.GoalRepositoryTest.saveGoal"

# 앱 실행
./gradlew bootRun
```

## 아키텍처

### 패키지 구조

도메인별로 디렉토리를 분리해 협업 시 git 충돌을 최소화하고 확장성을 확보.  
각 도메인은 `entity / repository / service / controller / dto / enums` 하위 패키지로 구성.  
Service / Controller 레이어는 아직 미구현 상태.

### 도메인 연관관계

- `User` 1 → N `Goal`
- `Goal` 1 → N `Milestone` (sequence 필드로 정렬)
- `Goal` 1 → N `ProgressRecord`

모든 엔티티는 `BaseEntity`를 상속해 `createdAt`, `updatedAt`을 자동 관리.

### 엔티티 규칙

- 생성자: `@NoArgsConstructor(access = AccessLevel.PROTECTED)` + `@Builder` 패턴 사용
- setter 없음 — 상태 변경은 별도 메서드로 추가할 것
- `Goal.progress`는 0~100 정수값, `GoalStatus` enum으로 상태 구분

### DB 설정

- 개발: H2 인메모리 (H2 Console 활성화됨)
- 운영: MySQL (`mysql-connector-j` 의존성 포함, application.yaml에서 별도 설정 필요)
- Spring Security 기본 인증: `root` / `1234` (application.yaml)

### 테스트 전략

테스트는 `@SpringBootTest` + `@Transactional` 조합의 통합 테스트로 작성. H2를 실제 DB로 사용하며 mock 없이 진행. 각 테스트 종료 후 `@Transactional`로 롤백해 데이터 격리.
