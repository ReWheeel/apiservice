package com.rewheel.apiservice.config;

/** Expressions for {@code @PreAuthorize}. The principal is always the User entity. */
public final class Access {

    public static final String ADMIN = "hasRole('ADMIN')";
    public static final String SELF = ADMIN + " or #uuid == principal.uuid";
    public static final String SELF_USER = ADMIN + " or #userUuid == principal.uuid";
    public static final String SELF_FROM = "#userFrom == principal.uuid";
    public static final String ROUTE_OWNER =
            ADMIN + " or @routeRepository.existsByUuidAndUserUuid(#uuid, principal.uuid)";

    private Access() {
    }
}
