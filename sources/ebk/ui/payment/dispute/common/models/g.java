package ebk.ui.payment.dispute.common.models;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g STEP_1_SNAD_INR = new g("STEP_1_SNAD_INR", 0);
    public static final g STEP_2_SNAD_INR = new g("STEP_2_SNAD_INR", 1);
    public static final g STEP_3_SNAD = new g("STEP_3_SNAD", 2);
    public static final g STEP_4_SNAD = new g("STEP_4_SNAD", 3);
    public static final g SUCCESS = new g("SUCCESS", 4);

    private static final /* synthetic */ g[] $values() {
        return new g[]{STEP_1_SNAD_INR, STEP_2_SNAD_INR, STEP_3_SNAD, STEP_4_SNAD, SUCCESS};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = g0.d(gVarArr$values);
    }

    private g(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
