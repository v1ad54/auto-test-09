package config;

import org.aeonbits.owner.Config;

@Config.Sources("system:env")
public interface ApiConfig extends Config {

    @Key("URL")
    String url();

}
