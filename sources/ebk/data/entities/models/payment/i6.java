package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i6[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final h6 Companion;
    private final String rawValue;
    public static final i6 UNKNOWN = new i6("UNKNOWN", 0, "");
    public static final i6 VIP = new i6("VIP", 1, "VIP");
    public static final i6 CONVERSATION = new i6("CONVERSATION", 2, "CONVERSATION");
    public static final i6 STATUS_PAGE = new i6("STATUS_PAGE", 3, "STATUS_PAGE");
    public static final i6 VIP_OFFER_AND_MESSAGE_COMBINED = new i6("VIP_OFFER_AND_MESSAGE_COMBINED", 4, "VIP_OFFER_AND_MESSAGE_COMBINED");

    private static final /* synthetic */ i6[] $values() {
        return new i6[]{UNKNOWN, VIP, CONVERSATION, STATUS_PAGE, VIP_OFFER_AND_MESSAGE_COMBINED};
    }

    static {
        i6[] i6VarArr$values = $values();
        $VALUES = i6VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(i6VarArr$values);
        Companion = new h6();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c5(7));
    }

    private i6(String str, int i, String str2) {
        this.rawValue = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentSource", values(), new String[]{"", "VIP", "CONVERSATION", "STATUS_PAGE", "VIP_OFFER_AND_MESSAGE_COMBINED"}, new Annotation[][]{null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i6 valueOf(String str) {
        return (i6) Enum.valueOf(i6.class, str);
    }

    public static i6[] values() {
        return (i6[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
