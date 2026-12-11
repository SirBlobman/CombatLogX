package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.permissions.Permission;

import com.github.sirblobman.api.configuration.IConfigurable;

public interface IFlightConfiguration extends IConfigurable {
    boolean isPreventFlying();

    boolean isPreventFallDamage();

    boolean isForceDisableFlight();

    boolean isFlightRetag();

    @Nullable Permission getBypassPermission();
}