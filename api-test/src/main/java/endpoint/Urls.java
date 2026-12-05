package endpoint;

import config.ApiProperties;

public class Urls {
//    public static final String LIST = "/list";
//    public static final String ADD = "/add";
//    public static final String DELETE = "/{id}";
//    public static final String GET = "/{id}";
//    public static final String PATCH = "/{id}";

    public static final String LIST = ApiProperties.apiConfig.endpointList();
    public static final String ADD = ApiProperties.apiConfig.endpointAdd();
    public static final String DELETE = ApiProperties.apiConfig.endpointDelete();
    public static final String GET = ApiProperties.apiConfig.endpointGet();
    public static final String PATCH = ApiProperties.apiConfig.endpointPatch();


}
