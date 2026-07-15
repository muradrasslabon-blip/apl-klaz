package androidx.compose.ui.text.input;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ z[] $VALUES;
    public static final z HideKeyboard;
    public static final z ShowKeyboard;
    public static final z StartInput;
    public static final z StopInput;

    static {
        z zVar = new z("StartInput", 0);
        StartInput = zVar;
        z zVar2 = new z("StopInput", 1);
        StopInput = zVar2;
        z zVar3 = new z("ShowKeyboard", 2);
        ShowKeyboard = zVar3;
        z zVar4 = new z("HideKeyboard", 3);
        HideKeyboard = zVar4;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4};
        $VALUES = zVarArr;
        $ENTRIES = new kotlin.enums.b(zVarArr);
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }
}
