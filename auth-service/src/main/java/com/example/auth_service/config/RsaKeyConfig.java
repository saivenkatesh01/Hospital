package com.example.auth_service.config;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.security.converter.RsaKeyConverters;

@Configuration
public class RsaKeyConfig {

    @Value("classpath:keys/private.pem")
    private Resource privateKeyResource;

    @Value("classpath:keys/public.pem")
    private Resource publicKeyResource;

    @Bean
    public RSAPrivateKey privateKey() throws Exception {
        return RsaKeyConverters.pkcs8()
                .convert(privateKeyResource.getInputStream());
    }

    @Bean
    public RSAPublicKey publicKey() throws Exception {
        return RsaKeyConverters.x509()
                .convert(publicKeyResource.getInputStream());
    }
}
