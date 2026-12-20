package dev.lynxplay.ktp.testplugin;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.papermc.paper.datacomponent.DataComponentType;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.TypedKey;
import io.papermc.paper.registry.event.RegistryEvents;
import net.kyori.adventure.key.Key;

public class TestBootstrap implements PluginBootstrap {

    private static Codec<TestData> TEST_DATA_CODEC = RecordCodecBuilder.create(i -> i.group(
        Codec.STRING.fieldOf("string").forGetter(TestData::string),
        Codec.INT.fieldOf("integer").forGetter(TestData::integer)
    ).apply(i, TestData::new));

    private static final TypedKey<DataComponentType> TEST_DATA = TypedKey.create(
        RegistryKey.DATA_COMPONENT_TYPE,
        Key.key("ktp:test_data")
    );

    @Override
    public void bootstrap(BootstrapContext context) {
        context.getLifecycleManager().registerEventHandler(RegistryEvents.compose(RegistryKey.DATA_COMPONENT_TYPE).newHandler(e -> {
            e.registry().registerWith(
                TEST_DATA,
                b -> b.empty().codec(TEST_DATA_CODEC)
            );
        }));
    }

}
