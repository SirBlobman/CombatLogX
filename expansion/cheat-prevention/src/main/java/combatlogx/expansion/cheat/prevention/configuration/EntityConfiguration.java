package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

public final class EntityConfiguration implements IEntityConfiguration {
    private boolean preventInteraction;
    private String bypassPermissionName;
    private transient Permission bypassPermission;

    public EntityConfiguration() {
        this.preventInteraction = false;
        this.bypassPermissionName = null;
        this.bypassPermission = null;
    }

    @Override
    public void load(ConfigurationSection config) {
        setPreventInteraction(config.getBoolean("prevent-interaction", false));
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

        String permissionDescription = "CombatLogX CheatPrevention entity interaction restrictions bypass.";
        this.bypassPermission = new Permission(permissionName, permissionDescription, PermissionDefault.FALSE);
        return this.bypassPermission;
    }

    @Override
    public boolean isPreventInteraction() {
        return this.preventInteraction;
    }

    public void setPreventInteraction(boolean value) {
        this.preventInteraction = value;
    }
}