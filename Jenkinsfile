pipeline {
    agent any

    parameters {
        choice(name: 'TEST_NUMBER', choices: ['1', '2', '3', '4'],
               description: 'Test del programa 7 que ejecuta deliver.sh')
    }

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
                    def testNumber = params.TEST_NUMBER ?: '1'
                    sh 'chmod +x ./jenkins/scripts/deliver.sh'
                    sh "./jenkins/scripts/deliver.sh ${testNumber}"
                }
            }
        }
    }

}
