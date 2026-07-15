package androidx.camera.video.internal.encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    private static final /* synthetic */ n[] $VALUES;
    public static final n CONFIGURED;
    public static final n ERROR;
    public static final n PAUSED;
    public static final n PENDING_RELEASE;
    public static final n PENDING_START;
    public static final n PENDING_START_PAUSED;
    public static final n RELEASED;
    public static final n STARTED;
    public static final n STOPPING;

    static {
        n nVar = new n("CONFIGURED", 0);
        CONFIGURED = nVar;
        n nVar2 = new n("STARTED", 1);
        STARTED = nVar2;
        n nVar3 = new n("PAUSED", 2);
        PAUSED = nVar3;
        n nVar4 = new n("STOPPING", 3);
        STOPPING = nVar4;
        n nVar5 = new n("PENDING_START", 4);
        PENDING_START = nVar5;
        n nVar6 = new n("PENDING_START_PAUSED", 5);
        PENDING_START_PAUSED = nVar6;
        n nVar7 = new n("PENDING_RELEASE", 6);
        PENDING_RELEASE = nVar7;
        n nVar8 = new n("ERROR", 7);
        ERROR = nVar8;
        n nVar9 = new n("RELEASED", 8);
        RELEASED = nVar9;
        $VALUES = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }
}
