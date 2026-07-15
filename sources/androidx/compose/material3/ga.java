package androidx.compose.material3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ga {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ga[] $VALUES;
    public static final ga ActionPerformed;
    public static final ga Dismissed;

    static {
        ga gaVar = new ga("Dismissed", 0);
        Dismissed = gaVar;
        ga gaVar2 = new ga("ActionPerformed", 1);
        ActionPerformed = gaVar2;
        ga[] gaVarArr = {gaVar, gaVar2};
        $VALUES = gaVarArr;
        $ENTRIES = new kotlin.enums.b(gaVarArr);
    }

    public static ga valueOf(String str) {
        return (ga) Enum.valueOf(ga.class, str);
    }

    public static ga[] values() {
        return (ga[]) $VALUES.clone();
    }
}
