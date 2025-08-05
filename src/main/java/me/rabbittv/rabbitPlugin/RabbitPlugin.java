package me.rabbittv.rabbitPlugin;


import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import me.rabbittv.rabbitPlugin.Listeners.PlayerJoinListener;
import me.rabbittv.rabbitPlugin.commands.RootCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class RabbitPlugin extends JavaPlugin {

    RootCommand commandroot = new RootCommand(this);
    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(), this);
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands ->{
            commands.registrar().register(commandroot.rabbitBuilder);
        });
    }


}
