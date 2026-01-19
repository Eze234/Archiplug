package xyz.eze.examples;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;

/*
* @plugins/xyz.ezezzz/Archiplug.json
* commands: bool
* listeners: bool
* errortxt: string
* @github https://github.com/Eze234/Archiplug
* */

public class ExampleConfig {
    public static final BuilderCodec<ExampleConfig> CODEC = BuilderCodec
            .builder(ExampleConfig.class, ExampleConfig::new)
            .append(new KeyedCodec<String>("Errortxt", Codec.STRING),
                    (config, value, exinfotraInfo) -> config.errortxt = value,
                    (config, info) -> config.errortxt)
            .add()
            .append(new KeyedCodec<Boolean>("Commands", Codec.BOOLEAN),
                    (config, value, info) -> config.commands = value,
                    (config, info) -> config.commands)
            .add()
            .append(new KeyedCodec<Boolean>("Listeners", Codec.BOOLEAN),
                    (config, value, info) -> config.listeners = value,
                    (config, info) -> config.listeners)
            .add()
            .build();

    /* Configuration */
    private String errortxt = "{user} Esa acción no esta permitida amiguito :(";
    private boolean commands = true;
    private boolean listeners = true;

    public ExampleConfig() {
    }
    public String getErrortxt() {
        return errortxt;
    }

    public boolean getCommands() {
        return commands;
    }

    public boolean getListeners() {
        return listeners;
    }
}
