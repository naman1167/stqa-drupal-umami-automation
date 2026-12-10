pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out STQA Drupal Umami Automation repository...'
                checkout scm
            }
        }

        stage('Build & Run Selenium Tests') {
            steps {
                dir('selenium-framework') {
                    sh 'mvn clean test'
                }
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'selenium-framework/reports/**/*, selenium-framework/logs/**/*', allowEmptyArchive: true
            echo 'ExtentReport, Screenshots, and Execution Logs archived.'
        }
    }
}
