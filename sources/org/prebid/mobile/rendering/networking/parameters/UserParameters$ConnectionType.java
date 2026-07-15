package org.prebid.mobile.rendering.networking.parameters;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class UserParameters$ConnectionType {
    private static final /* synthetic */ UserParameters$ConnectionType[] $VALUES;
    public static final UserParameters$ConnectionType CELL;
    public static final UserParameters$ConnectionType OFFLINE;
    public static final UserParameters$ConnectionType WIFI;

    static {
        UserParameters$ConnectionType userParameters$ConnectionType = new UserParameters$ConnectionType("OFFLINE", 0);
        OFFLINE = userParameters$ConnectionType;
        UserParameters$ConnectionType userParameters$ConnectionType2 = new UserParameters$ConnectionType("WIFI", 1);
        WIFI = userParameters$ConnectionType2;
        UserParameters$ConnectionType userParameters$ConnectionType3 = new UserParameters$ConnectionType("CELL", 2);
        CELL = userParameters$ConnectionType3;
        $VALUES = new UserParameters$ConnectionType[]{userParameters$ConnectionType, userParameters$ConnectionType2, userParameters$ConnectionType3};
    }

    public static UserParameters$ConnectionType valueOf(String str) {
        return (UserParameters$ConnectionType) Enum.valueOf(UserParameters$ConnectionType.class, str);
    }

    public static UserParameters$ConnectionType[] values() {
        return (UserParameters$ConnectionType[]) $VALUES.clone();
    }
}
