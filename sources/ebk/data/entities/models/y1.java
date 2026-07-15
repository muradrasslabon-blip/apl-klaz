package ebk.data.entities.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class y1 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ y1[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final x1 Companion;
    public static final y1 IMAGE = new y1("IMAGE", 0);
    public static final y1 COUNTDOWN = new y1("COUNTDOWN", 1);
    public static final y1 OFFBOARDING = new y1("OFFBOARDING", 2);

    private static final /* synthetic */ y1[] $values() {
        return new y1[]{IMAGE, COUNTDOWN, OFFBOARDING};
    }

    static {
        y1[] y1VarArr$values = $values();
        $VALUES = y1VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(y1VarArr$values);
        Companion = new x1();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new n1(1));
    }

    private y1(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        y1[] y1VarArrValues = values();
        y1VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.InterstitialGroup", (Enum[]) y1VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static y1 valueOf(String str) {
        return (y1) Enum.valueOf(y1.class, str);
    }

    public static y1[] values() {
        return (y1[]) $VALUES.clone();
    }
}
