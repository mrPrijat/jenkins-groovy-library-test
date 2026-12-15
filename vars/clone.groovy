dev call(String url, String branch){
                echo 'This is cloning the code'

                git url: "${url}", branch: "${branch}"
             // git url: 'https://github.com/mrPrijat/Django-Test-For-DevOps.git', branch: 'main'

                echo 'Code cloning successful'
  
}
