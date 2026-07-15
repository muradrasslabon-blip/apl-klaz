package ebk.ui.payment.dispute.common.models;

import io.ktor.http.g0;
import java.lang.annotation.Annotation;
import kotlin.j;
import kotlin.k;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final h Companion;
    public static final i OPP = new i("OPP", 0);
    public static final i ADYEN = new i("ADYEN", 1);
    public static final i UNKNOWN = new i("UNKNOWN", 2);

    private static final /* synthetic */ i[] $values() {
        return new i[]{OPP, ADYEN, UNKNOWN};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = g0.d(iVarArr$values);
        Companion = new h();
        $cachedSerializer$delegate = j.e(k.PUBLICATION, new ebk.ui.payment.buy_now.reject_buy_now.a(7));
    }

    private i(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.ui.payment.dispute.common.models.PaymentServiceProviderType", values(), new String[]{"OPP", "ADYEN", ""}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
