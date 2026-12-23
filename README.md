# Java Core & Advanced Labs

Hands-on, unit-tested Java 21 modules covering missing Core Java and Advanced Java topics with both **Maven** (`pom.xml`) and **Gradle** (`build.gradle`) build support.

## Topics Covered
- **Core Java:** Strings, custom exception hierarchy, generics (bounded type parameters), Collections (`TreeMap`, `TreeSet`, `List`), Stream API (`groupingBy`, `averagingDouble`), lambdas.
- **Advanced Java:** Multithreading & concurrency (`ExecutorService`, `Future`, `AtomicInteger`, `CountDownLatch`), JDBC with PreparedStatements (H2 MySQL-compatibility mode + `sql/schema_mysql.sql`), TCP loopback socket networking, SLF4J logging.
- **Build Tools:** Both `pom.xml` (Maven) and `build.gradle` (Gradle 8.8).

## Run Tests
```bash
mvn -B test
```
