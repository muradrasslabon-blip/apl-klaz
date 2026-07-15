package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r1[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final q1 Companion;
    public static final r1 INR = new r1("INR", 0);
    public static final r1 SNAD = new r1("SNAD", 1);
    public static final r1 CANCEL = new r1("CANCEL", 2);
    public static final r1 UNKNOWN = new r1("UNKNOWN", 3);

    private static final /* synthetic */ r1[] $values() {
        return new r1[]{INR, SNAD, CANCEL, UNKNOWN};
    }

    static {
        r1[] r1VarArr$values = $values();
        $VALUES = r1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(r1VarArr$values);
        Companion = new q1();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(19));
    }

    private r1(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.DrcTimelineDisputeInfoType", values(), new String[]{"INR", "SNAD", "CANCEL", ""}, new Annotation[][]{null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static r1 valueOf(String str) {
        return (r1) Enum.valueOf(r1.class, str);
    }

    public static r1[] values() {
        return (r1[]) $VALUES.clone();
    }
}
