package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final q2 Companion;
    public static final r2 UNKNOWN = new r2("UNKNOWN", 0);
    public static final r2 DHL = new r2("DHL", 1);
    public static final r2 HERMES = new r2("HERMES", 2);
    public static final r2 DPD = new r2("DPD", 3);
    public static final r2 GLS = new r2("GLS", 4);
    public static final r2 DEUTSCHE_POST = new r2("DEUTSCHE_POST", 5);
    public static final r2 SONSTIGES = new r2("SONSTIGES", 6);

    private static final /* synthetic */ r2[] $values() {
        return new r2[]{UNKNOWN, DHL, HERMES, DPD, GLS, DEUTSCHE_POST, SONSTIGES};
    }

    static {
        r2[] r2VarArr$values = $values();
        $VALUES = r2VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(r2VarArr$values);
        Companion = new q2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(25));
    }

    private r2(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.ShippingCarrier", values(), new String[]{"UNKNOWN", "DHL", "HERMES", "DPD", "GLS", "DEUTSCHE_POST", "SONSTIGES"}, new Annotation[][]{null, null, null, null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static r2 valueOf(String str) {
        return (r2) Enum.valueOf(r2.class, str);
    }

    public static r2[] values() {
        return (r2[]) $VALUES.clone();
    }
}
