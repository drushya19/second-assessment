# Simple Calculator — Jenkins Project

Java files: `calci.java` and `calcitest.java`.

## Project structure
- `src/main/java/com/example/calculator/calci.java` — calculator application
- `src/test/java/com/example/calculator/calcitest.java` — JUnit tests
- `pom.xml` — Maven build and test configuration
- `Jenkinsfile` — Part 1 Jenkins CI
- `Jenkinsfile.part2` — Part 2 Jenkins + SonarQube
- `Jenkinsfile.part3` — Part 3 Jenkins + Docker Hub
- `Dockerfile` — Docker image definition

## Part 1 — laptop
1. Install JDK 21, Maven 3.x, Git and Jenkins.
2. Extract ZIP and open this folder in VS Code.
3. Run `mvn clean test`, then `mvn clean package`.
4. Create an empty GitHub repository named `Simple-calculator`.
5. From this folder run:
   `git init`
   `git add .`
   `git commit -m "Add Simple Calculator project"`
   `git branch -M main`
   `git remote add origin https://github.com/YOUR-USERNAME/Simple-calculator.git`
   `git push -u origin main`
6. Jenkins → Manage Jenkins → Tools: configure JDK name `jdk21` and Maven name `maven`.
7. New Item → Pipeline → name `Simple-calculator`.
8. Pipeline Definition: Pipeline script from SCM; SCM Git; enter repository URL; branch `*/main`; Script Path `Jenkinsfile`.
9. Save → Build Now. Inspect the stage view and Console Output.

Part 1 does not need Docker or SonarQube.

## Part 2 — college system: SonarQube
1. Confirm the college SonarQube URL and that Jenkins can reach it.
2. Install the Jenkins **SonarQube Scanner** plugin if needed.
3. Create a SonarQube project with key `simple-calculator` and generate a token.
4. Jenkins → Credentials: add Secret text with the token and ID `sonarqube-token`.
5. Jenkins → Manage Jenkins → System → SonarQube servers: server name `SonarQube`, actual server URL, token credential `sonarqube-token`.
6. Configure a SonarQube webhook to `http://YOUR-JENKINS-HOST:8080/sonarqube-webhook/` (use the host reachable from SonarQube; keep trailing slash).
7. In the Jenkins job set Script Path to `Jenkinsfile.part2`, save and Build Now.
8. If Quality Gate times out, check the webhook, network access and server name.

## Part 3 — college system: Docker Hub
1. Confirm Docker is installed, running and available to the Jenkins agent (`docker version` must work there).
2. Create a Docker Hub repository named `simple-calculator`.
3. Jenkins → Credentials: add Username with password; username is your Docker Hub username, password is a Docker Hub access token, ID `dockerhub-credentials`.
4. Edit `Jenkinsfile.part3` and replace `YOUR-DOCKERHUB-USERNAME`.
5. Push the changed Jenkinsfile to GitHub.
6. Set Jenkins Script Path to `Jenkinsfile.part3`, save and Build Now.
7. The pipeline pushes `YOUR-DOCKERHUB-USERNAME/simple-calculator:BUILD_NUMBER` and `:latest`.

Docker must be accessible to the Jenkins service/agent, not just your desktop account. Ask the college administrator if the agent cannot access Docker.

## Application
The console app supports addition, subtraction, multiplication and division. It handles invalid input and division by zero. JUnit tests cover the four operations, negative numbers and division by zero.

Never commit access tokens or passwords to GitHub.
