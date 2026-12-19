# 🌐 CCD Week 8 Interactive Lab: Developing a RESTful Java API & Client on AWS
**Cloud Computing Development (CRN 17561) · Level 6**  
**The British College Nepal (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [██████░░░░░░░░░░░░] Step 1 of 3 (In Progress)
```

---

> [!IMPORTANT]
> ### 🏷️ Repository Creation & Naming Convention
> 1. Click **"Use this template"** ➡️ **"Create a new repository"**.
> 2. **Owner:** **`The-British-College-Nepal`** (or your own GitHub account).
> 3. **Repository Name:**
>    ```text
>    <your-name>-ccd-2026-week8-exercise
>    ```
> 4. **Visibility:** **Public** → click **"Create repository"**, then clone:
>    ```bash
>    git clone https://github.com/The-British-College-Nepal/<your-name>-ccd-2026-week8-exercise.git
>    cd <your-name>-ccd-2026-week8-exercise
>    ```

---

## 🎯 Lab Overview
In this lab, you build a complete **RESTful Java 21 + Spring Boot** service supporting `GET`, `POST`, and `DELETE`, pair it with a Java `HttpClient` application, and deploy it to **AWS Elastic Beanstalk (Corretto 21)**.

---

## 📝 Step 1: Implement Core Calculator Operations (`GET /api/{operation}`)

1. Run `./start_exercise.sh` (or switch to `feature/step1-core-rest`).
2. Open [`CalculatorService.java`](calculator-api/src/main/java/com/ccd/api/service/CalculatorService.java) and implement `compute(String operation, double a, double b)`:
   * Support `"add"`, `"subtract"`, `"multiply"`, `"divide"` (throw `IllegalArgumentException` if `b == 0`), and `"power"` (`Math.pow(a, b)`).
   * Throw `IllegalArgumentException("Unknown operation: " + operation)` for anything else.
3. Open [`CalculatorController.java`](calculator-api/src/main/java/com/ccd/api/controller/CalculatorController.java) and implement `@GetMapping("/api/{operation}")`:
   * Return `ResponseEntity.ok(new CalculationResponse(operation, a, b, result))`.
   * Catch `IllegalArgumentException` and return `ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()))`.
4. **Test locally:**
   ```bash
   mvn -f calculator-api/pom.xml test -Dtest=Step1CoreApiTest
   ```
5. **Commit, Merge to `main` & Push:**
   ```bash
   git add calculator-api/
   git commit -m "feat(step1): implement GET /api/{operation} endpoints"
   git checkout main
   git merge feature/step1-core-rest
   git push origin main
   ```
6. Pull `main` after GitHub Actions passes to unlock **Step 2**!
