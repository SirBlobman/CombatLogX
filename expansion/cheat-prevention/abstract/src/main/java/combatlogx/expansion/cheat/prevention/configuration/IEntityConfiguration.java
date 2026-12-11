package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.permissions.Permission;

import com.github.sirblobman.api.configuration.IConfigurable;

public interface IEntityConfiguration extends IConfigurable {
    boolean isPreventInteraction();

    @Nullable Permission getBypassPermission();
}