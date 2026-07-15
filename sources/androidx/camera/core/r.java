package androidx.camera.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r CLOSED;
    public static final r CLOSING;
    public static final r OPEN;
    public static final r OPENING;
    public static final r PENDING_OPEN;

    static {
        r rVar = new r("PENDING_OPEN", 0);
        PENDING_OPEN = rVar;
        r rVar2 = new r("OPENING", 1);
        OPENING = rVar2;
        r rVar3 = new r("OPEN", 2);
        OPEN = rVar3;
        r rVar4 = new r("CLOSING", 3);
        CLOSING = rVar4;
        r rVar5 = new r("CLOSED", 4);
        CLOSED = rVar5;
        $VALUES = new r[]{rVar, rVar2, rVar3, rVar4, rVar5};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
