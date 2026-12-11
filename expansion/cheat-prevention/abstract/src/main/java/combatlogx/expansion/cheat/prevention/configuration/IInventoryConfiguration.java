package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import org.bukkit.event.inventory.InventoryType;
import org.bukkit.permissions.Permission;

import com.github.sirblobman.api.configuration.IConfigurable;

public interface IInventoryConfiguration extends IConfigurable {
    boolean isClose();

    boolean isCloseOnRetag();

    boolean isPreventOpening();

    boolean isNoMessage(@NotNull InventoryType type);

    @Nullable Permission getBypassPermission();
}