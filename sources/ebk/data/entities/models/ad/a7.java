package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class a7 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a7[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final z6 Companion;
    public static final a7 FLOOR_PLAN = new a7("FLOOR_PLAN", 0);
    public static final a7 AREA_PLAN = new a7("AREA_PLAN", 1);

    private static final /* synthetic */ a7[] $values() {
        return new a7[]{FLOOR_PLAN, AREA_PLAN};
    }

    static {
        a7[] a7VarArr$values = $values();
        $VALUES = a7VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(a7VarArr$values);
        Companion = new z6();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new d4(21));
    }

    private a7(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        a7[] a7VarArrValues = values();
        a7VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.ad.PictureTagEnum", (Enum[]) a7VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static a7 valueOf(String str) {
        return (a7) Enum.valueOf(a7.class, str);
    }

    public static a7[] values() {
        return (a7[]) $VALUES.clone();
    }
}
