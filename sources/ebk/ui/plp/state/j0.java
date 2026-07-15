package ebk.ui.plp.state;

import com.ebay.kleinanzeigen.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class j0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ j0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final i0 Companion;
    private final int stringResId;
    public static final j0 INVOICE = new j0("INVOICE", 0, R.string.ka_pro_booking_payment_invoice_radio_button_text);
    public static final j0 DIRECTDEBIT = new j0("DIRECTDEBIT", 1, R.string.ka_pro_booking_payment_sepa_radio_button_text);

    private static final /* synthetic */ j0[] $values() {
        return new j0[]{INVOICE, DIRECTDEBIT};
    }

    static {
        j0[] j0VarArr$values = $values();
        $VALUES = j0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(j0VarArr$values);
        Companion = new i0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.payment.refund_transaction.b(24));
    }

    private j0(String str, int i, int i2) {
        this.stringResId = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        j0[] j0VarArrValues = values();
        j0VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.plp.state.ProBookingPaymentMethod", (Enum[]) j0VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) $VALUES.clone();
    }

    public final int getStringResId() {
        return this.stringResId;
    }
}
