diff --git a/root/.copilot/session-state/8e039d09e1d4432fae281c78465dfac1/plan.md b/root/.copilot/session-state/8e039d09e1d4432fae281c78465dfac1/plan.md
create file mode 100644
index 0000000..0000000
--- a/dev/null
+++ b/root/.copilot/session-state/8e039d09e1d4432fae281c78465dfac1/plan.md
copilot:whole-file-v1
@@ -1,0 +1,101 @@
+## Project comparison
+
+The project is a useful REST Assured learning workspace, but it is not yet a production-oriented API automation framework. It has many valuable demonstrations (REST Assured, TestNG, POJOs, specifications, properties, Excel, Allure), yet the test suite mixes examples, mutable global state, duplicate implementation styles, and external demo services.
+
+## Industry-standard comparison
+
+1. **Project structure**
+   - Suitable: Maven layout, separate test and resource areas, readable package names, and centralized POM dependencies.
+   - Gap: Production framework conventions are mixed with Java/TestNG teaching classes. API clients, POJOs, payload builders, configuration, and tests should be separated more consistently.
+
+2. **Reusable framework layer**
+   - Suitable: `RequestSpecification`, `ResponseSpecification`, POJO models, Allure filter, and payload classes show reusable patterns.
+   - Gap: Reuse is not complete. Many tests directly set `RestAssured.baseURI`, repeat request assertions/logging, embed JSON strings, read properties with Windows-specific paths, and store runtime state in source-controlled properties.
+
+3. **Test isolation and state**
+   - Suitable: The suite demonstrates an end-to-end grocery workflow and parameter-driven alternatives.
+   - Gap: The grocery suite depends on IDs, carts, tokens, and place IDs created by earlier tests or left in `Global.properties`. Tests also write live state back into the repository. A mature suite should create and clean up its own fixtures, use TestNG groups/data providers for independent setup, and keep credentials/configuration outside source control.
+
+4. **Assertions and contracts**
+   - Suitable: REST Assured status assertions and Allure result capture are present.
+   - Gap: Assertions are often limited to status codes or one field. Add response schema validation, typed deserialization, content-type/header checks, and JSON assertions for positive and negative cases.
+
+5. **Configuration**
+   - Suitable: Properties files and environment-specific values are present.
+   - Gap: There is no clear environment/profile contract or fallback. Relative and Windows-style paths reduce portability. Configuration should use Maven profiles or environment variables with validation and no secrets in the repository.
+
+6. **Build and execution**
+   - Suitable: Java 17, current TestNG/REST Assured dependencies, Allure, and explicit suite XML files are defined.
+   - Gap: Maven Surefire is pinned to an older plugin; Maven 3.5.1's compiler plugin is also dated. The POM has one hard-coded default suite and multiple overlapping suite XML files. Add Maven property-based suite selection, modern Surefire/compiler plugins, UTF-8 settings, and optional parallel execution without shared mutable state.
+
+7. **Data management**
+   - Suitable: Excel parameterization and payload examples exist.
+   - Gap: Data should come through typed builders or TestNG data providers; static live IDs and generated IDs should not be committed. Add CSV/JSON test data under resources with clear ownership.
+
+8. **Reporting and diagnostics**
+   - Suitable: Allure TestNG and Allure REST Assured dependencies are configured.
+   - Gap: Global `log().all()` output is noisy and not enough for failures. Attach request/response only for useful context, use Allure labels/steps, mask secrets, and publish reports in CI.
+
+9. **CI/CD and quality gates**
+   - Suitable: Maven commands are reproducible.
+   - Gap: No `.github/workflows`, CI matrix/profile, Maven Wrapper, coverage/static-analysis gates, or test-report publication are visible. Add pull-request builds, scheduled smoke/regression suites, and dependency/secret scanning.
+
+10. **Repository hygiene and licensing**
+   - Suitable: README and `.gitignore` cover setup and generated files.
+   - Gap: `Global.properties` currently contains live-looking cart, token, order, place, and product values. Remove runtime state and secrets from version control. `test-output` and reports should be ignored consistently, and a license is not present.
+
+## Suggested priority changes
+
+1. **Highest priority: make tests portable and safe**
+   - Move configuration to environment variables/system properties or Maven profiles.
+   - Stop writing generated IDs/tokens into `src/test/java/util/Global.properties`.
+   - Remove live values from tracked files and add templates/placeholders instead.
+   - Replace backslashes and file-relative assumptions with `src/test/resources` plus classpath loading.
+
+2. **Highest priority: establish an API-first framework layer**
+   - Create `config`, `specs`, `api/client`, `model`, `payload`, and `fixtures` packages.
+   - Centralize base URI, auth, headers, timeout, retry, logging filters, and response specifications.
+   - Keep `tests` independent of each other and free of raw JSON and direct file I/O.
+
+3. **High priority: improve test independence**
+   - Create prerequisites and cleanup inside `@BeforeMethod`/fixtures or API client helper methods.
+   - Replace suite-order and TestNG method dependencies with explicit setup/teardown.
+   - Preserve workflows only as intentional integration scenarios, not the default mechanism for unrelated tests.
+
+4. **High priority: strengthen assertions and coverage**
+   - Add JSON schema or strict contract checks for stable responses.
+   - Add positive/negative/error response tests and boundary/invalid parameter cases.
+   - Deserialize with typed POJOs and assert relevant business fields, not just status.
+
+5. **Medium priority: modernize build and execution**
+   - Upgrade Maven Compiler/Surefire plugins and standardize UTF-8.
+   - Use one suite strategy with Maven profiles or TestNG groups for smoke/regression.
+   - Enable parallel execution only after shared mutable state is removed.
+
+6. **Medium priority: add CI and governance**
+   - Add GitHub Actions for PR and scheduled runs.
+   - Publish Allure/TestNG reports and collect logs/artifacts.
+   - Add README quality badges, license, secret/dependency scanning, and environment setup.
+
+## Recommended target structure
+
+```text
+src/test/java/
+  config/
+  specs/
+  client/
+  model/
+  fixtures/
+  tests/grocery/
+  tests/googleMaps/
+src/test/resources/
+  config/{local,staging,production}.properties
+  payloads/
+  schemas/
+  testdata/
+  suites/
+```
+
+## Review outcome
+
+The project is a strong portfolio and learning repository: it demonstrates REST Assured fundamentals and reusable specification/POJO patterns. The main changes are not about replacing REST Assured or Allure; they are about reducing mutable source state, separating framework code from test code, and adding CI, contract, isolation, and configuration discipline.
