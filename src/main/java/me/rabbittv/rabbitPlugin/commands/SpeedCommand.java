package me.rabbittv.rabbitPlugin.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class SpeedCommand {

    public LiteralArgumentBuilder<CommandSourceStack> createSpeedCommand() {
        return  Commands.literal("speed")
                .requires(sender -> sender.getSender().hasPermission("rabbit.command.speedcommand"))
                .then(Commands.argument("speed", FloatArgumentType.floatArg(0))
                        .executes(this::SpeedCommandLogic));
    }
    public int SpeedCommandLogic(CommandContext<CommandSourceStack> ctx) {
        float speed = FloatArgumentType.getFloat(ctx, "speed");
        CommandSender sender = ctx.getSource().getSender();
        Entity executor = ctx.getSource().getExecutor();

        if (!(executor instanceof Player p)) {
            sender.sendMessage("Has to be a player");
            return Command.SINGLE_SUCCESS;
        }
        p.setFlying(true);
        p.setAllowFlight(true);
        p.setFlySpeed(speed);
        if (sender == executor) {
            p.sendMessage("You are now flying");
            return Command.SINGLE_SUCCESS;
        }
        sender.sendMessage("You made " + p.displayName() + " fly with speed of " + speed);
        return Command.SINGLE_SUCCESS;

    }
}
