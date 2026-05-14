def call() {
    withCredentials([string(credentialsId: 'nvd-api-key', variable: 'NVD_KEY')]) {
        dependencyCheck additionalArguments: """
            --scan ./ \
            --format XML \
            --out . \
            --data /var/lib/jenkins/owasp-data \
            --nvdApiKey ${NVD_KEY}
        """, odcInstallation: 'OWASP'
        
        dependencyCheckPublisher pattern: '**/dependency-check-report.xml'
    }
}