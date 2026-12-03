
pipeline {
    agent any

    tools {
        jdk &#39;JDK 25&#39;
        maven &#39;Maven-3.10&#39;
    }
    stages {

        stage('Git Checkout') {
            steps {
                echo 'Fetching code from GitHub'
                checkout scm
            }
        }

      

        stage('SonarQube Analysis') {
            steps {
                echo 'Running SonarQube Analysis'

                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar -Dsonar.projectKey=Jenkins-Calculator'
                }
            }
        }
    }

    post {
        success {
            echo 'Build and SonarQube Analysis Successful!'
        }

        failure {
            echo 'Build Failed. Check Console Output.'
        }
    }
}
