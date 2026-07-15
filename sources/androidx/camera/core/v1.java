package androidx.camera.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 {
    private static final /* synthetic */ v1[] $VALUES;
    public static final v1 ACTIVE;
    public static final v1 INACTIVE;

    static {
        v1 v1Var = new v1("ACTIVE", 0);
        ACTIVE = v1Var;
        v1 v1Var2 = new v1("INACTIVE", 1);
        INACTIVE = v1Var2;
        $VALUES = new v1[]{v1Var, v1Var2};
    }

    public static v1 valueOf(String str) {
        return (v1) Enum.valueOf(v1.class, str);
    }

    public static v1[] values() {
        return (v1[]) $VALUES.clone();
    }
}
