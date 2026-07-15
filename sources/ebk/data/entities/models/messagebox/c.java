package ebk.data.entities.models.messagebox;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final b Companion;
    private final String value;
    public static final c NONE = new c(SavedSearch.PUSH_TARGET_NONE, 0, SavedSearch.PUSH_TARGET_NONE);
    public static final c PENDING = new c("PENDING", 1, "PENDING");
    public static final c COMPLETED = new c("COMPLETED", 2, "COMPLETED");
    public static final c OUT_OF_SCOPE = new c("OUT_OF_SCOPE", 3, "OUT_OF_SCOPE");
    public static final c GUARDRAIL_BLOCKED = new c("GUARDRAIL_BLOCKED", 4, "GUARDRAIL_BLOCKED");
    public static final c ERROR = new c("ERROR", 5, "ERROR");

    private static final /* synthetic */ c[] $values() {
        return new c[]{NONE, PENDING, COMPLETED, OUT_OF_SCOPE, GUARDRAIL_BLOCKED, ERROR};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(cVarArr$values);
        Companion = new b();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new a(0));
    }

    private c(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        c[] cVarArrValues = values();
        cVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.messagebox.AIMessageStatus", (Enum[]) cVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
