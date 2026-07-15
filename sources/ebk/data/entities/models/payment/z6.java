package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ z6[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final y6 Companion;
    public static final z6 UNKNOWN = new z6("UNKNOWN", 0);
    public static final z6 UNVERIFIED = new z6("UNVERIFIED", 1);
    public static final z6 PENDING = new z6("PENDING", 2);
    public static final z6 VERIFIED = new z6("VERIFIED", 3);

    private static final /* synthetic */ z6[] $values() {
        return new z6[]{UNKNOWN, UNVERIFIED, PENDING, VERIFIED};
    }

    static {
        z6[] z6VarArr$values = $values();
        $VALUES = z6VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(z6VarArr$values);
        Companion = new y6();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new c5(12));
    }

    private z6(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.PaymentVerificationState", values(), new String[]{null, "UNVERIFIED", "PENDING", "VERIFIED"}, new Annotation[][]{null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static z6 valueOf(String str) {
        return (z6) Enum.valueOf(z6.class, str);
    }

    public static z6[] values() {
        return (z6[]) $VALUES.clone();
    }
}
