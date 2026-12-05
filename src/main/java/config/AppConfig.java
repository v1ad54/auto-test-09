package config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources("classpath:app-config.properties")
public interface AppConfig extends Config {
    @Key("URL")
    String url();
}
