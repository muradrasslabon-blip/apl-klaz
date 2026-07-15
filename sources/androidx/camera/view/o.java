package androidx.camera.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    private static final /* synthetic */ o[] $VALUES;
    public static final o IDLE;
    public static final o STREAMING;

    static {
        o oVar = new o("IDLE", 0);
        IDLE = oVar;
        o oVar2 = new o("STREAMING", 1);
        STREAMING = oVar2;
        $VALUES = new o[]{oVar, oVar2};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}
