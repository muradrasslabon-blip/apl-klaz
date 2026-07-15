package ebk.data.entities.models.payment.dispute;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class t1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t1[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final s1 Companion;
    public static final t1 BUYER = new t1("BUYER", 0);
    public static final t1 SELLER = new t1("SELLER", 1);
    public static final t1 UNKNOWN = new t1("UNKNOWN", 2);

    private static final /* synthetic */ t1[] $values() {
        return new t1[]{BUYER, SELLER, UNKNOWN};
    }

    static {
        t1[] t1VarArr$values = $values();
        $VALUES = t1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(t1VarArr$values);
        Companion = new s1();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new i(20));
    }

    private t1(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.dispute.DrcTimelineRole", values(), new String[]{"BUYER", "SELLER", ""}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static t1 valueOf(String str) {
        return (t1) Enum.valueOf(t1.class, str);
    }

    public static t1[] values() {
        return (t1[]) $VALUES.clone();
    }
}
