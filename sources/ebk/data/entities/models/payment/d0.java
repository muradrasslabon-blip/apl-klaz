package ebk.data.entities.models.payment;

import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final c0 Companion;
    public static final d0 SNAD = new d0("SNAD", 0);
    public static final d0 SNAD_PRIORITY = new d0("SNAD_PRIORITY", 1);
    public static final d0 INR = new d0("INR", 2);
    public static final d0 UNKNOWN = new d0("UNKNOWN", 3);

    private static final /* synthetic */ d0[] $values() {
        return new d0[]{SNAD, SNAD_PRIORITY, INR, UNKNOWN};
    }

    static {
        d0[] d0VarArr$values = $values();
        $VALUES = d0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(d0VarArr$values);
        Companion = new c0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(8));
    }

    private d0(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.payment.DisputeType", values(), new String[]{"SNAD", "SNAD_PRIORITY", "INR", ""}, new Annotation[][]{null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }
}
