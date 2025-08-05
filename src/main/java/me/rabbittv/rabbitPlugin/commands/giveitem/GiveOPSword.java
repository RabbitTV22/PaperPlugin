package me.rabbittv.rabbitPlugin.commands.giveitem;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GiveOPSword {


    LiteralArgumentBuilder<CommandSourceStack> createGiveOPSword(){
        return Commands.literal("opsword")
                .requires(sender -> sender.getSender().hasPermission("rabbit.command.opsword"))
                .then(Commands.argument("amount", IntegerArgumentType.integer(1)))
                .executes(this::OPsword);
    }

     private int OPsword(CommandContext<CommandSourceStack> ctx) {
        //AttributeModifier.Operation.ADD_NUMBER.equals(43);

        CommandSender sender = ctx.getSource().getSender();
        int amount = IntegerArgumentType.getInteger(ctx, "amount");
        if (sender instanceof Player p) {
            ItemStack item = new ItemStack(Material.GOLDEN_SWORD);
            ItemMeta meta = item.getItemMeta();
            meta.displayName(MiniMessage.miniMessage().deserialize("<pride:bi><i>OP Sword"));
            meta.addEnchant(Enchantment.SHARPNESS, 7, false);
            //meta.addAttributeModifier(Attribute.MAX_HEALTH, new AttributeModifier());
            meta.setRarity(ItemRarity.RARE);
            meta.setUnbreakable(true);
            item.setItemMeta(meta);
            for (int i = 1; i <= amount; i++) {
                p.getInventory().addItem(item);
            }


        }

        return Command.SINGLE_SUCCESS;
    }

}
