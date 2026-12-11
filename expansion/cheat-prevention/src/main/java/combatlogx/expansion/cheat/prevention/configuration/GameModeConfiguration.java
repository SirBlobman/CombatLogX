package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import org.bukkit.GameMode;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import static com.github.sirblobman.api.utility.ConfigurationHelper.parseEnum;

public final class GameModeConfiguration implements IGameModeConfiguration {
    private boolean preventSwitching;
    private boolean untagOnSwitch;
    private boolean forceSwitch;
    private GameMode forceMode;
    private String bypassPermissionName;
    private transient Permission bypassPermission;

    public GameModeConfiguration() {
        this.preventSwitching = true;
        this.untagOnSwitch = false;
        this.forceSwitch = false;
        this.forceMode = GameMode.SURVIVAL;
        this.bypassPermissionName = null;
        this.bypassPermission = null;
    }

    @Override
    public void load(ConfigurationSection config) {
        setPreventSwitching(config.getBoolean("prevent-switching", true));
        setUntagOnSwitch(config.getBoolean("untag-on-switch", false));
        setForceSwitch(config.getBoolean("force-switch", false));

        String forceModeName = config.getString("force-mode", "SURVIVAL");
        setForceMode(parseEnum(GameMode.class, forceModeName, GameMode.SURVIVAL));
        setBypassPermissionName(config.getString("bypass-permission"));
    }

    public @Nullable String getBypassPermissionName() {
        return this.bypassPermissionName;
    }

    public void setBypassPermissionName(@Nullable String permissionName) {
        this.bypassPermissionName = permissionName;
        this.bypassPermission = null;
    }

    @Override
    public @Nullable Permission getBypassPermission() {
        if (this.bypassPermission != null) {
            return this.bypassPermission;
        }

        String permissionName = getBypassPermissionName();
        if (permissionName == null || permissionName.isEmpty()) {
            return null;
        }

        String permissionDescription = "CombatLogX CheatPrevention game-mode restrictions bypass.";
        this.bypassPermission = new Permission(permissionName, permissionDescription, PermissionDefault.FALSE);
        return this.bypassPermission;
    }

    @Override
    public boolean isPreventSwitching() {
        return this.preventSwitching;
    }

    public void setPreventSwitching(boolean preventSwitching) {
        this.preventSwitching = preventSwitching;
    }

    @Override
    public boolean isUntagOnSwitch() {
        return this.untagOnSwitch;
    }

    public void setUntagOnSwitch(boolean untagOnSwitch) {
        this.untagOnSwitch = untagOnSwitch;
    }

    @Override
    public boolean isForceSwitch() {
        return this.forceSwitch;
    }

    public void setForceSwitch(boolean forceSwitch) {
        this.forceSwitch = forceSwitch;
    }

    @Override
    public @NotNull GameMode getForceMode() {
        return this.forceMode;
    }

    public void setForceMode(@NotNull GameMode forceMode) {
        this.forceMode = forceMode;
    }
}