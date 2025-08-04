package me.kall.keepcuriosinventory;

import com.google.common.collect.Lists;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mod(KeepCuriosInventory.MOD_ID)
public final class KeepCuriosInventory {
    public static final String MOD_ID = "keepcuriosinventory";
    public static final String MOD_NAME = "KeepCuriosInventory";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public KeepCuriosInventory(IEventBus modEventBus, Dist dist, @NotNull ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, config);
    }

    public static final ModConfigSpec config;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> curiosBlacklist;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("KeepCuriosInventory");
        curiosBlacklist = builder.comment("Items here will always drop.").defineList("curiosBlacklist", Lists.newArrayList(), o -> o instanceof String);
        builder.pop();
        config = builder.build();
    }

    public static Set<ResourceLocation> BLACKLIST = null;

    public static boolean isBlacklisted(@Nullable ResourceLocation id) {
        if (id == null) return false;
        if (BLACKLIST == null) BLACKLIST = curiosBlacklist.get().stream().map(ResourceLocation::parse).collect(Collectors.toSet());
        return BLACKLIST.contains(id);
    }
}
