package androidx.camera.video;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ t[] $VALUES;
    public static final t CONFIGURING;
    public static final t ERROR;
    public static final t IDLING;
    public static final t PAUSED;
    public static final t PENDING_PAUSED;
    public static final t PENDING_RECORDING;
    public static final t RECORDING;
    public static final t RESETTING;
    public static final t STOPPING;

    static {
        t tVar = new t("CONFIGURING", 0);
        CONFIGURING = tVar;
        t tVar2 = new t("PENDING_RECORDING", 1);
        PENDING_RECORDING = tVar2;
        t tVar3 = new t("PENDING_PAUSED", 2);
        PENDING_PAUSED = tVar3;
        t tVar4 = new t("IDLING", 3);
        IDLING = tVar4;
        t tVar5 = new t("RECORDING", 4);
        RECORDING = tVar5;
        t tVar6 = new t("PAUSED", 5);
        PAUSED = tVar6;
        t tVar7 = new t("STOPPING", 6);
        STOPPING = tVar7;
        t tVar8 = new t("RESETTING", 7);
        RESETTING = tVar8;
        t tVar9 = new t("ERROR", 8);
        ERROR = tVar9;
        $VALUES = new t[]{tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7, tVar8, tVar9};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
