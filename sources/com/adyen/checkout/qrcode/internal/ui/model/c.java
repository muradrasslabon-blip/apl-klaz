package com.adyen.checkout.qrcode.internal.ui.model;

import com.ebay.kleinanzeigen.R;
import kotlin.time.k;
import kotlin.time.p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final b Companion;
    public static final c DEFAULT;
    public static final c DUIT_NOW;
    public static final c PAY_NOW;
    public static final c PROMPT_PAY;
    public static final c UPI_QR;
    private final long maxPollingDurationMillis;
    private final Integer messageTextResource;
    private final String paymentMethodType;
    private final com.adyen.checkout.qrcode.internal.ui.b viewType;

    static {
        p pVar = kotlin.time.b.b;
        kotlin.time.e eVar = kotlin.time.e.MINUTES;
        c cVar = new c("DEFAULT", 0, "", kotlin.time.b.d(k.l(15, eVar)), com.adyen.checkout.qrcode.internal.ui.b.SIMPLE_QR_CODE, null);
        DEFAULT = cVar;
        kotlin.time.e eVar2 = kotlin.time.e.SECONDS;
        long jD = kotlin.time.b.d(k.l(90, eVar2));
        com.adyen.checkout.qrcode.internal.ui.b bVar = com.adyen.checkout.qrcode.internal.ui.b.FULL_QR_CODE;
        c cVar2 = new c("DUIT_NOW", 1, "duitnow", jD, bVar, Integer.valueOf(R.string.checkout_qr_code_duit_now));
        DUIT_NOW = cVar2;
        c cVar3 = new c("PAY_NOW", 2, "paynow", kotlin.time.b.d(k.l(3, eVar)), bVar, Integer.valueOf(R.string.checkout_qr_code_pay_now));
        PAY_NOW = cVar3;
        c cVar4 = new c("PROMPT_PAY", 3, "promptpay", kotlin.time.b.d(k.l(90, eVar2)), bVar, Integer.valueOf(R.string.checkout_qr_code_prompt_pay));
        PROMPT_PAY = cVar4;
        c cVar5 = new c("UPI_QR", 4, "upi_qr", kotlin.time.b.d(k.l(5, eVar)), bVar, Integer.valueOf(R.string.checkout_qr_code_upi));
        UPI_QR = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        $VALUES = cVarArr;
        $ENTRIES = new kotlin.enums.b(cVarArr);
        Companion = new b();
    }

    public c(String str, int i, String str2, long j, com.adyen.checkout.qrcode.internal.ui.b bVar, Integer num) {
        this.paymentMethodType = str2;
        this.maxPollingDurationMillis = j;
        this.viewType = bVar;
        this.messageTextResource = num;
    }

    public static kotlin.enums.a b() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final long c() {
        return this.maxPollingDurationMillis;
    }

    public final Integer d() {
        return this.messageTextResource;
    }

    public final com.adyen.checkout.qrcode.internal.ui.b e() {
        return this.viewType;
    }
}
