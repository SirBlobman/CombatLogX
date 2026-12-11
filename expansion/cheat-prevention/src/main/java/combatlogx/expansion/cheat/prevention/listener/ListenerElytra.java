package combatlogx.expansion.cheat.prevention.listener;

import org.jetbrains.annotations.NotNull;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.permissions.Permission;
import org.bukkit.projectiles.ProjectileSource;

import com.github.sirblobman.combatlogx.api.event.PlayerTagEvent;

import combatlogx.expansion.cheat.prevention.ICheatPreventionExpansion;
import combatlogx.expansion.cheat.prevention.configuration.IItemConfiguration;

public final class ListenerElytra extends CheatPreventionListener {
    public ListenerElytra(@NotNull ICheatPreventionExpansion expansion) {
        super(expansion);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTag(PlayerTagEvent e) {
        Player player = e.getPlayer();
        if (player.isGliding() && isForcePreventElytra() && hasBypassPermission(player)) {
            player.setGliding(false);
            sendMessage(player, "expansion.cheat-prevention.elytra.force-disabled");
        }
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onToggle(EntityToggleGlideEvent e) {
        if (!e.isGliding()) {
            return;
        }

        Entity entity = e.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }

        Player player = (Player) entity;
        if (isInCombat(player) && isPreventElytra() && hasBypassPermission(player)) {
            e.setCancelled(true);
            sendMessage(player, "expansion.cheat-prevention.elytra.no-gliding");
        }
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onLaunch(ProjectileLaunchEvent e) {
        if (!isPreventFireworks()) {
            return;
        }

        Projectile projectile = e.getEntity();
        if (projectile instanceof Firework) {
            Firework firework = (Firework) projectile;
            ProjectileSource shooter = firework.getShooter();
            if (shooter instanceof Player) {
                Player player = (Player) shooter;
                if (isInCombat(player) && hasBypassPermission(player)) {
                    e.setCancelled(true);
                    sendMessage(player, "expansion.cheat-prevention.elytra.no-fireworks");
                }
            }
        }
    }

    private @NotNull IItemConfiguration getItemConfiguration() {
        ICheatPreventionExpansion expansion = getCheatPrevention();
        return expansion.getItemConfiguration();
    }

    private boolean hasBypassPermission(@NotNull Player player) {
        IItemConfiguration itemConfiguration = getItemConfiguration();
        Permission bypassPermission = itemConfiguration.getBypassPermission();
        return (bypassPermission == null || !player.hasPermission(bypassPermission));
    }

    private boolean isPreventElytra() {
        return getItemConfiguration().isPreventElytra();
    }

    private boolean isForcePreventElytra() {
        return getItemConfiguration().isForcePreventElytra();
    }

    private boolean isPreventFireworks() {
        return getItemConfiguration().isPreventFireworks();
    }
}