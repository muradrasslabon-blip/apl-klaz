package androidx.room;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    public static final r AUTOMATIC;
    public static final r TRUNCATE;
    public static final r WRITE_AHEAD_LOGGING;

    static {
        r rVar = new r("AUTOMATIC", 0);
        AUTOMATIC = rVar;
        r rVar2 = new r("TRUNCATE", 1);
        TRUNCATE = rVar2;
        r rVar3 = new r("WRITE_AHEAD_LOGGING", 2);
        WRITE_AHEAD_LOGGING = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        $VALUES = rVarArr;
        $ENTRIES = new kotlin.enums.b(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
