
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Downloading source code'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                sh './mvnw clean verify'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t employee-api:latest .'
            }
        }
    }
}
