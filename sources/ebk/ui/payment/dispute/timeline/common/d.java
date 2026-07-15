package ebk.ui.payment.dispute.timeline.common;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d ITEM_DAMAGED = new d("ITEM_DAMAGED", 0, R.string.ka_dispute_center_timeline_item_problem_option_damaged);
    public static final d ITEM_NOT_RECEIVED = new d("ITEM_NOT_RECEIVED", 1, R.string.ka_dispute_center_timeline_item_problem_option_not_received);
    private final int labelResId;

    private static final /* synthetic */ d[] $values() {
        return new d[]{ITEM_DAMAGED, ITEM_NOT_RECEIVED};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    private d(String str, int i, int i2) {
        this.labelResId = i2;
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

    public final int getLabelResId() {
        return this.labelResId;
    }
}
