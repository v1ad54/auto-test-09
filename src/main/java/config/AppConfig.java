package config;

import org.aeonbits.owner.Accessible;
import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources("classpath:app-config.properties")
public interface AppConfig extends Config, Accessible {

    @Key("URL")
    String url();

    @Key("LOGIN")
    String login();

    @Key("PASSWORD")
    String password();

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

    @Key("ToastDisappears")
    int toastDisappears();

    @Key("SelenideTimeout")
    int selenideTimeout();
}
