pipeline {

agent any

tools {

maven 'Maven3'

}

environment {

SONAR = tool 'SonarScanner'

}

stages {

stage('Checkout') {

steps {

git branch: 'main',
url: 'https://github.com/user/java-webapp.git'

}

}

stage('Compile') {

steps {

sh 'mvn clean compile'

}

}

stage('Unit Test') {

steps {

sh 'mvn test'

}

post {

always {

junit '**/surefire-reports/*.xml'

}

}

}

stage('SonarQube Analysis') {

steps {

withSonarQubeEnv('Sonar') {

sh '''
mvn sonar:sonar \
-Dsonar.projectKey=java-webapp
'''
}

}

}

stage('Package') {

steps {

sh 'mvn package'

}

}

stage('Archive') {

steps {

archiveArtifacts 'target/*.war'

}

}

stage('Deploy') {

steps {

sshPublisher(

publishers: [

sshPublisherDesc(

configName: 'TomcatServer',

transfers: [

sshTransfer(

sourceFiles: 'target/*.war',

removePrefix: 'target',

remoteDirectory: '/opt/tomcat/webapps'

)

]

)

]

)

}

}

}

}