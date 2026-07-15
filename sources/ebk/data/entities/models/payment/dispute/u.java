package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class u {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final t Companion;
    public static final u UNKNOWN = new u("UNKNOWN", 0);
    public static final u DISCOUNT_ASP = new u("DISCOUNT_ASP", 1);
    public static final u RETURN_REFUND_ASP = new u("RETURN_REFUND_ASP", 2);

    private static final /* synthetic */ u[] $values() {
        return new u[]{UNKNOWN, DISCOUNT_ASP, RETURN_REFUND_ASP};
    }

    static {
        u[] uVarArr$values = $values();
        $VALUES = uVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(uVarArr$values);
        Companion = new t();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(2));
    }

    private u(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.DisputeAspType", values(), new String[]{"", "DISCOUNT_ASP", "RETURN_REFUND_ASP"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
