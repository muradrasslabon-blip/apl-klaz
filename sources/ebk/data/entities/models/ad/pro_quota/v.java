package ebk.data.entities.models.ad.pro_quota;

import ebk.data.entities.models.ad.b8;
import io.ktor.http.g0;
import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final u Companion;
    public static final v PRICE = new v("PRICE", 0);
    public static final v QUOTA = new v("QUOTA", 1);

    private static final /* synthetic */ v[] $values() {
        return new v[]{PRICE, QUOTA};
    }

    static {
        v[] vVarArr$values = $values();
        $VALUES = vVarArr$values;
        $ENTRIES = g0.d(vVarArr$values);
        Companion = new u();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new b8(13));
    }

    private v(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.ad.pro_quota.QuotaValidationReasonCode", values(), new String[]{"PRICE", "QUOTA"}, new Annotation[][]{null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }
}
