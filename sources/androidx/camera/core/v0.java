package androidx.camera.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {
    private static final /* synthetic */ v0[] $VALUES;
    public static final v0 ERROR_CONVERSION;
    public static final v0 SUCCESS;
    public static final v0 UNKNOWN;

    static {
        v0 v0Var = new v0("UNKNOWN", 0);
        UNKNOWN = v0Var;
        v0 v0Var2 = new v0("SUCCESS", 1);
        SUCCESS = v0Var2;
        v0 v0Var3 = new v0("ERROR_CONVERSION", 2);
        ERROR_CONVERSION = v0Var3;
        $VALUES = new v0[]{v0Var, v0Var2, v0Var3};
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) $VALUES.clone();
    }
}
