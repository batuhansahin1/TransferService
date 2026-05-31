package com.walletProject.transferService.core.utilities.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class FeignClientInterceptor implements RequestInterceptor {

    private static final String AUTHORIZATION_HEADER = "Authorization";

    @Override
    public void apply(RequestTemplate requestTemplate) {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        
        if (requestAttributes != null) {
            String authorization = requestAttributes.getRequest().getHeader(AUTHORIZATION_HEADER);
            if (authorization != null) {
                // Attach the JWT to the outgoing Feign request
                requestTemplate.header(AUTHORIZATION_HEADER, authorization);
            }
        }
    }
}