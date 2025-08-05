package me.rabbittv.rabbitPlugin.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.rabbittv.rabbitPlugin.RabbitPlugin;
import me.rabbittv.rabbitPlugin.commands.giveitem.GiveItemCommand;

public class RootCommand {

    private RabbitPlugin plugin;
    JoinMessageCommand joinMessageCommand;
    SpeedCommand speedCommand = new SpeedCommand();
    GiveItemCommand giveItemCommand = new GiveItemCommand();
    public LiteralArgumentBuilder<CommandSourceStack> rabbit;

    public LiteralCommandNode<CommandSourceStack> rabbitBuilder;

    public RootCommand(RabbitPlugin plugin) {
        this.plugin = plugin;
        this.joinMessageCommand = new JoinMessageCommand(plugin);
        this.rabbit = Commands.literal("rabbit")
            .then(Commands.literal("reload"))
            .then(speedCommand.createSpeedCommand())
            .then(joinMessageCommand.createJoinMessageCommand())
            .then(giveItemCommand.giveitem);
        this.rabbitBuilder = rabbit.build();
    }
}
