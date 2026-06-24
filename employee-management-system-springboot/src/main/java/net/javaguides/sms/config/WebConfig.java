package net.javaguides.sms.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/dashboard")
                .addPathPatterns("/employees/**", "/employees"); // protect employees endpoints
    }

    // Optional: allow static resource mapping (if you have custom static folders)
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // default Spring Boot static mapping works (resources in /static), so this is optional
    }
}
