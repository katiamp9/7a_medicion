// Pipeline declarativo de Jenkins para el Programa 7 (búsqueda de x en la distribución t).
// Requisitos en la máquina de Jenkins: JDK 17+ y Maven (mvn) disponibles en el PATH,
// o configurados en "Manage Jenkins > Tools" (ver JENKINS.md).

// Ejecuta Maven en Linux/macOS (sh) o en Windows (bat).
def mvn(String args) {
    if (isUnix()) {
        sh "mvn -B ${args}"
    } else {
        bat "mvn -B ${args}"
    }
}

pipeline {
    agent any

    // Si configuraste JDK y Maven en "Manage Jenkins > Tools", descomenta y usa tus nombres:
    // tools {
    //     jdk   'JDK17'
    //     maven 'Maven3'
    // }

    options {
        timeout(time: 10, unit: 'MINUTES')
    }

    stages {
        stage('Compilar') {
            steps {
                mvn 'clean compile'
            }
        }

        stage('Pruebas unitarias') {
            steps {
                mvn 'test'
            }
            post {
                always {
                    // Publica el reporte de JUnit: aparece como "Test Result" en el build.
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Ejecutar programa') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -cp target/classes javareverse.App'
                    } else {
                        bat 'java -cp target/classes javareverse.App'
                    }
                }
            }
        }
    }

    post {
        success {
            // Guarda los archivos de resultados generados por el programa.
            archiveArtifacts artifacts: 'resultados*.txt', allowEmptyArchive: true
        }
    }
}
