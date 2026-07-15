package androidx.camera.video;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    private static final /* synthetic */ g0[] $VALUES;
    public static final g0 INITIALIZING;
    public static final g0 NOT_INITIALIZED;
    public static final g0 PENDING_RELEASE;
    public static final g0 READY;
    public static final g0 RELEASED;

    static {
        g0 g0Var = new g0("NOT_INITIALIZED", 0);
        NOT_INITIALIZED = g0Var;
        g0 g0Var2 = new g0("INITIALIZING", 1);
        INITIALIZING = g0Var2;
        g0 g0Var3 = new g0("PENDING_RELEASE", 2);
        PENDING_RELEASE = g0Var3;
        g0 g0Var4 = new g0("READY", 3);
        READY = g0Var4;
        g0 g0Var5 = new g0("RELEASED", 4);
        RELEASED = g0Var5;
        $VALUES = new g0[]{g0Var, g0Var2, g0Var3, g0Var4, g0Var5};
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }
}
