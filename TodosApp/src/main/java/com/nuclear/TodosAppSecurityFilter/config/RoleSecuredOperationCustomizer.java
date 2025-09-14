package com.nuclear.TodosAppSecurityFilter.config;

import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;

import java.lang.annotation.*;
import java.util.Arrays;
import java.util.List;

@Component
public class RoleSecuredOperationCustomizer implements OperationCustomizer {

    @Override
    public Operation customize(Operation operation, HandlerMethod handlerMethod) {
        RoleSecured annotation = handlerMethod.getMethodAnnotation(RoleSecured.class);
        if (annotation != null) {
            if (annotation.allowAnonymous()) {
                // Public API → no security required
                operation.setSecurity(List.of());
            } else {
                // Apply security schemes
                Arrays.stream(annotation.security())
                        .forEach(scheme -> operation.addSecurityItem(new SecurityRequirement().addList(scheme)));

                // Add roles info to description
                if (annotation.roles().length > 0) {
                    String roles = String.join(", ", annotation.roles());
                    operation.setDescription((operation.getDescription() == null ? "" : operation.getDescription() + "\n") + "**Required Roles:** " + roles);
                }
            }
        }

        return operation;
    }

    @Target({ElementType.METHOD, ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    public @interface RoleSecured {
        String[] roles() default {};

        boolean allowAnonymous() default false;

        String[] security() default {"bearerAuth", "formLogin"};
    }
}
