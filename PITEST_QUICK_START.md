# PIT Quick Start Guide

## Quick Commands

### Run PIT Mutation Coverage Analysis
```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

### Run with Clean Build
```bash
mvn clean compile test-compile org.pitest:pitest-maven:mutationCoverage
```

### View HTML Report
```bash
open target/pit-reports/index.html
```

## What You'll See

The PIT analysis will:
1. Compile your source code
2. Generate mutations (small code modifications)
3. Run your tests against each mutation
4. Determine if tests "kill" (detect) the mutations
5. Generate reports showing:
   - Mutation Kill Rate (coverage percentage)
   - Which mutations survived (weren't caught by tests)
   - Test strength analysis

## Report Files

After running PIT, you'll find:
- `target/pit-reports/index.html` - Main visual report
- `target/pit-reports/mutations.xml` - Machine-readable results
- `target/pit-reports/com.demo.orders.*/` - Package-level details

## Key Metrics

### Line Coverage: 82%
Percentage of source code lines that are executed by your tests

### Mutation Coverage: 71%
Percentage of code mutations detected by your tests
- 35 mutations were generated
- 25 were killed (detected by tests)
- 10 survived (tests didn't catch them)

### Test Strength: 100%
Percentage of detected mutations that have corresponding test assertions

## Interpretation Guide

### Mutation Coverage Ratings
- **90-100%**: Excellent - Your tests catch almost all bugs
- **70-89%**: Good - Most issues will be caught
- **50-69%**: Fair - Many issues may slip through
- **<50%**: Poor - Significant gaps in test effectiveness

## Improving Coverage

1. **Review the HTML Report**
   - Look for "SURVIVED" mutations
   - Check which lines/methods have low coverage

2. **Identify Gaps**
   - Find untested code paths
   - Look for missing boundary condition tests
   - Check for weak assertions

3. **Add Tests**
   - Create tests for survived mutations
   - Test edge cases more thoroughly
   - Add more specific assertions

4. **Re-run Analysis**
   - Run PIT again to measure improvement
   - Track progress over time

## Example: Analyzing a Survived Mutation

From the HTML report, you might see:

```
File: OrderService.java
Line: 42
Mutation: Negate Conditional
Original: if (order.getTotal() > 100)
Mutated:  if (order.getTotal() <= 100)
Status: SURVIVED
```

This means:
- Your tests don't distinguish between `>` and `<=`
- You should add a test with `order.getTotal() == 100` (boundary)
- Ensure assertions fail when the boundary changes

## Tips for Success

1. **Focus on Important Code**
   - Prioritize business logic and validation
   - Don't aim for 100% (diminishing returns)
   - Exclude trivial methods (getters, toString, etc.)

2. **Use Boundary Tests**
   - Test at limits and edges
   - Test with values just above/below boundaries
   - Test with special values (null, empty, zero, negative)

3. **Make Strong Assertions**
   - Test return values and state changes
   - Don't just verify method calls
   - Check both positive and negative cases

4. **Run Regularly**
   - Include PIT in your CI/CD pipeline
   - Monitor mutation coverage trends
   - Set coverage targets (e.g., 70%+)

## Integration

Add to your Maven build to run automatically:

```bash
mvn verify
```

(PIT will run during the verify phase if executions are configured)

## Current Project Status

- **Lines of Code Analyzed**: 73
- **Lines Covered by Tests**: 60 (82%)
- **Total Mutations Generated**: 35
- **Mutations Killed by Tests**: 25 (71%)
- **Quality**: Good test coverage

## Next Actions

1. Open `target/pit-reports/index.html` in your browser
2. Identify packages with coverage < 70%
3. Review survived mutations
4. Add targeted tests for uncovered areas
5. Re-run PIT to verify improvements

---

**For detailed configuration information**, see: `PITEST_CONFIGURATION_SUMMARY.md`  
**For comprehensive guide**, see: `src/main/resources/PITEST_SETUP_GUIDE.md`

