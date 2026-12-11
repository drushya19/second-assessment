
pipeline {
    agent any

    tools {
        jdk 'jdk-25'
        maven 'maven3'
    }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('SCM Checkout') {
            steps {
                echo 'Checking out Second Assessment source code...'
                checkout scm
            }
        }

        stage('Java and Maven Version') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Clean and Compile') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('JUnit Tests') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: false,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.1.0.4751:sonar -Dsonar.projectKey=second-assessment'
                }
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Second Assessment CI completed.'
        }
        failure {
            echo 'FAILED: Check Console Output.'
        }
        always {
            echo 'Jenkins pipeline execution finished.'
        }
    }
}

pipeline {
    agent any

    tools {
        jdk 'jdk-25'
        maven 'maven3'
    }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('SCM Checkout') {
            steps {
                echo 'Checking out Second Assessment source code...'
                checkout scm
            }
        }

        stage('Java and Maven Version') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Clean and Compile') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('JUnit Tests') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: false,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.1.0.4751:sonar -Dsonar.projectKey=second-assessment'
                }
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Second Assessment CI completed.'
        }
        failure {
            echo 'FAILED: Check Console Output.'
        }
        always {
            echo 'Jenkins pipeline execution finished.'
        }
    }
}
