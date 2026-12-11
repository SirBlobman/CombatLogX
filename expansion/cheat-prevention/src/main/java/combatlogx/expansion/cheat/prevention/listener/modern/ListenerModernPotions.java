package combatlogx.expansion.cheat.prevention.listener.modern;

import java.util.Collection;

import org.jetbrains.annotations.NotNull;

import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent.Action;
import org.bukkit.permissions.Permission;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import com.github.sirblobman.combatlogx.api.event.PlayerTagEvent;

import combatlogx.expansion.cheat.prevention.ICheatPreventionExpansion;
import combatlogx.expansion.cheat.prevention.configuration.IPotionConfiguration;
import combatlogx.expansion.cheat.prevention.listener.CheatPreventionListener;

public final class ListenerModernPotions extends CheatPreventionListener {
    public ListenerModernPotions(@NotNull ICheatPreventionExpansion expansion) {
        super(expansion);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTag(PlayerTagEvent e) {
        Player player = e.getPlayer();
        if (hasBypassPermission(player)) {
            return;
        }

        Collection<PotionEffect> activePotionEffectCollection = player.getActivePotionEffects();
        for (PotionEffect potionEffect : activePotionEffectCollection) {
            PotionEffectType potionEffectType = potionEffect.getType();
            if (isBlocked(potionEffectType)) {
                player.removePotionEffect(potionEffectType);
            }
        }
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onAddEffect(EntityPotionEffectEvent e) {
        Action action = e.getAction();
        if (action != Action.ADDED && action != Action.CHANGED) {
            return;
        }

        Entity entity = e.getEntity();
        if (entity.getType() != EntityType.PLAYER) {
            return;
        }

        Player player = (Player) entity;
        if (!isInCombat(player) || hasBypassPermission(player)) {
            return;
        }

        PotionEffect newEffect = e.getNewEffect();
        if (newEffect == null) {
            return;
        }

        PotionEffectType potionEffectType = newEffect.getType();
        if (isBlocked(potionEffectType)) {
            e.setCancelled(true);
        }
    }

    private @NotNull IPotionConfiguration getPotionConfiguration() {
        ICheatPreventionExpansion expansion = getCheatPrevention();
        return expansion.getPotionConfiguration();
    }

    private boolean hasBypassPermission(@NotNull Player player) {
        IPotionConfiguration potionConfiguration = getPotionConfiguration();
        Permission bypassPermission = potionConfiguration.getBypassPermission();
        return (bypassPermission != null && player.hasPermission(bypassPermission));
    }

    private boolean isBlocked(@NotNull PotionEffectType effectType) {
        IPotionConfiguration potionConfiguration = getPotionConfiguration();
        return potionConfiguration.isBlocked(effectType);
    }
}