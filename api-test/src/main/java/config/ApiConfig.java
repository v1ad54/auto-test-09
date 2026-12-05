package config;

import org.aeonbits.owner.Accessible;
import org.aeonbits.owner.Config;


@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources("classpath:api-config.properties")
public interface ApiConfig extends Config, Accessible {

    @Key("URL")
    String url();

    @Key("LOGIN")
    String login();

    @Key("PASSWORD")
    String password();

    @Key("endpoint.list")
    String endpointList();

    @Key("endpoint.add")
    String endpointAdd();

    @Key("endpoint.delete")
    String endpointDelete();

    @Key("endpoint.get")
    String endpointGet();

    @Key("endpoint.patch")
    String endpointPatch();

    @Key("PrefGoodsName")
    String prefGoodsName();

    @Key("PrefChangeGoodsName")
    String prefChangeGoodsName();

    @Key("GoodsRandomMinNum")
    int goodsRandomMinNum();

    @Key("GoodsRandomMaxNum")
    int goodsRandomMaxNum();

    @Key("GoodsRandomMinPrice")
    int goodsRandomMinPrice();

    @Key("GoodsRandomMaxPrice")
    int goodsRandomMaxPrice();

    @Key("log.mode")
    @DefaultValue("ALL")
    LogMode logMode();
}
