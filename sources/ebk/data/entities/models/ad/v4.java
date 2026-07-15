package ebk.data.entities.models.ad;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v4 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ v4[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final u4 Companion;
    public static final v4 TEXT = new v4("TEXT", 0);
    public static final v4 NUMBER = new v4("NUMBER", 1);

    private static final /* synthetic */ v4[] $values() {
        return new v4[]{TEXT, NUMBER};
    }

    static {
        v4[] v4VarArr$values = $values();
        $VALUES = v4VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(v4VarArr$values);
        Companion = new u4();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new d4(4));
    }

    private v4(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        v4[] v4VarArrValues = values();
        v4VarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.ad.LastElementCtaType", (Enum[]) v4VarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static v4 valueOf(String str) {
        return (v4) Enum.valueOf(v4.class, str);
    }

    public static v4[] values() {
        return (v4[]) $VALUES.clone();
    }
}
