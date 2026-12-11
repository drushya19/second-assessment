pipeline {
    agent any
    tools { jdk 'jdk21'; maven 'maven' }
    options { timestamps(); disableConcurrentBuilds() }
    stages {
        stage('SCM Checkout') { steps { echo 'Checking out Simple Calculator'; checkout scm } }
        stage('Java and Maven Version') { steps { bat 'java -version'; bat 'mvn -version' } }
        stage('Clean and Compile') { steps { bat 'mvn -B clean compile' } }
        stage('JUnit Tests') {
            steps { bat 'mvn -B test' }
            post { always { junit allowEmptyResults: false, testResults: 'target/surefire-reports/*.xml' } }
        }
        stage('Package') { steps { bat 'mvn -B package -DskipTests' } }
        stage('Archive Artifact') { steps { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true } }
    }
    post { success { echo 'SUCCESS: Simple Calculator CI completed.' } failure { echo 'FAILED: Check Console Output.' } }
}
