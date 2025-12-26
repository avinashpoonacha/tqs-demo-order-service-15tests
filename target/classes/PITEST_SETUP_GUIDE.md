# PIT (Mutation Testing) Setup Guide

## Overview
PIT (Pitest) is a mutation testing framework that helps assess the quality of your test suite by introducing small code changes (mutations) and checking if your tests can detect them. This guide explains how to configure and run PIT tests for Java/Maven projects.

## What is Mutation Testing?

Mutation testing evaluates test effectiveness by:
1. Creating slight variations (mutations) in your source code
2. Running tests against the mutated code
3. Checking if tests fail (mutation killed) or pass (mutation survived)
4. Calculating a "test strength" percentage based on how many mutations were detected

### Key Metrics
- **Mutation Kill Rate**: Percentage of mutations detected by tests (e.g., 67% = 2 out of 3 mutations caught)
- **Line Coverage**: Code coverage for mutated classes
- **Test Strength**: Overall effectiveness of your test suite

---

## Prerequisites

- **Java**: JDK 8+ (this project uses Java 21)
- **Maven**: 3.6.0+ for Maven projects
- **JUnit 5**: For test framework (PIT supports JUnit 4 and 5)
- **Spring Boot** (optional): If using Spring-based projects

---

## Step-by-Step Setup

### 1. Add PIT Dependencies to `pom.xml`

#### PIT Maven Plugin (Required)
```xml
<plugin>
  <groupId>org.pitest</groupId>
  <artifactId>pitest-maven</artifactId>
  <version>1.15.8</version>
  <configuration>
    <!-- Configuration options here -->
  </configuration>
</plugin>
```

#### PIT JUnit 5 Plugin (For JUnit 5 projects)
```xml
<dependency>
  <groupId>org.pitest</groupId>
  <artifactId>pitest-junit5-plugin</artifactId>
  <version>1.2.1</version>
</dependency>
```

#### Full pom.xml Example
```xml
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  
  <groupId>com.example</groupId>
  <artifactId>my-service</artifactId>
  <version>1.0.0</version>

  <properties>
    <java.version>21</java.version>
    <maven.compiler.source>21</maven.compiler.source>
    <maven.compiler.target>21</maven.compiler.target>
  </properties>

  <dependencies>
    <!-- Your project dependencies -->
    <dependency>
      <groupId>org.pitest</groupId>
      <artifactId>pitest-junit5-plugin</artifactId>
      <version>1.2.1</version>
    </dependency>
  </dependencies>

  <build>
    <plugins>
      <plugin>
        <groupId>org.pitest</groupId>
        <artifactId>pitest-maven</artifactId>
        <version>1.15.8</version>
        <configuration>
          <targetClasses>
            <param>com.example.*</param>
          </targetClasses>
          <targetTests>
            <param>com.example.*Test</param>
          </targetTests>
          <outputFormats>
            <outputFormat>HTML</outputFormat>
            <outputFormat>XML</outputFormat>
          </outputFormats>
          <timestampedReports>false</timestampedReports>
        </configuration>
      </plugin>
    </plugins>
  </build>
</project>
```

---

## Configuration Options

### Essential Configuration Parameters

| Parameter | Description | Example |
|-----------|-------------|---------|
| `targetClasses` | Packages/classes to mutate | `com.example.*` |
| `targetTests` | Test classes to run | `com.example.*Test` |
| `outputFormats` | Report formats to generate | HTML, XML, CSV |
| `timestampedReports` | Add timestamps to report folders | true/false |
| `mutators` | Specific mutators to run | CONDITIONALS_BOUNDARY, NULL_RETURNS |
| `threads` | Number of parallel threads | 4 |
| `timeout` | Timeout per mutation test (ms) | 3000 |

### Example Advanced Configuration

