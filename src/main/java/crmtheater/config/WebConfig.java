package crmtheater.config;

import crmtheater.security.NeedAuthInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final NeedAuthInterceptor needAuthInterceptor;

    public WebConfig(NeedAuthInterceptor needAuthInterceptor) {
        this.needAuthInterceptor = needAuthInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this.needAuthInterceptor)
                .addPathPatterns("/**");
    }
}
