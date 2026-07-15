package ebk.data.entities.models.ad_free_subscription;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.data.entities.models.ad.b8;
import io.ktor.http.g0;
import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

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
    public static final e ACTIVE = new e("ACTIVE", 0);
    public static final e INACTIVE = new e("INACTIVE", 1);
    public static final e CANCELLED = new e("CANCELLED", 2);
    public static final e NOT_FOUND = new e("NOT_FOUND", 3);

    private static final /* synthetic */ e[] $values() {
        return new e[]{ACTIVE, INACTIVE, CANCELLED, NOT_FOUND};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = g0.d(eVarArr$values);
        Companion = new d();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new b8(20));
    }

    private e(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.ad_free_subscription.AdFreeSubscriptionStatus", values(), new String[]{AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "inactive", "cancelled", "not_found"}, new Annotation[][]{null, null, null, null});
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