```xml
<configuration>
  <targetClasses>
    <param>com.example.service.*</param>
    <param>com.example.repository.*</param>
  </targetClasses>
  
  <targetTests>
    <param>com.example.service.*Test</param>
    <param>com.example.repository.*Test</param>
  </targetTests>
  
  <outputFormats>
    <outputFormat>HTML</outputFormat>
    <outputFormat>XML</outputFormat>
    <outputFormat>CSV</outputFormat>
  </outputFormats>
  
  <mutators>
    <mutator>CONDITIONALS_BOUNDARY</mutator>
    <mutator>NULL_RETURNS</mutator>
    <mutator>NEGATE_CONDITIONALS</mutator>
  </mutators>
  
  <threads>8</threads>
  <timeout>5000</timeout>
  <timestampedReports>false</timestampedReports>
  <excludedMethods>
    <excludedMethod>toString</excludedMethod>
    <excludedMethod>hashCode</excludedMethod>
  </excludedMethods>
</configuration>
```

---

## Running PIT Tests

### Command Line Execution

#### Run Mutation Coverage (Full Analysis)
```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

#### Run with Specific Configuration
```bash
mvn org.pitest:pitest-maven:mutationCoverage -DoutputFormats=HTML,XML
```

#### Run with Custom Mutators
```bash
mvn org.pitest:pitest-maven:mutationCoverage -Dmutators=CONDITIONALS_BOUNDARY,NULL_RETURNS
```

### Maven Lifecycle Integration

To run PIT as part of the Maven build, add to the `<build>` section:

```xml
<plugin>
  <groupId>org.pitest</groupId>
  <artifactId>pitest-maven</artifactId>
  <version>1.15.8</version>
  <executions>
    <execution>
      <phase>verify</phase>
      <goals>
        <goal>mutationCoverage</goal>
      </goals>
    </execution>
  </executions>
  <configuration>
    <!-- Configuration here -->
  </configuration>
</plugin>
```

Then run:
```bash
mvn verify
```

---

## Understanding PIT Reports

### HTML Report Location
```
target/pit-reports/index.html
```

The HTML report includes:
- **Summary**: Overall mutation statistics
- **Detailed Results**: Per-class mutation details
- **Source Code View**: Mutated lines highlighted
- **Test Coverage**: Which tests killed which mutations

### XML Report Location
```
target/pit-reports/mutations.xml
```

The XML report contains:
- Machine-readable mutation data
- Mutation status (KILLED, SURVIVED, NO_COVERAGE, etc.)
- Test methods that killed each mutation
- Line numbers and mutator types

### Example XML Mutation Entry
```xml
<mutation detected='true' status='KILLED' numberOfTestsRun='1'>
  <sourceFile>OrderService.java</sourceFile>
  <mutatedClass>com.example.OrderService</mutatedClass>
  <mutatedMethod>placeOrder</mutatedMethod>
  <lineNumber>13</lineNumber>
  <mutator>org.pitest.mutationtest.engine.gregor.mutators.NegateConditionalsMutator</mutator>
  <killingTest>com.example.OrderServiceTest.testValidOrder()</killingTest>
  <description>negated conditional</description>
