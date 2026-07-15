package ebk.data.entities.models;

import com.amazon.device.ads.DtbDeviceDataRetriever;
import java.lang.annotation.Annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final c Companion;
    public static final d PRIVATE = new d("PRIVATE", 0);
    public static final d COMMERCIAL = new d("COMMERCIAL", 1);
    public static final d UNKNOWN = new d("UNKNOWN", 2);

    private static final /* synthetic */ d[] $values() {
        return new d[]{PRIVATE, COMMERCIAL, UNKNOWN};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(dVarArr$values);
        Companion = new c();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.core.service_locator.j(10));
    }

    private d(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return kotlinx.serialization.internal.z0.e("ebk.data.entities.models.AccountType", values(), new String[]{"private", "commercial", DtbDeviceDataRetriever.ORIENTATION_UNKNOWN}, new Annotation[][]{null, null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
