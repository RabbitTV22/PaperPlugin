package me.rabbittv.rabbitPlugin.commands.giveitem;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;

public class GiveItemCommand {
    GiveOPSword giveOPSword = new GiveOPSword();

    public LiteralArgumentBuilder<CommandSourceStack> giveitem = Commands.literal("giveitem")
            .then(giveOPSword.createGiveOPSword());


//    private static int giveitem(CommandContext<CommandSourceStack> ctx) {
//        CommandSender sender = ctx.getSource().getSender();
//        if (sender.hasPermission("rabbit.giveitem")) {
//            sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>You need to provide the item to give"));
//            return Command.SINGLE_SUCCESS;
//        }
//        return Command.SINGLE_SUCCESS;
//    }
}
