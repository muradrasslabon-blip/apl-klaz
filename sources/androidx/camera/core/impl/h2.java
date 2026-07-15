package androidx.camera.core.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h2 {
    private static final /* synthetic */ h2[] $VALUES;
    public static final h2 SESSION_ERROR_SURFACE_NEEDS_RESET;
    public static final h2 SESSION_ERROR_UNKNOWN;

    static {
        h2 h2Var = new h2("SESSION_ERROR_SURFACE_NEEDS_RESET", 0);
        SESSION_ERROR_SURFACE_NEEDS_RESET = h2Var;
        h2 h2Var2 = new h2("SESSION_ERROR_UNKNOWN", 1);
        SESSION_ERROR_UNKNOWN = h2Var2;
        $VALUES = new h2[]{h2Var, h2Var2};
    }

    public static h2 valueOf(String str) {
        return (h2) Enum.valueOf(h2.class, str);
    }

    public static h2[] values() {
        return (h2[]) $VALUES.clone();
    }
}
