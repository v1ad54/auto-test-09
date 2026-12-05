package config;

import org.aeonbits.owner.Config;

@Config.Sources("system:env")
public interface LectureApiConfig extends Config {

    @Key("URL")
    String url();

}
