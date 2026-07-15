package ebk.data.entities.models.advertising_feedback;

import ebk.data.entities.models.ad.b8;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class k {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final j Companion;
    public static final k CHECKBOX = new k("CHECKBOX", 0);
    public static final k TEXT = new k("TEXT", 1);

    private static final /* synthetic */ k[] $values() {
        return new k[]{CHECKBOX, TEXT};
    }

    static {
        k[] kVarArr$values = $values();
        $VALUES = kVarArr$values;
        $ENTRIES = g0.d(kVarArr$values);
        Companion = new j();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new b8(27));
    }

    private k(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        k[] kVarArrValues = values();
        kVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.advertising_feedback.AdvertisingFeedbackOptionType", (Enum[]) kVarArrValues);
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
