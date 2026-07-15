package ebk.data.entities.models.search;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class t {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final s Companion;
    private final int position;
    private final String value;
    public static final t ALL = new t("ALL", 0, "", 0);
    public static final t DHL = new t("DHL", 1, "DHL", 1);
    public static final t HERMES = new t("HERMES", 2, "HERMES", 2);

    private static final /* synthetic */ t[] $values() {
        return new t[]{ALL, DHL, HERMES};
    }

    static {
        t[] tVarArr$values = $values();
        $VALUES = tVarArr$values;
        $ENTRIES = g0.d(tVarArr$values);
        Companion = new s();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.returns_warranty.g(20));
    }

    private t(String str, int i, String str2, int i2) {
        this.value = str2;
        this.position = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        t[] tVarArrValues = values();
        tVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.search.ShippingCarrierType", (Enum[]) tVarArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getValue() {
        return this.value;
    }
}
