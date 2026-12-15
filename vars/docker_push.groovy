def call(String ImageName, String ImageTag, String DockerHubUser) {
    withCredentials([usernamePassword(
        credentialsId: 'dockerHubCredential',
        usernameVariable: 'dockerHubUser',
        passwordVariable: 'dockerHubPass'
    )]) {
        sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPass}"
        sh "docker image tag ${ImageName}:${ImageTag} ${DockerHubUser}/${ImageName}:${ImageTag}"
        sh "docker push ${DockerHubUser}/${ImageName}:${ImageTag}"
    }
}

  
