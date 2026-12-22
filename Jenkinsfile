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
        stage('Deploy') {
    steps {
        sh '''
            docker stop shopcalc-162 || true
            docker rm shopcalc-162 || true

            docker run -d \
                --name shopcalc-162 \
                -p 8162:8080 \
                -e REG_NO=FA23BSE162 \
                shopcalc-162:${BUILD_NUMBER}
        '''
    }
}
        stage('Smoke Test') {
    steps {
        sh '''
            echo "Testing score endpoint..."

            test "$(curl -fsS 'http://localhost:8162/score?x=5')" = "16"

            test "$(curl -fsS 'http://localhost:8162/score?x=10')" = "26"

            echo "Smoke tests passed!"
        '''
    }
}
    }
    post {
    success {
        echo 'ShopCalc pipeline completed successfully!'
    }

    failure {
        echo 'ShopCalc pipeline failed!'
    }

    always {
        sh 'docker image prune -f'
    }
}
}
