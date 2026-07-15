package androidx.camera.camera2.pipe.compat;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v2[] $VALUES;
    public static final v2 APP_CLOSED;
    public static final v2 APP_DISCONNECTED;
    public static final v2 CAMERA2_CLOSED;
    public static final v2 CAMERA2_DISCONNECTED;
    public static final v2 CAMERA2_ERROR;
    public static final v2 CAMERA2_EXCEPTION;

    static {
        v2 v2Var = new v2("APP_CLOSED", 0);
        APP_CLOSED = v2Var;
        v2 v2Var2 = new v2("APP_DISCONNECTED", 1);
        APP_DISCONNECTED = v2Var2;
        v2 v2Var3 = new v2("CAMERA2_CLOSED", 2);
        CAMERA2_CLOSED = v2Var3;
        v2 v2Var4 = new v2("CAMERA2_DISCONNECTED", 3);
        CAMERA2_DISCONNECTED = v2Var4;
        v2 v2Var5 = new v2("CAMERA2_ERROR", 4);
        CAMERA2_ERROR = v2Var5;
        v2 v2Var6 = new v2("CAMERA2_EXCEPTION", 5);
        CAMERA2_EXCEPTION = v2Var6;
        v2[] v2VarArr = {v2Var, v2Var2, v2Var3, v2Var4, v2Var5, v2Var6};
        $VALUES = v2VarArr;
        $ENTRIES = new kotlin.enums.b(v2VarArr);
    }

    public static v2 valueOf(String str) {
        return (v2) Enum.valueOf(v2.class, str);
    }

    public static v2[] values() {
        return (v2[]) $VALUES.clone();
    }
}
