package me.kall.keepcuriosinventory;

import com.google.common.collect.Lists;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mod(KeepCuriosInventory.MOD_ID)
public final class KeepCuriosInventory {
    public static final String MOD_ID = "keepcuriosinventory";
    public static final String MOD_NAME = "KeepCuriosInventory";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public KeepCuriosInventory(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, config);
    }

    public static final ForgeConfigSpec config;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> curiosBlacklist;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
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
