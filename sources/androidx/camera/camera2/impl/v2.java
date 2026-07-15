package androidx.camera.camera2.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v2[] $VALUES;
    public static final v2 CAMERA2_CAMERA_CONTROL;
    public static final v2 DEFAULT;
    public static final v2 SESSION_CONFIG;

    static {
        v2 v2Var = new v2("SESSION_CONFIG", 0);
        SESSION_CONFIG = v2Var;
        v2 v2Var2 = new v2("DEFAULT", 1);
        DEFAULT = v2Var2;
        v2 v2Var3 = new v2("CAMERA2_CAMERA_CONTROL", 2);
        CAMERA2_CAMERA_CONTROL = v2Var3;
        v2[] v2VarArr = {v2Var, v2Var2, v2Var3};
        $VALUES = v2VarArr;
        $ENTRIES = new kotlin.enums.b(v2VarArr);
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static v2 valueOf(String str) {
        return (v2) Enum.valueOf(v2.class, str);
    }

    public static v2[] values() {
        return (v2[]) $VALUES.clone();
    }
}
