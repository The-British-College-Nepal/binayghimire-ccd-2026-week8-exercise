# Week 8 AWS Elastic Beanstalk Deployment Evidence

This document records the deployment of `calculator-api-1.0.0.jar` (Spring Boot REST calculator API) to AWS Elastic Beanstalk on the **Corretto 21 running on 64bit Amazon Linux 2023** platform, the live tests performed against it, and the cleanup afterwards.

- **Student Name:** Binay Ghimire
- **Student ID:** c7576087
- **AWS Region:** ap-southeast-2
- **Elastic Beanstalk URL:** http://ccd-week8-env.eba-pd64wsfu.ap-southeast-2.elasticbeanstalk.com
- **Application / Environment:** `ccd-week8-calculator` / `ccd-week8-env` (SingleInstance, `t3.micro`)
- **POST `/api/calculate` Tested:** Yes — `POST {"operation":"power","a":2,"b":5}` returned HTTP 201 with `{"operation":"power","a":2.0,"b":5.0,"result":32.0,"timestamp":"2026-12-19T07:27:23.138283027Z"}`
- **Cleanup Confirmed (EB Environment Terminated):** Yes

## Reflection & Observations

1. **GET vs POST semantics:** `GET /api/{operation}?a=7&b=3` is an idempotent query — it only reads/computes a result, changes no server state, and is safe to repeat or cache. `POST /api/calculate` is state-changing: it computes the result **and appends it to the in-memory history**, so repeating the same POST creates another history entry. That difference is why the history list grows only through POST calls, and why `DELETE /api/history` exists to clear it.
2. **Live `RestApiClient` output:** Running `RestApiClient` against `http://ccd-week8-env.eba-pd64wsfu.ap-southeast-2.elasticbeanstalk.com` with operation `multiply`, `a=7`, `b=3` printed `POST /api/calculate [201] -> {"operation":"multiply","a":7.0,"b":3.0,"result":21.0,...}` followed by `GET /api/history [200] -> [...]` containing both the earlier `power` (2^5 = 32.0) and the new `multiply` (7 × 3 = 21.0) entries. The same checks with `curl` confirmed `GET /` returned `{"status":"ok","service":"ccd-week8-calculator-api"}` (HTTP 200) and `GET /api/add?a=7&b=3` returned `result: 10.0` (HTTP 200).
3. **HTTP status codes:** `200 OK` means the request succeeded and a representation is returned (health check, GET calculation, history). `201 Created` means a new resource was created — here, a new history entry — so POST returns 201 rather than 200. `400 Bad Request` means the client sent invalid input (divide by zero, unknown operation); the API returns a JSON `{"error": "..."}` body, verified live with `POST {"operation":"divide","a":10,"b":0}` returning HTTP 400 and `"Division by zero is not allowed"`. Clients can therefore distinguish success, creation, and their own input errors from the status code alone.
4. **Issues encountered:** Two local issues, neither in the deployed code. First, the local smoke test on the default port 5000 failed because macOS AirPlay (ControlCenter) already listens on 5000, so the test was rerun on port 8080. Second, the account had no default `aws-elasticbeanstalk-ec2-role` instance profile, so that standard IAM role/instance profile (with the `AWSElasticBeanstalkWebtier` policy) was created before launching the environment. Packaging itself was straightforward: `mvn clean package` produced the executable `calculator-api-1.0.0.jar`, which was uploaded to the Elastic Beanstalk S3 bucket and registered as application version `v1`.
5. **Cleanup verification:** After testing, the environment was terminated with `terminate-environment` and polled until its status was `Terminated`; the application `ccd-week8-calculator` was then deleted, and `describe-applications` confirmed only the unrelated `snapcloud` application remained. The uploaded JAR was deleted from `s3://elasticbeanstalk-ap-southeast-2-070925672789/week8/`, and a final `curl` to the environment URL returned no response, confirming the instance behind it no longer exists.
