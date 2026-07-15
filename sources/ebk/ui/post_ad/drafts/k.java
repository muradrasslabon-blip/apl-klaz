package ebk.ui.post_ad.drafts;

import ebk.data.entities.models.search.SavedSearch;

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
    public static final k DRAFT_UNAVAILABLE_MY_ADS = new k("DRAFT_UNAVAILABLE_MY_ADS", 0);
    public static final k DRAFT_UNAVAILABLE_POST_AD = new k("DRAFT_UNAVAILABLE_POST_AD", 1);
    public static final k DRAFT_UNAVAILABLE_POST_AD_SUCCESS = new k("DRAFT_UNAVAILABLE_POST_AD_SUCCESS", 2);
    public static final k DRAFT_LIMIT_REACHED = new k("DRAFT_LIMIT_REACHED", 3);
    public static final k UNKNOWN_ERROR = new k("UNKNOWN_ERROR", 4);
    public static final k NONE = new k(SavedSearch.PUSH_TARGET_NONE, 5);

    private static final /* synthetic */ k[] $values() {
        return new k[]{DRAFT_UNAVAILABLE_MY_ADS, DRAFT_UNAVAILABLE_POST_AD, DRAFT_UNAVAILABLE_POST_AD_SUCCESS, DRAFT_LIMIT_REACHED, UNKNOWN_ERROR, NONE};
    }

    static {
        k[] kVarArr$values = $values();
        $VALUES = kVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(kVarArr$values);
        Companion = new j();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.post_ad.d(4));
    }

    private k(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        k[] kVarArrValues = values();
        kVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.post_ad.drafts.DraftFallbackKey", (Enum[]) kVarArrValues);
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
