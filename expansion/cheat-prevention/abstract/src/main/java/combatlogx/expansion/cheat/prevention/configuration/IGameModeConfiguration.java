package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.GameMode;
import org.bukkit.permissions.Permission;

import com.github.sirblobman.api.configuration.IConfigurable;

public interface IGameModeConfiguration extends IConfigurable {
    boolean isPreventSwitching();

    boolean isUntagOnSwitch();

    boolean isForceSwitch();

    GameMode getForceMode();

    @Nullable Permission getBypassPermission();
}