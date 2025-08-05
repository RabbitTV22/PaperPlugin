package me.rabbittv.rabbitPlugin.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.rabbittv.rabbitPlugin.RabbitPlugin;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;

public class JoinMessageCommand {

    private final RabbitPlugin plugin;

    public JoinMessageCommand(RabbitPlugin plugin) {
        this.plugin = plugin;
    }

    public LiteralArgumentBuilder<CommandSourceStack> createJoinMessageCommand() {
        return Commands.literal("joinmessage")
                .requires(sender -> sender.getSender().hasPermission("rabbit.command.joinmessage"))
                .then(Commands.argument("join message", StringArgumentType.greedyString())
                        .executes(this::JoinMessageCommandLogic));
    }

    private int JoinMessageCommandLogic(CommandContext<CommandSourceStack> ctx) {
        String joinMessage = StringArgumentType.getString(ctx, "join message");
        CommandSender sender = ctx.getSource().getSender();
        sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Join message has been set successfully!"));
        this.plugin.getConfig().set("messages.join-message", joinMessage);
        this.plugin.saveConfig();
        return Command.SINGLE_SUCCESS;
    }
}
