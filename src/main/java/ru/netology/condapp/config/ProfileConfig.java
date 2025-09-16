package ru.netology.condapp.config;


import ru.netology.condapp.profile.DevProfile;
import ru.netology.condapp.profile.ProductionProfile;
import ru.netology.condapp.profile.SystemProfile;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProfileConfig {

    @Bean
    @ConditionalOnProperty(prefix = "netology.profile", name = "dev", havingValue = "true")
    public SystemProfile devProfile() {
        return new DevProfile();
    }

    @Bean
    @ConditionalOnProperty(prefix = "netology.profile", name = "dev", havingValue = "false", matchIfMissing=true)
    public SystemProfile prodProfile() {
        return new ProductionProfile();
    }
}