pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test') {
            steps {
                dir('learnjenkins'){
                  bat 'mvn -B clean test'
                }
            }
        }
    }
      
    post {
        always {
            junit allowEmptyResults: true, testResults: 'learnjenkins/target/surefire-reports/*.xml'
        }
    }
}