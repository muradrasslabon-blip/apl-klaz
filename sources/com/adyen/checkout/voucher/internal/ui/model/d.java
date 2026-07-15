package com.adyen.checkout.voucher.internal.ui.model;

import com.ebay.kleinanzeigen.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d BACS;
    public static final d BOLETO;
    public static final c Companion;
    public static final d ECONTEXT;
    public static final d MULTIBANCO;
    private final Integer introductionTextResource;
    private final com.adyen.checkout.voucher.internal.ui.b viewType;

    static {
        d dVar = new d("BACS", 0, com.adyen.checkout.voucher.internal.ui.b.SIMPLE_VOUCHER, Integer.valueOf(R.string.checkout_voucher_introduction_bacs));
        BACS = dVar;
        com.adyen.checkout.voucher.internal.ui.b bVar = com.adyen.checkout.voucher.internal.ui.b.FULL_VOUCHER;
        Integer numValueOf = Integer.valueOf(R.string.checkout_voucher_introduction);
        d dVar2 = new d("BOLETO", 1, bVar, numValueOf);
        BOLETO = dVar2;
        d dVar3 = new d("ECONTEXT", 2, bVar, Integer.valueOf(R.string.checkout_voucher_introduction_econtext));
        ECONTEXT = dVar3;
        d dVar4 = new d("MULTIBANCO", 3, bVar, numValueOf);
        MULTIBANCO = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        $VALUES = dVarArr;
        $ENTRIES = new kotlin.enums.b(dVarArr);
        Companion = new c();
    }

    public d(String str, int i, com.adyen.checkout.voucher.internal.ui.b bVar, Integer num) {
        this.viewType = bVar;
        this.introductionTextResource = num;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final Integer a() {
        return this.introductionTextResource;
    }

    public final com.adyen.checkout.voucher.internal.ui.b b() {
        return this.viewType;
    }
}
