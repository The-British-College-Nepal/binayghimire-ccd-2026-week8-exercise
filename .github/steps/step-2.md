# 🌐 CCD Week 8 Interactive Lab: Developing a RESTful Java API & Client on AWS
**Cloud Computing Development (CRN 17561) · Level 6**  
**The British College Nepal (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [████████████░░░░░░] Step 2 of 3 (In Progress)
```

---

## 🎉 Step 1 Complete! Now Implement `POST /api/calculate` & History Tracking

---

## 📝 Step 2: Implement `POST` + History & Test `RestApiClient`

1. Pull `main` and create your Step 2 branch:
   ```bash
   git pull origin main
   git checkout -b feature/step2-post-history
   ```
2. In [`CalculatorService.java`](calculator-api/src/main/java/com/ccd/api/service/CalculatorService.java), implement `computeAndRecord(...)` so it computes the result, creates a `CalculationResponse`, appends it to `history`, and returns it.
3. In [`CalculatorController.java`](calculator-api/src/main/java/com/ccd/api/controller/CalculatorController.java), implement `@PostMapping("/api/calculate")`:
   * Return `ResponseEntity.status(HttpStatus.CREATED).body(resp)` (`201 Created`).
   * Return `400 Bad Request` (`Map.of("error", ex.getMessage())`) on `IllegalArgumentException`.
4. Run all tests and compile the client:
   ```bash
   mvn -f calculator-api/pom.xml test
   javac calculator-client/src/RestApiClient.java
   ```
5. **Live Local Smoke Test (two terminals):**
   * Terminal 1: `mvn -f calculator-api/pom.xml spring-boot:run`
   * Terminal 2: `java -cp calculator-client/src RestApiClient`
6. **Commit, Merge to `main` & Push:**
   ```bash
   git add calculator-api/
   git commit -m "feat(step2): add POST /api/calculate and history endpoints"
   git checkout main
   git merge feature/step2-post-history
   git push origin main
   ```
7. Pull `main` after GitHub Actions passes to unlock **Step 3 (AWS Deployment)**!
