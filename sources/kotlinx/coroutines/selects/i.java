package kotlinx.coroutines.selects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i ALREADY_SELECTED;
    public static final i CANCELLED;
    public static final i REREGISTER;
    public static final i SUCCESSFUL;

    static {
        i iVar = new i("SUCCESSFUL", 0);
        SUCCESSFUL = iVar;
        i iVar2 = new i("REREGISTER", 1);
        REREGISTER = iVar2;
        i iVar3 = new i("CANCELLED", 2);
        CANCELLED = iVar3;
        i iVar4 = new i("ALREADY_SELECTED", 3);
        ALREADY_SELECTED = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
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
