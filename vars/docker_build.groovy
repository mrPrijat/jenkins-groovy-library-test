def call(String ProjectName, String ImageTag, String DockerHubUser) {
    echo 'Build Stage'
    sh "docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} ."
}
