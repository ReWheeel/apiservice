package com.rewheel.apiservice.common;


import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiConstant {

    //* This is a constant class, so we should not have a public constructor
    //*  Base path for the API
    @SuppressWarnings("java:S1075")
    public static final String API_BASE_PATH = "api/v1";

    //*  Base path for users
    public static final String USER_BASE_PATH = API_BASE_PATH + "/users";

    //* Base path for authentication
    public static final String AUTH_BASE_PATH = API_BASE_PATH + "/auth";

    //* Base path for friendships
    public static final String FRIENDSHIP_BASE_PATH = API_BASE_PATH + "/friendships";

    //* Base path for routes
    public static final String ROUTE_BASE_PATH = API_BASE_PATH + "/routes";

    //* Base path for businesses
    public static final String BUSINESS_BASE_PATH = API_BASE_PATH + "/businesses";

    //* Base path for rewards
    public static final String REWARD_BASE_PATH = API_BASE_PATH + "/rewards";

    //* Base path for suscriptions
    public static final String SUSCRIPTION_BASE_PATH = API_BASE_PATH + "/suscriptions";

    //* Base path for transactions
    public static final String TRANSACTION_BASE_PATH = API_BASE_PATH + "/transactions";

    //* Base path for events
    public static final String EVENT_BASE_PATH = API_BASE_PATH + "/events";

    //* Base path for images
    public static final String IMAGE_BASE_PATH = API_BASE_PATH + "/images";

    //* Base path for user_events
    public static final String USER_EVENT_BASE_PATH = API_BASE_PATH + "/user-events";
}
