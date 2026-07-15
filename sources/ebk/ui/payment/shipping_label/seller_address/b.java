package ebk.ui.payment.shipping_label.seller_address;

import io.ktor.http.g0;
import kotlin.k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final a Companion;
    public static final b LESS_TEN = new b("LESS_TEN", 0);
    public static final b BETWEEN_TEN_TWENTY = new b("BETWEEN_TEN_TWENTY", 1);
    public static final b TWENTY_OR_MORE = new b("TWENTY_OR_MORE", 2);

    private static final /* synthetic */ b[] $values() {
        return new b[]{LESS_TEN, BETWEEN_TEN_TWENTY, TWENTY_OR_MORE};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = g0.d(bVarArr$values);
        Companion = new a();
        $cachedSerializer$delegate = kotlin.j.e(k.PUBLICATION, new ebk.ui.payment.refund_transaction.b(4));
    }

    private b(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        b[] bVarArrValues = values();
        bVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.payment.shipping_label.seller_address.HermesWeightCategory", (Enum[]) bVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
