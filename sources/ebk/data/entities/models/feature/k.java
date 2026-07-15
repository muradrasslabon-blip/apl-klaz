package ebk.data.entities.models.feature;

import io.ktor.http.g0;
import java.lang.annotation.Annotation;
import kotlinx.serialization.internal.z0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final j Companion;
    public static final k AUTOMATIC = new k("AUTOMATIC", 0);
    public static final k MANUAL = new k("MANUAL", 1);

    private static final /* synthetic */ k[] $values() {
        return new k[]{AUTOMATIC, MANUAL};
    }

    static {
        k[] kVarArr$values = $values();
        $VALUES = kVarArr$values;
        $ENTRIES = g0.d(kVarArr$values);
        Companion = new j();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.contact.p(12));
    }

    private k(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ kotlinx.serialization.b _init_$_anonymous_() {
        return z0.e("ebk.data.entities.models.feature.ContFeatureUsageType", values(), new String[]{"automatic", "manual"}, new Annotation[][]{null, null});
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
