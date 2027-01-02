package com.spring.rest.util;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.springdoc.core.customizers.OpenApiCustomiser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    // Optional override (e.g. via env var APP_SWAGGER_SERVER_URL); blank = use live request origin
    @Value("${app.swagger.server-url:}")
    private String configuredServerUrl;

    private String cleanContextPath(HttpServletRequest request) {
        String ctx = (contextPath != null && !contextPath.isBlank())
                ? contextPath
                : (request != null ? request.getContextPath() : "");
        if (ctx == null || ctx.isBlank() || "/".equals(ctx.trim())) {
            return "";
        }
        return "/" + ctx.trim().replaceAll("^/+|/+$", "");
    }

    private String resolveServerUrl() {
        if (configuredServerUrl != null && !configuredServerUrl.isBlank()) {
            return configuredServerUrl.trim().replaceAll("/+$", "");
        }

        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            return cleanContextPath(null);
        }

        HttpServletRequest request = attrs.getRequest();
        String scheme = firstNonBlank(request.getHeader("X-Forwarded-Proto"), request.getScheme());
        String host = firstNonBlank(
                request.getHeader("X-Forwarded-Host"),
                request.getHeader("Host"),
                request.getServerName() + (request.getServerPort() > 0 ? ":" + request.getServerPort() : "")
        );
        String cleanContext = cleanContextPath(request);

        if (host.isBlank()) {
            return cleanContext.isEmpty() ? "/" : cleanContext;
        }
        return scheme + "://" + host + cleanContext;
    }

    private String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value.split(",")[0].trim();
            }
        }
        return "";
    }

    private SecurityScheme bearerJwtScheme() {
        return new SecurityScheme()
                .name("Authorization")
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .description("Enter JWT token only (Swagger UI adds 'Bearer ' automatically)");
    }

    @Bean
    public OpenAPI customizeOpenAPI() {
        String url = resolveServerUrl();
        OpenAPI openAPI = new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components().addSecuritySchemes(SECURITY_SCHEME_NAME, bearerJwtScheme()));

        if (url != null && !url.isBlank()) {
            openAPI.servers(List.of(new Server().url(url).description("Active Server")));
        }
        return openAPI;
    }

    @Bean
    @Order(Ordered.LOWEST_PRECEDENCE)
    public OpenApiCustomiser dynamicServerAndJwtCustomiser() {
        return openApi -> {
            String url = resolveServerUrl();
            if (url != null && !url.isBlank()) {
                openApi.setServers(List.of(new Server().url(url).description("Active Server")));
            }

            if (openApi.getComponents() == null) {
                openApi.setComponents(new Components());
            }
            if (openApi.getComponents().getSecuritySchemes() == null
                    || !openApi.getComponents().getSecuritySchemes().containsKey(SECURITY_SCHEME_NAME)) {
                openApi.getComponents().addSecuritySchemes(SECURITY_SCHEME_NAME, bearerJwtScheme());
            }

            if (openApi.getSecurity() == null || openApi.getSecurity().isEmpty()) {
                openApi.addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME));
            }
        };
    }
}
