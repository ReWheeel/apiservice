package com.rewheel.apiservice.config;

import com.rewheel.apiservice.exception.ErrorDetails;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.method.HandlerMethod;

import java.lang.annotation.Annotation;
import java.util.Arrays;

@Configuration
public class OpenApiConfig {

    private static final String TOKEN = "token";

    @Bean
    OpenAPI openApi() {
        Components components = new Components().addSecuritySchemes(TOKEN,
                new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT"));
        ModelConverters.getInstance().readAll(ErrorDetails.class).forEach(components::addSchemas);

        return new OpenAPI()
                .info(new Info().title("ReWheel API").version("1.0").description("""
                        Turns bike rides into points that can be exchanged for coupons.

                        To try it, log in with the demo account in `POST /api/v1/auth/login`, copy the
                        `token` of the response and paste it in **Authorize**."""))
                .components(components)
                .addSecurityItem(new SecurityRequirement().addList(TOKEN));
    }

    /** Adds the access rule and the errors every endpoint shares, so controllers only document their own. */
    @Bean
    OperationCustomizer commonResponses() {
        return (operation, method) -> {
            PreAuthorize rule = method.getMethodAnnotation(PreAuthorize.class);
            if (hasParameter(method, RequestBody.class)) addError(operation, "400", "The request is not valid");
            if (!method.hasMethodAnnotation(SecurityRequirements.class)) {
                operation.getResponses().addApiResponse("401", new ApiResponse().description("The token is missing or expired"));
            }
            if (rule != null) {
                String details = operation.getDescription() == null ? "" : operation.getDescription() + " ";
                operation.setDescription(details + whoCanUse(rule.value()));
                addError(operation, "403", "You do not have access to this resource");
            }
            if (hasParameter(method, PathVariable.class)) addError(operation, "404", "Not found");
            return operation;
        };
    }

    private static String whoCanUse(String rule) {
        return switch (rule) {
            case Access.ADMIN -> "Requires the `ADMIN` role.";
            case Access.SELF_FROM -> "`userFrom` must be the current user.";
            default -> "Only for the owner or an `ADMIN`.";
        };
    }

    private static boolean hasParameter(HandlerMethod method, Class<? extends Annotation> annotation) {
        return Arrays.stream(method.getMethodParameters()).anyMatch(p -> p.hasParameterAnnotation(annotation));
    }

    private static void addError(Operation operation, String code, String description) {
        if (operation.getResponses().containsKey(code)) return;
        Schema<?> schema = new Schema<>().$ref("#/components/schemas/ErrorDetails");
        operation.getResponses().addApiResponse(code, new ApiResponse()
                .description(description)
                .content(new Content().addMediaType("application/json", new MediaType().schema(schema))));
    }
}
