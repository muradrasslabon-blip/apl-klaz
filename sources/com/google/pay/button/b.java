package com.google.pay.button;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b Book;
    public static final b Buy;
    public static final b Checkout;
    public static final b Donate;
    public static final b EWALLET;
    public static final b Order;
    public static final b PIX;
    public static final b Pay;
    public static final b Plain;
    public static final b Subscribe;
    private final int value;

    static {
        b bVar = new b("Book", 0, 2);
        Book = bVar;
        b bVar2 = new b("Buy", 1, 1);
        Buy = bVar2;
        b bVar3 = new b("Checkout", 2, 3);
        Checkout = bVar3;
        b bVar4 = new b("Donate", 3, 4);
        Donate = bVar4;
        b bVar5 = new b("Order", 4, 5);
        Order = bVar5;
        b bVar6 = new b("Pay", 5, 6);
        Pay = bVar6;
        b bVar7 = new b("Plain", 6, 8);
        Plain = bVar7;
        b bVar8 = new b("Subscribe", 7, 7);
        Subscribe = bVar8;
        b bVar9 = new b("PIX", 8, 9);
        PIX = bVar9;
        b bVar10 = new b("EWALLET", 9, 10);
        EWALLET = bVar10;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public b(String str, int i, int i2) {
        this.value = i2;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}
