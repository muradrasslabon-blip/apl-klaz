package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class qa {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ qa[] $VALUES;
    public static final qa EndToStart;
    public static final qa Settled;
    public static final qa StartToEnd;

    static {
        qa qaVar = new qa("StartToEnd", 0);
        StartToEnd = qaVar;
        qa qaVar2 = new qa("EndToStart", 1);
        EndToStart = qaVar2;
        qa qaVar3 = new qa("Settled", 2);
        Settled = qaVar3;
        qa[] qaVarArr = {qaVar, qaVar2, qaVar3};
        $VALUES = qaVarArr;
        $ENTRIES = new kotlin.enums.b(qaVarArr);
    }

    public static qa valueOf(String str) {
        return (qa) Enum.valueOf(qa.class, str);
    }

    public static qa[] values() {
        return (qa[]) $VALUES.clone();
    }
}
