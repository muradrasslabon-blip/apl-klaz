package ebk.data.entities.models.user_profile;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final h Companion;
    public static final i NO_AD_QUOTA_PRODUCT = new i("NO_AD_QUOTA_PRODUCT", 0);
    public static final i PRO = new i("PRO", 1);
    public static final i REAL_ESTATE_BASIC = new i("REAL_ESTATE_BASIC", 2);
    public static final i REAL_ESTATE_PRO = new i("REAL_ESTATE_PRO", 3);
    public static final i REAL_ESTATE_PREMIUM = new i("REAL_ESTATE_PREMIUM", 4);
    public static final i PRO_BASIC = new i("PRO_BASIC", 5);
    public static final i PRO_POWER = new i("PRO_POWER", 6);
    public static final i PRO_PREMIUM = new i("PRO_PREMIUM", 7);
    public static final i PRO_TRIAL = new i("PRO_TRIAL", 8);
    public static final i REAL_ESTATE_START = new i("REAL_ESTATE_START", 9);
    public static final i REAL_ESTATE_PLUS = new i("REAL_ESTATE_PLUS", 10);
    public static final i REAL_ESTATE_OPTIMUM = new i("REAL_ESTATE_OPTIMUM", 11);
    public static final i REAL_ESTATE_2026_SMART = new i("REAL_ESTATE_2026_SMART", 12);
    public static final i REAL_ESTATE_2026_PROFI = new i("REAL_ESTATE_2026_PROFI", 13);
    public static final i REAL_ESTATE_2026_PREMIUM = new i("REAL_ESTATE_2026_PREMIUM", 14);
    public static final i UNRECOGNIZED = new i("UNRECOGNIZED", 15);

    private static final /* synthetic */ i[] $values() {
        return new i[]{NO_AD_QUOTA_PRODUCT, PRO, REAL_ESTATE_BASIC, REAL_ESTATE_PRO, REAL_ESTATE_PREMIUM, PRO_BASIC, PRO_POWER, PRO_PREMIUM, PRO_TRIAL, REAL_ESTATE_START, REAL_ESTATE_PLUS, REAL_ESTATE_OPTIMUM, REAL_ESTATE_2026_SMART, REAL_ESTATE_2026_PROFI, REAL_ESTATE_2026_PREMIUM, UNRECOGNIZED};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(iVarArr$values);
        Companion = new h();
    }

    private i(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
