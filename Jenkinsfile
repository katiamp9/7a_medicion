pipeline {
    agent any


    options {
        timeout(time: 10, unit: 'MINUTES')
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B -DskipTests clean package'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Deliver') {
            steps {
                script {
                    sh 'chmod +x ./jenkins/scripts/deliver.sh'
                    sh "./jenkins/scripts/deliver.sh ${testNumber}"
                }
            }
        }
    }

}
