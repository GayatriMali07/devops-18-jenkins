pipeline {
    agent any

    stages {
        stage('pull') {
            steps {
             git branch: 'main', url: 'https://github.com/iamtruptimane/node-js-app-CICD.git'

            }
        }
         stage('Build') {
            steps {
              echo 'buidling...'

            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}
