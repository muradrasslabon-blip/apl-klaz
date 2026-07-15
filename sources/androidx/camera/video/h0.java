package androidx.camera.video;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    private static final /* synthetic */ h0[] $VALUES;
    public static final h0 ACTIVE_NON_STREAMING;
    public static final h0 ACTIVE_STREAMING;
    public static final h0 INACTIVE;

    static {
        h0 h0Var = new h0("ACTIVE_STREAMING", 0);
        ACTIVE_STREAMING = h0Var;
        h0 h0Var2 = new h0("ACTIVE_NON_STREAMING", 1);
        ACTIVE_NON_STREAMING = h0Var2;
        h0 h0Var3 = new h0("INACTIVE", 2);
        INACTIVE = h0Var3;
        $VALUES = new h0[]{h0Var, h0Var2, h0Var3};
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) $VALUES.clone();
    }
}
