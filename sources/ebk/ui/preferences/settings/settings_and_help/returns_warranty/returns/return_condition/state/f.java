package ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.state;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    private final int resource;
    private final int value;
    public static final f FOURTEEN_DAYS = new f("FOURTEEN_DAYS", 0, R.string.ka_settings_returns_duration_dropdown_14_days, 14);
    public static final f THIRTY_DAYS = new f("THIRTY_DAYS", 1, R.string.ka_settings_returns_duration_dropdown_30_days, 30);
    public static final f FORTY_FIVE_DAYS = new f("FORTY_FIVE_DAYS", 2, R.string.ka_settings_returns_duration_dropdown_45_days, 45);
    public static final f SIXTY_DAYS = new f("SIXTY_DAYS", 3, R.string.ka_settings_returns_duration_dropdown_60_days, 60);

    private static final /* synthetic */ f[] $values() {
        return new f[]{FOURTEEN_DAYS, THIRTY_DAYS, FORTY_FIVE_DAYS, SIXTY_DAYS};
    }

    static {
        f[] fVarArr$values = $values();
        $VALUES = fVarArr$values;
        $ENTRIES = g0.d(fVarArr$values);
    }

    private f(String str, int i, int i2, int i3) {
        this.resource = i2;
        this.value = i3;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int getResource() {
        return this.resource;
    }

    public final int getValue() {
        return this.value;
    }
}
