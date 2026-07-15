package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;
    public static final p0 Companion;
    private static final int OPEN_IMMO_SOURCE_ID_MIN = 20000;
    private final String backendLongValue;
    public static final q0 AD_SOURCE_ID_OPENIMMO = new q0("AD_SOURCE_ID_OPENIMMO", 0, "-1");
    public static final q0 AD_SOURCE_ID_DESKTOP = new q0("AD_SOURCE_ID_DESKTOP", 1, "0");
    public static final q0 AD_SOURCE_ID_MOBILE = new q0("AD_SOURCE_ID_MOBILE", 2, "6");
    public static final q0 AD_SOURCE_ID_MEINE_STADT = new q0("AD_SOURCE_ID_MEINE_STADT", 3, "7");
    public static final q0 AD_SOURCE_ID_IPHONE = new q0("AD_SOURCE_ID_IPHONE", 4, "8");
    public static final q0 AD_SOURCE_ID_ANDROID = new q0("AD_SOURCE_ID_ANDROID", 5, "16");
    public static final q0 AD_SOURCE_ID_CHIEF = new q0("AD_SOURCE_ID_CHIEF", 6, "1001");
    public static final q0 AD_SOURCE_ID_SELLANIZER = new q0("AD_SOURCE_ID_SELLANIZER", 7, "1002");

    private static final /* synthetic */ q0[] $values() {
        return new q0[]{AD_SOURCE_ID_OPENIMMO, AD_SOURCE_ID_DESKTOP, AD_SOURCE_ID_MOBILE, AD_SOURCE_ID_MEINE_STADT, AD_SOURCE_ID_IPHONE, AD_SOURCE_ID_ANDROID, AD_SOURCE_ID_CHIEF, AD_SOURCE_ID_SELLANIZER};
    }

    static {
        q0[] q0VarArr$values = $values();
        $VALUES = q0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(q0VarArr$values);
        Companion = new p0();
    }

    private q0(String str, int i, String str2) {
        this.backendLongValue = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }

    public final String getBackendLongValue() {
        return this.backendLongValue;
    }
}
