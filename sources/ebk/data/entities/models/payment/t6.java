package ebk.data.entities.models.payment;

import com.ebay.kleinanzeigen.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = q6.class)
public final class t6 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t6[] $VALUES;
    public static final s6 Companion;
    private final int iconResId;
    public static final t6 UNKNOWN = new t6("UNKNOWN", 0, -1);
    public static final t6 SHIELD_WITH_EURO_SIGN = new t6("SHIELD_WITH_EURO_SIGN", 1, R.drawable.ic_16_line_send_money);
    public static final t6 SHIELD_WITH_CHECKMARK = new t6("SHIELD_WITH_CHECKMARK", 2, R.drawable.ic_16_line_money_captured);
    public static final t6 EXCLAMATION_MARK = new t6("EXCLAMATION_MARK", 3, R.drawable.ic_16_line_exclamation_mark);
    public static final t6 CLOCK = new t6("CLOCK", 4, R.drawable.ic_16_line_clock);
    public static final t6 PACKAGE = new t6("PACKAGE", 5, R.drawable.ic_16_line_package);

    private static final /* synthetic */ t6[] $values() {
        return new t6[]{UNKNOWN, SHIELD_WITH_EURO_SIGN, SHIELD_WITH_CHECKMARK, EXCLAMATION_MARK, CLOCK, PACKAGE};
    }

    static {
        t6[] t6VarArr$values = $values();
        $VALUES = t6VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(t6VarArr$values);
        Companion = new s6();
    }

    private t6(String str, int i, int i2) {
        this.iconResId = i2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static t6 valueOf(String str) {
        return (t6) Enum.valueOf(t6.class, str);
    }

    public static t6[] values() {
        return (t6[]) $VALUES.clone();
    }

    public final int getIconResId() {
        return this.iconResId;
    }
}
