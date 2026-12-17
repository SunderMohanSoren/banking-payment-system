
pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven-3.8.7'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Unit Tests & Code Coverage') {
            steps {
                sh 'mvn test jacoco:report'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    sh '''
                        mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar \
                          -Dsonar.projectKey=Banking-Payment-System \
                          -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                    '''
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t banking-payment-system:boot4-metrics-v1 .
                '''
            }
        }

        stage('Trivy Security Scan') {
            steps {
                sh '''
                    trivy image \
                      --timeout 20m \
                      --severity HIGH,CRITICAL \
                      --exit-code 0 \
                      banking-payment-system:boot4-metrics-v1
                '''
            }
        }

        stage('Docker Hub Push') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_PASSWORD'
                    )
                ]) {
                    sh '''
                        set +x

                        echo "$DOCKERHUB_PASSWORD" | docker login \
                          -u "$DOCKERHUB_USERNAME" \
                          --password-stdin

                        docker tag banking-payment-system:boot4-metrics-v1 \
                          "$DOCKERHUB_USERNAME/banking-payment-system:boot4-metrics-v1"

                        docker push \
                          "$DOCKERHUB_USERNAME/banking-payment-system:boot4-metrics-v1"

                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Banking Payment System pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Please check the console output.'
        }
    }
}
