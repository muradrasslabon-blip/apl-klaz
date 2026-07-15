package androidx.core.backported.fixes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e Fixed;
    public static final e NotApplicable;
    public static final e NotFixed;
    public static final e Unknown;

    static {
        e eVar = new e("Unknown", 0);
        Unknown = eVar;
        e eVar2 = new e("Fixed", 1);
        Fixed = eVar2;
        e eVar3 = new e("NotApplicable", 2);
        NotApplicable = eVar3;
        e eVar4 = new e("NotFixed", 3);
        NotFixed = eVar4;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4};
        $VALUES = eVarArr;
        $ENTRIES = new kotlin.enums.b(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
