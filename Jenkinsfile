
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
                echo 'Checking out Simple Calculator source code...'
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
                echo 'Compiling Java source code...'
                bat 'mvn clean compile'
            }
        }

        stage('JUnit Tests') {
            steps {
                echo 'Running calculator test cases...'
                bat 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: false,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Creating executable JAR...'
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
            echo 'SUCCESS: Simple Calculator CI completed.'
        }

        failure {
            echo 'FAILED: Check Console Output.'
        }

        always {
            echo 'Jenkins pipeline execution finished.'
        }
    }
}
