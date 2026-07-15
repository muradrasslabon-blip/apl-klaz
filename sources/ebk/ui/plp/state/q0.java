package ebk.ui.plp.state;

import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class q0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final p0 Companion;
    private final String apiValue;
    public static final q0 Herr = new q0("Herr", 0, "MR");
    public static final q0 Frau = new q0("Frau", 1, "MS");

    private static final /* synthetic */ q0[] $values() {
        return new q0[]{Herr, Frau};
    }

    static {
        q0[] q0VarArr$values = $values();
        $VALUES = q0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(q0VarArr$values);
        Companion = new p0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.payment.refund_transaction.b(25));
    }

    private q0(String str, int i, String str2) {
        this.apiValue = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.ui.plp.state.Salutation", values(), new String[]{"0", "1"}, new Annotation[][]{null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }

    public final String getApiValue() {
        return this.apiValue;
    }
}
