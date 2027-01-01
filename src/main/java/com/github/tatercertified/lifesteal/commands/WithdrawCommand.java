package com.github.tatercertified.lifesteal.commands;

import com.github.tatercertified.lifesteal.gamerules.LifeStealGamerules;
import com.github.tatercertified.lifesteal.gamerules.WithdrawMethod;
import com.github.tatercertified.lifesteal.utils.LifeStealText;
import com.github.tatercertified.lifesteal.utils.PlayerUtils;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.gamerules.GameRules;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public final class WithdrawCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((
                dispatcher,
                _,
                _) -> dispatcher.register(literal("withdraw")
                .then(argument("hearts", IntegerArgument.integer(1))
                        .executes(WithdrawCommand::withdraw))));
    }

    private static int withdraw(CommandContext<CommandSourceStack> context) {
        if (!context.getSource().isPlayer()) {
            return 0;
        }
        final CommandSourceStack source = context.getSource();
        final GameRules gameRules = source.getLevel().getGameRules();

        if (source.isPlayer() && gameRules.get(LifeStealGamerules.WITHDRAW_METHOD) == WithdrawMethod.COMMAND) {
            ServerPlayer player = source.getPlayer();
            PlayerUtils.handleWithdraw(player, IntegerArgument.getInteger(context, "hearts"), true);
            return 1;
        } else {
            source.sendFailure(LifeStealText.WITHDRAW_COMMAND_DISABLED);
            return 0;
        }
    }
}
