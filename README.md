QUIZKO – Онлајн платформа за квизови

За мојот проект планирам да изработам веб апликација во Spring Boot наречена QUIZKO, 
во која администраторите можат да креираат и управуваат со квизови составени од повеќе 
прашања и понудени одговори, организирани по категорија и тежина, додека обичните корисници 
можат да прегледуваат и решаваат квизови, при што нивните резултати автоматски се пресметуваат 
и зачувуваат.
Апликацијата ќе вклучува целосна CRUD функционалност со пагинација и филтрирање 
(по наслов, категорија, тежина и автор), Spring Security со сопствен кориснички модел 
и улоги (администратор и обичен корисник), како и leaderboard кој ги рангира корисниците 
според нивните резултати.


```
model/                entities: Category, Quiz, Question, Answer, Attempt, User
model/enums/          Role (implements GrantedAuthority), Difficulty
model/exceptions/     RuntimeExceptions annotated with @ResponseStatus
repository/jpa/       JpaRepository interfaces + JpaSpecificationRepository + leaderboard projection
service/              service interfaces + FieldFilterSpecification
service/impl/         service implementations
config/               WebSecurityConfig + CustomUsernamePasswordAuthenticationProvider
bootstrap/            DataHolder (seeds admin/user, categories, quizzes, questions, answers)
web/controller/       controllers, each returning its page's own template name directly
resources/templates/  fragments/ (header, footer, paging) + one standalone page per view
```