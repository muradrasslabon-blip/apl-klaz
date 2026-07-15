package androidx.camera.camera2.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    public static final q MAIN_CAPTURE;
    public static final q POST_CAPTURE;
    public static final q PRE_CAPTURE;

    static {
        q qVar = new q("PRE_CAPTURE", 0);
        PRE_CAPTURE = qVar;
        q qVar2 = new q("MAIN_CAPTURE", 1);
        MAIN_CAPTURE = qVar2;
        q qVar3 = new q("POST_CAPTURE", 2);
        POST_CAPTURE = qVar3;
        q[] qVarArr = {qVar, qVar2, qVar3};
        $VALUES = qVarArr;
        $ENTRIES = new kotlin.enums.b(qVarArr);
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
