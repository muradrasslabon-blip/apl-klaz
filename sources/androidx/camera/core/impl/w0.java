package androidx.camera.core.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {
    private static final /* synthetic */ w0[] $VALUES;
    public static final w0 ALWAYS_OVERRIDE;
    public static final w0 HIGH_PRIORITY_REQUIRED;
    public static final w0 OPTIONAL;
    public static final w0 REQUIRED;

    static {
        w0 w0Var = new w0("ALWAYS_OVERRIDE", 0);
        ALWAYS_OVERRIDE = w0Var;
        w0 w0Var2 = new w0("HIGH_PRIORITY_REQUIRED", 1);
        HIGH_PRIORITY_REQUIRED = w0Var2;
        w0 w0Var3 = new w0("REQUIRED", 2);
        REQUIRED = w0Var3;
        w0 w0Var4 = new w0("OPTIONAL", 3);
        OPTIONAL = w0Var4;
        $VALUES = new w0[]{w0Var, w0Var2, w0Var3, w0Var4};
    }

    public static w0 valueOf(String str) {
        return (w0) Enum.valueOf(w0.class, str);
    }

    public static w0[] values() {
        return (w0[]) $VALUES.clone();
    }
}
