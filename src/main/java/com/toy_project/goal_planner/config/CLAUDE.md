# config 패키지

Spring의 의존성 설정 클래스들을 관리하는 패키지. `@Configuration` 빈을 통해 Security, JPA, CORS 등 인프라 수준의 설정을 한 곳에서 관리한다.

## 파일 구성 규칙

- 파일명: 설정 대상 + `Config` (예: `SecurityConfig`, `JpaConfig`, `CorsConfig`)
- 클래스당 하나의 관심사만 담는다. Security 설정과 CORS 설정을 같은 파일에 섞지 않는다.

## 코드 작성 방식

```java
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // ...
        return http.build();
    }
}
```

- `@Configuration` + `@Bean` 메서드 방식으로 빈을 등록한다.
- 의존성은 필드 주입(`@Autowired`) 대신 생성자 주입(`@RequiredArgsConstructor`)을 사용한다.
- `@EnableXxx` 어노테이션이 필요한 경우 해당 Config 클래스에 함께 선언한다 (예: `@EnableJpaAuditing` → `JpaConfig`).

## 현재 설정 목록

| 파일 | 역할 |
|------|------|
| (미구현) `SecurityConfig` | Spring Security 인증/인가 설정 |
| (미구현) `JpaConfig` | JPA Auditing 활성화 (`@EnableJpaAuditing`) |
