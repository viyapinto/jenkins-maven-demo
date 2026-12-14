
// Runs a command with 'sh' on Linux/macOS and 'bat' on Windows
def run(String cmd) {
    if (isUnix()) {
        sh cmd
    } else {
        bat cmd
    }
}

pipeline {
    agent any

    tools {
        jdk   'JDK21'
        maven 'Maven3'
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Retrieving source code from GitHub'
                checkout scm
            }
        }

        stage('Environment Check') {
            steps {
                script {
                    run('java -version')
                    run('mvn -version')
                    run('git --version')
                }
            }
        }

        stage('Clean') {
            steps {
                script { run('mvn -B clean') }
            }
        }

        stage('Compile') {
            steps {
                script { run('mvn -B compile') }
            }
        }

        stage('Test') {
            steps {
                script { run('mvn -B test') }
            }
            post {
                always {
                    junit allowEmptyResults: true,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                script { run('mvn -B package -DskipTests') }
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            echo 'BUILD SUCCESSFUL!'
        }
        failure {
            echo 'BUILD FAILED! Check the console output.'
        }
    }
}
