package me.rabbittv.rabbitPlugin.Listeners;


import me.rabbittv.rabbitPlugin.RabbitPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    RabbitPlugin plugin;

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        String stringmessage = plugin.getConfig().getString("messages.joinmessage");
        stringmessage = stringmessage.replace("%player%", p.displayName().toString());
        Component joinmessage = MiniMessage.miniMessage().deserialize(stringmessage);
        e.joinMessage(joinmessage);

    }
}
