package com.adyen.checkout.googlepay;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e BOOK;
    public static final e BUY;
    public static final e CHECKOUT;
    public static final e DONATE;
    public static final e ORDER;
    public static final e PAY;
    public static final e PLAIN;
    public static final e SUBSCRIBE;
    private final int value;

    static {
        e eVar = new e("BUY", 0, 1);
        BUY = eVar;
        e eVar2 = new e("BOOK", 1, 2);
        BOOK = eVar2;
        e eVar3 = new e("CHECKOUT", 2, 3);
        CHECKOUT = eVar3;
        e eVar4 = new e("DONATE", 3, 4);
        DONATE = eVar4;
        e eVar5 = new e("ORDER", 4, 5);
        ORDER = eVar5;
        e eVar6 = new e("PAY", 5, 6);
        PAY = eVar6;
        e eVar7 = new e("SUBSCRIBE", 6, 7);
        SUBSCRIBE = eVar7;
        e eVar8 = new e("PLAIN", 7, 8);
        PLAIN = eVar8;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8};
        $VALUES = eVarArr;
        $ENTRIES = new kotlin.enums.b(eVarArr);
    }

    public e(String str, int i, int i2) {
        this.value = i2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}
