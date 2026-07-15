package androidx.camera.video;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r DISABLED;
    public static final r ENABLED;
    public static final r ERROR_ENCODER;
    public static final r ERROR_SOURCE;
    public static final r IDLING;
    public static final r INITIALIZING;

    static {
        r rVar = new r("INITIALIZING", 0);
        INITIALIZING = rVar;
        r rVar2 = new r("IDLING", 1);
        IDLING = rVar2;
        r rVar3 = new r("DISABLED", 2);
        DISABLED = rVar3;
        r rVar4 = new r("ENABLED", 3);
        ENABLED = rVar4;
        r rVar5 = new r("ERROR_ENCODER", 4);
        ERROR_ENCODER = rVar5;
        r rVar6 = new r("ERROR_SOURCE", 5);
        ERROR_SOURCE = rVar6;
        $VALUES = new r[]{rVar, rVar2, rVar3, rVar4, rVar5, rVar6};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
