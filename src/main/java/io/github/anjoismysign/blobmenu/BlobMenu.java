package io.github.anjoismysign.blobmenu;

import io.github.anjoismysign.bloblib.manager.BlobPlugin;
import io.github.anjoismysign.blobmenu.command.BlobMenuCommand;
import io.github.anjoismysign.blobmenu.configuration.MenuConfiguration;
import io.github.anjoismysign.blobmenu.director.MenuManagerDirector;
import io.github.anjoismysign.blobmenu.entity.PlayerMenu;
import io.github.anjoismysign.blobmenu.listener.MenuListener;
import io.github.anjoismysign.blobmenu.listener.NonProfileMenuListener;
import io.github.anjoismysign.blobmenu.listener.ProfileMenuListener;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;

import java.util.Map;
import java.util.WeakHashMap;

public final class BlobMenu extends BlobPlugin implements Listener{
    private static BlobMenu instance;

    public static BlobMenu getInstance(){
        return instance;
    }

    private final Map<Player, PlayerMenu> menus = new WeakHashMap<>();

    private MenuManagerDirector director;

    @Override
    public void onEnable() {
        instance = this;
        director = new MenuManagerDirector(this);
        BlobMenuCommand.INSTANCE.load();
        PluginManager pluginManager = Bukkit.getPluginManager();
        pluginManager.registerEvents(new MenuListener(), this);
        if (MenuConfiguration.getInstance().isUseProfileAPI()) {
            pluginManager.registerEvents(new ProfileMenuListener(), this);
        } else {
            pluginManager.registerEvents(new NonProfileMenuListener(), this);
        }
    }

    public MenuManagerDirector getManagerDirector() {
        return director;
    }

    public Map<Player, PlayerMenu> getMenus() {
        return Map.copyOf(menus);
    }

    public void add(Player player, PlayerMenu menu){
        menus.put(player, menu);
    }

}
