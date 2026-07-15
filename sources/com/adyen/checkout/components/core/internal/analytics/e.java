package com.adyen.checkout.components.core.internal.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e ACTION;
    public static final e CARD_SCANNER;
    public static final e CLOSED;
    public static final e SUBMIT;
    public static final e THREEDS2;
    private final String value;

    static {
        e eVar = new e("ACTION", 0, "action");
        ACTION = eVar;
        e eVar2 = new e("CARD_SCANNER", 1, "CardScanner");
        CARD_SCANNER = eVar2;
        e eVar3 = new e("SUBMIT", 2, "submit");
        SUBMIT = eVar3;
        e eVar4 = new e("CLOSED", 3, "closed");
        CLOSED = eVar4;
        e eVar5 = new e("THREEDS2", 4, "ThreeDS2");
        THREEDS2 = eVar5;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        $VALUES = eVarArr;
        $ENTRIES = new kotlin.enums.b(eVarArr);
    }

    public e(String str, int i, String str2) {
        this.value = str2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
