package config;

import org.aeonbits.owner.ConfigFactory;

public class PROPS {

    public static final AppConfig appConfig = ConfigFactory.create(AppConfig.class);
    public static final ApiConfig apiConfig = ConfigFactory.create(ApiConfig.class);

}
