pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
                echo 'Code checked out successfully'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

       stage('Execute Tests') {
           steps {
               bat 'mvn test'
           }
           post {
               always {
                   publishHTML(target: [
                       reportDir: 'target/cucumber-reports',
                       reportFiles: 'cucumber.html',
                       reportName: 'Cucumber HTML Report',
                       keepAll: true,
                       alwaysLinkToLastBuild: true,
                       allowMissing: true
                   ])
               }
           }
       }
    }
}