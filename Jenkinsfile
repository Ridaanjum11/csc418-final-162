pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean test'
            }
        }

        stage('Publish Test Results') {
            steps {
                junit 'target/surefire-reports/*.xml'
            }
        }
        stage('Package JAR') {
           steps {
               sh 'mvn -B -DskipTests package'
    }
}
        stage('Archive Artifact') {
    steps {
        archiveArtifacts artifacts: 'target/shopcalc.jar', fingerprint: true
    }
}
        stage('Docker Build') {
    steps {
        sh 'docker build -t shopcalc-162:${BUILD_NUMBER} .'
    }
}
        stage('Manual Approval') {
    steps {
        timeout(time: 5, unit: 'MINUTES') {
            input(
                message: 'Do you approve ShopCalc deployment?',
                ok: 'Approve Deployment'
            )
        }
    }
}
    }
}
