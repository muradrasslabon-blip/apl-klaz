package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {
    private static final /* synthetic */ w1[] $VALUES;
    public static final w1 ASCENDING;
    public static final w1 DESCENDING;

    static {
        w1 w1Var = new w1("ASCENDING", 0);
        ASCENDING = w1Var;
        w1 w1Var2 = new w1("DESCENDING", 1);
        DESCENDING = w1Var2;
        $VALUES = new w1[]{w1Var, w1Var2};
    }

    public static w1 valueOf(String str) {
        return (w1) Enum.valueOf(w1.class, str);
    }

    public static w1[] values() {
        return (w1[]) $VALUES.clone();
    }
}
