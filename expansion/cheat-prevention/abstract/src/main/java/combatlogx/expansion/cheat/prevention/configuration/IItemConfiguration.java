package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.permissions.Permission;

import com.github.sirblobman.api.configuration.IConfigurable;

public interface IItemConfiguration extends IConfigurable {
    boolean isPreventDrop();

    boolean isPreventPickup();

    boolean isPreventElytra();

    boolean isForcePreventElytra();

    boolean isPreventFireworks();

    boolean isElytraRetag();

    boolean isPreventTotem();

    boolean isPreventRiptide();

    boolean isRiptideRetag();

    @Nullable Permission getBypassPermission();
}