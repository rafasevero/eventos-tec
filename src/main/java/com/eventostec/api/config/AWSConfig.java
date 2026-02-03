package com.eventostec.api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration //cria a instancia do amazon s3 com as nossas credenciais p conseguir usar somente esse ibjeto
public class AWSConfig {

    @Value("${aws.s3.region}")
    private String awsRegion;

    @Bean
    public S3Client s3Client() {
        return S3Client.builder() // cria e configura o cliente que fará a comunicação com o serviço S3 da AWS
                .region(Region.of(awsRegion)) // define a região configurada no application.properties
                .credentialsProvider(ProfileCredentialsProvider.create("rafasevero-dev"))
                // o SDK vai buscar automaticamente as chaves (Access Key e Secret)
                // no arquivo criado em %USERPROFILE%\.aws\credentials
                .build();
    }
}
