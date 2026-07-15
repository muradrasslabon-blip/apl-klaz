package ebk.ui.payment.dispute.timeline;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c LOADING = new c("LOADING", 0);
    public static final c FAILURE = new c("FAILURE", 1);
    public static final c TIMELINE = new c("TIMELINE", 2);
    public static final c DISPUTE_DESCRIPTION = new c("DISPUTE_DESCRIPTION", 3);
    public static final c DISPUTE_RESOLUTION_SELECTION = new c("DISPUTE_RESOLUTION_SELECTION", 4);
    public static final c DISPUTE_RESOLUTION_CONFIRMATION = new c("DISPUTE_RESOLUTION_CONFIRMATION", 5);
    public static final c DISPUTE_RETURN_ADDRESS_SELECTION = new c("DISPUTE_RETURN_ADDRESS_SELECTION", 6);
    public static final c DISPUTE_RETURN_ADDRESS_SUBMIT = new c("DISPUTE_RETURN_ADDRESS_SUBMIT", 7);
    public static final c SUCCESS = new c("SUCCESS", 8);

    private static final /* synthetic */ c[] $values() {
        return new c[]{LOADING, FAILURE, TIMELINE, DISPUTE_DESCRIPTION, DISPUTE_RESOLUTION_SELECTION, DISPUTE_RESOLUTION_CONFIRMATION, DISPUTE_RETURN_ADDRESS_SELECTION, DISPUTE_RETURN_ADDRESS_SUBMIT, SUCCESS};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
    }

    private c(String str, int i) {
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
}
