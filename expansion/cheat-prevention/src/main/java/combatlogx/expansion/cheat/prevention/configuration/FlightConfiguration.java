package combatlogx.expansion.cheat.prevention.configuration;

import org.jetbrains.annotations.Nullable;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

public final class FlightConfiguration implements IFlightConfiguration {
    private boolean preventFlying;
    private boolean preventFallDamage;
    private boolean forceDisableFlight;
    private boolean flightRetag;
    private String bypassPermissionName;
    private transient Permission bypassPermission;

    public FlightConfiguration() {
        this.preventFlying = true;
        this.preventFallDamage = true;
        this.forceDisableFlight = false;
        this.flightRetag = false;
        this.bypassPermissionName = null;
        this.bypassPermission = null;
    }

    @Override
    public void load(ConfigurationSection config) {
        setPreventFlying(config.getBoolean("prevent-flying", true));
        setPreventFallDamage(config.getBoolean("prevent-fall-damahe", true));
        setForceDisableFlight(config.getBoolean("force-disable-flight", false));
        setFlightRetag(config.getBoolean("flight-retag", false));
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

        String permissionDescription = "CombatLogX CheatPrevention flight restrictions bypass.";
        this.bypassPermission = new Permission(permissionName, permissionDescription, PermissionDefault.FALSE);
        return this.bypassPermission;
    }

    @Override
    public boolean isPreventFlying() {
        return this.preventFlying;
    }

    public void setPreventFlying(boolean preventFlying) {
        this.preventFlying = preventFlying;
    }

    @Override
    public boolean isPreventFallDamage() {
        return this.preventFallDamage;
    }

    public void setPreventFallDamage(boolean preventFallDamage) {
        this.preventFallDamage = preventFallDamage;
    }

    @Override
    public boolean isForceDisableFlight() {
        return this.forceDisableFlight;
    }

    public void setForceDisableFlight(boolean forceDisableFlight) {
        this.forceDisableFlight = forceDisableFlight;
    }

    @Override
    public boolean isFlightRetag() {
        return this.flightRetag;
    }

    public void setFlightRetag(boolean flightRetag) {
        this.flightRetag = flightRetag;
    }
}