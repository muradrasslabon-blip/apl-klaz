package ebk.data.entities.models.payment.dispute;

import ebk.data.entities.models.payment.c5;
import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final d Companion;
    public static final e UNKNOWN = new e("UNKNOWN", 0);
    public static final e DISCOUNT_ASP = new e("DISCOUNT_ASP", 1);
    public static final e RETURN_REFUND_ASP = new e("RETURN_REFUND_ASP", 2);

    private static final /* synthetic */ e[] $values() {
        return new e[]{UNKNOWN, DISCOUNT_ASP, RETURN_REFUND_ASP};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(eVarArr$values);
        Companion = new d();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c5(26));
    }

    private e(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.AspResolutionOption", values(), new String[]{"", "DISCOUNT_ASP", "RETURN_REFUND_ASP"}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
