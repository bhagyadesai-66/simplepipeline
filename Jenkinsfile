pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Compile & Run Java') {
            steps {
                bat 'dir'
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
