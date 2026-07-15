package androidx.camera.core.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {
    private static final /* synthetic */ v2[] $VALUES;
    public static final v2 REALTIME;
    public static final v2 UPTIME;

    static {
        v2 v2Var = new v2("UPTIME", 0);
        UPTIME = v2Var;
        v2 v2Var2 = new v2("REALTIME", 1);
        REALTIME = v2Var2;
        $VALUES = new v2[]{v2Var, v2Var2};
    }

    public static v2 valueOf(String str) {
        return (v2) Enum.valueOf(v2.class, str);
    }

    public static v2[] values() {
        return (v2[]) $VALUES.clone();
    }
}
