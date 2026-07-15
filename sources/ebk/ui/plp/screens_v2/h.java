package ebk.ui.plp.screens_v2;

import com.google.android.gms.maps.model.FeatureType;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h COUNTRY = new h(FeatureType.COUNTRY, 0);
    public static final h SALUTATION = new h("SALUTATION", 1);
    public static final h COUNTRY_CODE = new h("COUNTRY_CODE", 2);

    private static final /* synthetic */ h[] $values() {
        return new h[]{COUNTRY, SALUTATION, COUNTRY_CODE};
    }

    static {
        h[] hVarArr$values = $values();
        $VALUES = hVarArr$values;
        $ENTRIES = g0.d(hVarArr$values);
    }

    private h(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
