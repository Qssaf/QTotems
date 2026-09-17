package dev.parrotstudios.qtotems.listener;

import dev.parrotstudios.qtotems.totem.QTotemRegistry;
import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class EventListener implements Listener {

    @EventHandler
    public void onPop(EntityResurrectEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (event.getHand() == null) return;
        QTotemRegistry.handlePop(player, player.getInventory().getItem(event.getHand()));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        QTotemRegistry.handleLeave(event.getPlayer());
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        QTotemRegistry.handleJoin(event.getPlayer());
    }

    @EventHandler
    public void onSlotChange(PlayerInventorySlotChangeEvent event) {
        if (event.getSlot() != 40) return;
        QTotemRegistry.handleEquip(event.getPlayer(), event.getNewItemStack());
    }
}
