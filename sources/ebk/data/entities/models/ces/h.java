package ebk.data.entities.models.ces;

import io.ktor.http.g0;
import kotlin.j;
import kotlin.k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final g Companion;
    public static final h DeveloperOptions = new h("DeveloperOptions", 0);
    public static final h PostAdSuccess = new h("PostAdSuccess", 1);
    public static final h SellAdSuccess = new h("SellAdSuccess", 2);
    public static final h ReplyAdSuccess = new h("ReplyAdSuccess", 3);
    public static final h SearchFunctionality = new h("SearchFunctionality", 4);
    public static final h ReplyToBuyer = new h("ReplyToBuyer", 5);

    private static final /* synthetic */ h[] $values() {
        return new h[]{DeveloperOptions, PostAdSuccess, SellAdSuccess, ReplyAdSuccess, SearchFunctionality, ReplyToBuyer};
    }

    static {
        h[] hVarArr$values = $values();
        $VALUES = hVarArr$values;
        $ENTRIES = g0.d(hVarArr$values);
        Companion = new g();
        $cachedSerializer$delegate = j.e(k.PUBLICATION, new ebk.data.entities.models.biz_subscription.k(24));
    }

    private h(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        h[] hVarArrValues = values();
        hVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.ces.Touchpoint", (Enum[]) hVarArrValues);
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
