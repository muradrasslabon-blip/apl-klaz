package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class mb {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ mb[] $VALUES;
    public static final mb Divider;
    public static final mb Indicator;
    public static final mb Tabs;

    static {
        mb mbVar = new mb("Tabs", 0);
        Tabs = mbVar;
        mb mbVar2 = new mb("Divider", 1);
        Divider = mbVar2;
        mb mbVar3 = new mb("Indicator", 2);
        Indicator = mbVar3;
        mb[] mbVarArr = {mbVar, mbVar2, mbVar3};
        $VALUES = mbVarArr;
        $ENTRIES = new kotlin.enums.b(mbVarArr);
    }

    public static mb valueOf(String str) {
        return (mb) Enum.valueOf(mb.class, str);
    }

    public static mb[] values() {
        return (mb[]) $VALUES.clone();
    }
}
