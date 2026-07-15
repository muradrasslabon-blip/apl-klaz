package androidx.camera.core.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ m2[] $VALUES;
    public static final m2 CROPPED_RAW;
    public static final m2 DEFAULT;
    public static final m2 PREVIEW;
    public static final m2 PREVIEW_VIDEO_STILL;
    public static final m2 STILL_CAPTURE;
    public static final m2 VIDEO_CALL;
    public static final m2 VIDEO_RECORD;
    private final long value;

    static {
        m2 m2Var = new m2("DEFAULT", 0, 0);
        DEFAULT = m2Var;
        m2 m2Var2 = new m2("PREVIEW", 1, 1);
        PREVIEW = m2Var2;
        m2 m2Var3 = new m2("VIDEO_RECORD", 2, 3);
        VIDEO_RECORD = m2Var3;
        m2 m2Var4 = new m2("STILL_CAPTURE", 3, 2);
        STILL_CAPTURE = m2Var4;
        m2 m2Var5 = new m2("VIDEO_CALL", 4, 5);
        VIDEO_CALL = m2Var5;
        m2 m2Var6 = new m2("PREVIEW_VIDEO_STILL", 5, 4);
        PREVIEW_VIDEO_STILL = m2Var6;
        m2 m2Var7 = new m2("CROPPED_RAW", 6, 6);
        CROPPED_RAW = m2Var7;
        m2[] m2VarArr = {m2Var, m2Var2, m2Var3, m2Var4, m2Var5, m2Var6, m2Var7};
        $VALUES = m2VarArr;
        $ENTRIES = new kotlin.enums.b(m2VarArr);
    }

    public m2(String str, int i, int i2) {
        this.value = i2;
    }

    public static m2 valueOf(String str) {
        return (m2) Enum.valueOf(m2.class, str);
    }

    public static m2[] values() {
        return (m2[]) $VALUES.clone();
    }

    public final long a() {
        return this.value;
    }
}
