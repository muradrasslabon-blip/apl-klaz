package coil3.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i Debug;
    public static final i Error;
    public static final i Info;
    public static final i Verbose;
    public static final i Warn;

    static {
        i iVar = new i("Verbose", 0);
        Verbose = iVar;
        i iVar2 = new i("Debug", 1);
        Debug = iVar2;
        i iVar3 = new i("Info", 2);
        Info = iVar3;
        i iVar4 = new i("Warn", 3);
        Warn = iVar4;
        i iVar5 = new i("Error", 4);
        Error = iVar5;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5};
        $VALUES = iVarArr;
        $ENTRIES = new kotlin.enums.b(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
