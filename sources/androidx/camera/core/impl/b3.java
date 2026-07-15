package androidx.camera.core.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b3 {
    private static final /* synthetic */ b3[] $VALUES;
    public static final b3 IMAGE_ANALYSIS;
    public static final b3 IMAGE_CAPTURE;
    public static final b3 METERING_REPEATING;
    public static final b3 PREVIEW;
    public static final b3 STREAM_SHARING;
    public static final b3 VIDEO_CAPTURE;

    static {
        b3 b3Var = new b3("IMAGE_CAPTURE", 0);
        IMAGE_CAPTURE = b3Var;
        b3 b3Var2 = new b3("PREVIEW", 1);
        PREVIEW = b3Var2;
        b3 b3Var3 = new b3("IMAGE_ANALYSIS", 2);
        IMAGE_ANALYSIS = b3Var3;
        b3 b3Var4 = new b3("VIDEO_CAPTURE", 3);
        VIDEO_CAPTURE = b3Var4;
        b3 b3Var5 = new b3("STREAM_SHARING", 4);
        STREAM_SHARING = b3Var5;
        b3 b3Var6 = new b3("METERING_REPEATING", 5);
        METERING_REPEATING = b3Var6;
        $VALUES = new b3[]{b3Var, b3Var2, b3Var3, b3Var4, b3Var5, b3Var6};
    }

    public static b3 valueOf(String str) {
        return (b3) Enum.valueOf(b3.class, str);
    }

    public static b3[] values() {
        return (b3[]) $VALUES.clone();
    }
}
