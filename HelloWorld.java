pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Build started successfully'
            }
        }

        stage('Compile & Run Java') {
            steps {
                bat 'javac HelloWorld.java'
                bat 'java HelloWorld'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing completed successfully'
            }
        }
    }

    post {
        success {
            echo 'BUILD SUCCESSFUL!'
        }
    }
}
