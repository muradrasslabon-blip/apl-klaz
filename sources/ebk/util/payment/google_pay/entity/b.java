package ebk.util.payment.google_pay.entity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final a Companion;
    public static final b PAN_ONLY = new b("PAN_ONLY", 0);
    public static final b CRYPTOGRAM_3DS = new b("CRYPTOGRAM_3DS", 1);

    private static final /* synthetic */ b[] $values() {
        return new b[]{PAN_ONLY, CRYPTOGRAM_3DS};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(bVarArr$values);
        Companion = new a();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.vip.construction_unit_list.a(29));
    }

    private b(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        b[] bVarArrValues = values();
        bVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.util.payment.google_pay.entity.AllowedAuthMethods", (Enum[]) bVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
