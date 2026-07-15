package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = ebk.data.entities.serializers.a.class)
public final class a8 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a8[] $VALUES;
    private static final String BACKEND_DEFINITION_FIXED_1 = "SPECIFIED_AMOUNT";
    private static final String BACKEND_DEFINITION_FREE_2 = "GIVE_AWAY";
    private static final String BACKEND_DEFINITION_VB_1 = "PLEASE_CONTACT";
    private static final String BACKEND_DEFINITION_VB_2 = "NEGOTIABLE";
    public static final y7 Companion;
    public static final String BACKEND_DEFINITION_UNDEFINED_1 = "UNDEFINED";
    public static final a8 UNDEFINED = new a8(BACKEND_DEFINITION_UNDEFINED_1, 0);
    private static final String BACKEND_DEFINITION_FIXED_2 = "FIXED";
    public static final a8 FIXED = new a8(BACKEND_DEFINITION_FIXED_2, 1);
    public static final a8 VB = new a8("VB", 2);
    private static final String BACKEND_DEFINITION_FREE_1 = "FREE";
    public static final a8 FREE = new a8(BACKEND_DEFINITION_FREE_1, 3);

    private static final /* synthetic */ a8[] $values() {
        return new a8[]{UNDEFINED, FIXED, VB, FREE};
    }

    static {
        a8[] a8VarArr$values = $values();
        $VALUES = a8VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(a8VarArr$values);
        Companion = new y7();
    }

    private a8(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static a8 valueOf(String str) {
        return (a8) Enum.valueOf(a8.class, str);
    }

    public static a8[] values() {
        return (a8[]) $VALUES.clone();
    }

    public final String getCorrespondingBackendType() {
        int i = z7.a[ordinal()];
        if (i == 1) {
            return BACKEND_DEFINITION_FIXED_1;
        }
        if (i == 2) {
            return BACKEND_DEFINITION_VB_1;
        }
        if (i == 3) {
            return BACKEND_DEFINITION_FREE_1;
        }
        if (i == 4) {
            return BACKEND_DEFINITION_UNDEFINED_1;
        }
        androidx.transition.l0.r();
        return null;
    }
}
