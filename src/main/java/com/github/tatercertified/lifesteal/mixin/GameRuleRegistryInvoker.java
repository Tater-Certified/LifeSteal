package com.github.tatercertified.lifesteal.mixin;

import com.mojang.serialization.Codec;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRules;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.ToIntFunction;

@Mixin(GameRules.class)
public interface GameRuleRegistryInvoker {
    @Invoker("register")
    static <T> GameRule<@NotNull T> register(final String id, final GameRuleCategory category, final GameRuleType typeHint, final SerializableArgument.ContextFree<T> argumentType, final Codec<T> codec, final T defaultValue, final FeatureFlagSet requiredFeatures, final GameRules.VisitorCaller<T> visitorCaller, final ToIntFunction<T> commandResultFunction) {
        throw new AssertionError();
    }
}
