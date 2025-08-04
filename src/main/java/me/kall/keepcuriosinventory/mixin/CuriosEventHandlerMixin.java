package me.kall.keepcuriosinventory.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import me.kall.keepcuriosinventory.KeepCuriosInventory;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import top.theillusivec4.curios.common.event.CuriosEventHandler;

@Mixin(CuriosEventHandler.class)
public abstract class CuriosEventHandlerMixin {
    @Redirect(method = "lambda$playerDrops$12", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/GameRules;getBoolean(Lnet/minecraft/world/level/GameRules$Key;)Z", remap = true), remap = false)
    private static boolean onDrop(GameRules instance, GameRules.Key<GameRules.BooleanValue> key) {
        return true;
    }

    @ModifyVariable(method = "handleDrops", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"), ordinal = 1, argsOnly = true)
    private static boolean blacklist(boolean keepInventory, @Local(ordinal = 0) ItemStack stack) {
        return !KeepCuriosInventory.isBlacklisted(BuiltInRegistries.ITEM.getKey(stack.getItem()));
    }
}
