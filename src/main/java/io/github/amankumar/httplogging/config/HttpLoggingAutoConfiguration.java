package io.github.amankumar.httplogging.config;

import io.github.amankumar.httplogging.filter.HttpLoggerFilter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class HttpLoggingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(HttpLoggerFilter.class)
    public HttpLoggerFilter httpLoggerFilter(){
        return new HttpLoggerFilter();
    }
}
