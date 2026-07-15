package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ o2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final n2 Companion;
    public static final o2 UNKNOWN = new o2("UNKNOWN", 0);
    public static final o2 DISCOUNT = new o2("DISCOUNT", 1);
    public static final o2 REFUND_BUT_NO_RETURN = new o2("REFUND_BUT_NO_RETURN", 2);
    public static final o2 REJECT_ALL = new o2("REJECT_ALL", 3);
    public static final o2 RETURN_REFUND = new o2("RETURN_REFUND", 4);

    private static final /* synthetic */ o2[] $values() {
        return new o2[]{UNKNOWN, DISCOUNT, REFUND_BUT_NO_RETURN, REJECT_ALL, RETURN_REFUND};
    }

    static {
        o2[] o2VarArr$values = $values();
        $VALUES = o2VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(o2VarArr$values);
        Companion = new n2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(24));
    }

    private o2(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.SellerAspResolutionOption", values(), new String[]{"", "DISCOUNT", "REFUND_BUT_NO_RETURN", "REJECT_ALL", "RETURN_REFUND"}, new Annotation[][]{null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static o2 valueOf(String str) {
        return (o2) Enum.valueOf(o2.class, str);
    }

    public static o2[] values() {
        return (o2[]) $VALUES.clone();
    }
}