</mutation>
```

---

## Common Mutators

PIT supports various mutation types:

| Mutator | Description | Example |
|---------|-------------|---------|
| `CONDITIONALS_BOUNDARY` | Changes boundary conditions (< to <=) | `if (x > 10)` → `if (x >= 10)` |
| `NULL_RETURNS` | Replaces returns with null | `return order;` → `return null;` |
| `NEGATE_CONDITIONALS` | Inverts boolean conditions | `if (valid)` → `if (!valid)` |
| `MATH` | Modifies arithmetic operations | `a + b` → `a - b` |
| `VOID_METHOD_CALLS` | Removes void method calls | Removes logging calls |
| `REMOVE_CONDITIONALS` | Removes conditional statements | `if (x) { ... }` → `{ ... }` |
| `INCREMENTS` | Modifies increment/decrement | `i++` → `i--` |
| `FALSE_RETURNS` | Replaces returns with false | `return true;` → `return false;` |

---

## Interpreting Results

### Kill Rate Interpretation

- **90-100%**: Excellent test coverage - your tests catch almost all bugs
- **70-89%**: Good coverage - most issues will be caught
- **50-69%**: Fair coverage - many issues may slip through
- **<50%**: Poor coverage - significant gaps in test effectiveness

### Surviving Mutations Analysis

When a mutation survives (test doesn't fail), it indicates:

1. **Gap in test coverage**: The mutated code path isn't tested
2. **Weak assertions**: Tests check conditions but not thoroughly
3. **Missing boundary tests**: Edge cases aren't validated

### Example from This Project

```
ConditionalsBoundaryMutator - SURVIVED (1 mutation not killed)
LineNumber: 13
Original: if (amount.compareTo(new BigDecimal("100")) > 0)
Mutation: if (amount.compareTo(new BigDecimal("100")) >= 0)
```

This suggests tests don't cover the boundary condition at exactly 100.

---

## Best Practices

### 1. Baseline Measurement
- Run PIT early to establish a baseline kill rate
- Set incremental targets (e.g., 10% improvement per sprint)

### 2. Focus on Critical Code
- Don't aim for 100% mutation kill rate (diminishing returns)
- Focus on business logic and error handling
- Exclude trivial methods (getters, setters, toString)

### 3. Improve Tests for Survivors
- Analyze survived mutations
- Add specific tests for uncovered logic
- Test boundary conditions

### 4. CI/CD Integration
- Include PIT in your CI/CD pipeline
- Fail builds if kill rate drops below threshold
- Track kill rate trends over time

### 5. Exclude Unnecessary Code
```xml
<excludedMethods>
  <excludedMethod>toString</excludedMethod>
  <excludedMethod>hashCode</excludedMethod>
  <excludedMethod>equals</excludedMethod>
  <excludedMethod>canEqual</excludedMethod>
</excludedMethods>
```

---

## Troubleshooting

### Issue: PIT Runs Slowly
**Solution**: 
- Increase threads: `<threads>8</threads>`
- Reduce timeout: `<timeout>2000</timeout>`
- Limit targetClasses to specific packages

### Issue: "No tests executed"
**Solution**: 
- Verify targetTests pattern matches your test class names
- Ensure tests end with `*Test` or configure correct pattern
- Check that JUnit plugin is available

### Issue: High Memory Usage
**Solution**:
- Run with more heap: `mvn -Xmx2g org.pitest:pitest-maven:mutationCoverage`
- Reduce threads
- Process smaller packages at a time

### Issue: Tests fail during mutation analysis
**Solution**:
- Increase timeout: `<timeout>10000</timeout>`
- Check for tests with external dependencies (databases, APIs)
- Mock external dependencies in tests

---

## Integration with Build Tools

### Jenkins Pipeline Example
```groovy
stage('Mutation Testing') {
  steps {
    sh 'mvn org.pitest:pitest-maven:mutationCoverage'
    publishHTML([
      reportDir: 'target/pit-reports',
      reportFiles: 'index.html',
      reportName: 'PIT Mutation Report'
    ])
  }
}
```

### GitHub Actions Example
```yaml
- name: Run PIT Mutation Tests
  run: mvn org.pitest:pitest-maven:mutationCoverage

- name: Upload PIT Report
  uses: actions/upload-artifact@v2
  with:
    name: pit-reports
    path: target/pit-reports/
```

---

## Example Project Structure

```
my-project/
├── pom.xml
├── src/
│   ├── main/java/com/example/
│   │   ├── Service.java
│   │   └── Repository.java
│   └── test/java/com/example/
│       ├── ServiceTest.java
│       └── RepositoryTest.java
├── target/
│   ├── pit-reports/
│   │   ├── index.html          # Main report
│   │   ├── mutations.xml       # Machine-readable results
│   │   └── com.example/        # Package-level details
│   └── classes/
├── PITEST_SETUP_GUIDE.md       # This file
└── README.md
```

---

## Next Steps

1. Add PIT plugin to your `pom.xml`
2. Run `mvn org.pitest:pitest-maven:mutationCoverage`
3. Review `target/pit-reports/index.html`
4. Analyze survived mutations
5. Add tests for weak spots
6. Re-run and track improvement

---

**Last Updated**: December 24, 2025  
**PIT Version**: 1.15.8  
**Maven Plugin Version**: 1.15.8  
**JUnit Plugin Version**: 1.2.1

