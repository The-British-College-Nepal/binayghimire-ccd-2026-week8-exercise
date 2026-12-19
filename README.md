# 🌐 CCD Week 8 Interactive Lab: Developing a RESTful Java API & Client on AWS
**Cloud Computing Development (CRN 17561) · Level 6**  
**The British College Nepal (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [██████████████████] Step 3 of 3 (Final Step)
```

---

## 🚀 Step 3: Deploy Your Full REST API to AWS Elastic Beanstalk

### 1. Build the Deployable JAR
```bash
mvn -f calculator-api/pom.xml clean package
```
Locate `calculator-api/target/calculator-api-1.0.0.jar`.

### 2. Deploy to AWS Elastic Beanstalk (Corretto 21)
1. **AWS Console → Elastic Beanstalk → Create application / environment**.
2. **Platform:** `Java` → `Corretto 21 running on 64bit Amazon Linux 2023`.
3. **Presets:** `Single instance (free tier eligible)` · **Upload:** `calculator-api-1.0.0.jar`.
4. Once healthy, run `java -cp calculator-client/src RestApiClient` against `http://<your-eb-domain>` and verify `POST /api/calculate` and `GET /api/history` live on AWS!
5. **Clean up:** Terminate the Elastic Beanstalk environment and delete the application.

### 3. Record Evidence & Push
1. Replace all `TODO` items in [`AWS_DEPLOYMENT.md`](AWS_DEPLOYMENT.md).
2. Commit and push to `main`:
   ```bash
   git add AWS_DEPLOYMENT.md
   git commit -m "docs(step3): record Week 8 AWS Elastic Beanstalk evidence"
   git push origin main
   ```
3. Pull `main` when Actions completes!
