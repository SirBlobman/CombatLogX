package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.permissions.Permission;

import com.github.sirblobman.api.configuration.IConfigurable;

public interface IChatConfiguration extends IConfigurable {
    boolean isDisableChat();

    @Nullable Permission getBypassPermission();
}