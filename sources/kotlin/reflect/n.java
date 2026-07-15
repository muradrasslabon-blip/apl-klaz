package kotlin.reflect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n INTERNAL;
    public static final n PRIVATE;
    public static final n PROTECTED;
    public static final n PUBLIC;

    static {
        n nVar = new n("PUBLIC", 0);
        PUBLIC = nVar;
        n nVar2 = new n("PROTECTED", 1);
        PROTECTED = nVar2;
        n nVar3 = new n("INTERNAL", 2);
        INTERNAL = nVar3;
        n nVar4 = new n("PRIVATE", 3);
        PRIVATE = nVar4;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4};
        $VALUES = nVarArr;
        $ENTRIES = new kotlin.enums.b(nVarArr);
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }
}
