package io.github.anjoismysign.blobmenu.listener;

import io.github.anjoismysign.blobmenu.BlobMenu;
import io.github.anjoismysign.blobmenu.configuration.MenuConfiguration;
import io.github.anjoismysign.blobmenu.entity.PlayerHandler;
import net.milkbowl.vault.profile.ProfileLoadEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ProfileMenuListener implements Listener {
    @EventHandler
    public void onLoad(ProfileLoadEvent event){
        Player player = event.getPlayer();
        Bukkit.getScheduler().runTaskLater(BlobMenu.getInstance(), ()->{
            if (!player.isConnected()){
                return;
            }
            new PlayerHandler(player).load();
        }, MenuConfiguration.getInstance().getLoadDelay());
    }
}
