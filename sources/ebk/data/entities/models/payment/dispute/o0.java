package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ o0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final n0 Companion;
    public static final o0 ASP_ESCALATED_TRANSITION = new o0("ASP_ESCALATED_TRANSITION", 0);
    public static final o0 DISPUTE_RESOLVED_TRANSITION = new o0("DISPUTE_RESOLVED_TRANSITION", 1);
    public static final o0 DISPUTE_CLOSED_BY_BUYER_TRANSITION = new o0("DISPUTE_CLOSED_BY_BUYER_TRANSITION", 2);

    private static final /* synthetic */ o0[] $values() {
        return new o0[]{ASP_ESCALATED_TRANSITION, DISPUTE_RESOLVED_TRANSITION, DISPUTE_CLOSED_BY_BUYER_TRANSITION};
    }

    static {
        o0[] o0VarArr$values = $values();
        $VALUES = o0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(o0VarArr$values);
        Companion = new n0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(7));
    }

    private o0(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.DisputeTransitionType", values(), new String[]{"ASP_ESCALATED_TRANSITION", "DISPUTE_RESOLVED_TRANSITION", "DISPUTE_CLOSED_BY_BUYER_TRANSITION"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) $VALUES.clone();
    }
}
