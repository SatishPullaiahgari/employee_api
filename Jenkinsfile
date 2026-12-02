
pipeline {
    agent any

    environment {
        SPRING_DATASOURCE_URL = 'jdbc:postgresql://host.docker.internal:5432/employee_db'
        SPRING_DATASOURCE_USERNAME = 'satish'
        SPRING_DATASOURCE_PASSWORD = ''
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh './mvnw clean compile'
            }
        }

        stage('Test') {
            steps {
                sh './mvnw test'
            }
        }

        stage('Package') {
            steps {
                sh './mvnw package -DskipTests'
            }
        }
        stage('Docker Build') {
    steps {
        sh '''
            docker build -t employee-api:1.0 .
        '''
    }
}
    }
}
