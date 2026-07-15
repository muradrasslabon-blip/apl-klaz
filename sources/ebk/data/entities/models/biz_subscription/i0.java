package ebk.data.entities.models.biz_subscription;

import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final h0 Companion;
    public static final i0 CARS = new i0("CARS", 0);
    public static final i0 REAL_ESTATE = new i0("REAL_ESTATE", 1);
    public static final i0 MBO_CONSUMER_GOODS = new i0("MBO_CONSUMER_GOODS", 2);
    public static final i0 UNKNOWN = new i0("UNKNOWN", 3);

    private static final /* synthetic */ i0[] $values() {
        return new i0[]{CARS, REAL_ESTATE, MBO_CONSUMER_GOODS, UNKNOWN};
    }

    static {
        i0[] i0VarArr$values = $values();
        $VALUES = i0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(i0VarArr$values);
        Companion = new h0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new k(10));
    }

    private i0(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.biz_subscription.ExcessType", values(), new String[]{"CARS", "REAL_ESTATE", "MBO_CONSUMER_GOODS", "UNKNOWN"}, new Annotation[][]{null, null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}
