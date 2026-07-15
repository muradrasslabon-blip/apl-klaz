package ebk.util.payment.adyen;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final c Companion;
    public static final d Production = new d("Production", 0, "live_6HBNF2WXJBAMZI5Z7T6HYEU6ZUL2W4AJ", "merchant.de.kleinanzeigen.adyen.production");
    public static final d Test = new d("Test", 1, "test_JE2HM7QVQJEINKEORHF5VSCAKYYLPVTM", "merchant.de.kleinanzeigen.adyen.test");
    private final String key;
    private final String merchantIdentifier;

    private static final /* synthetic */ d[] $values() {
        return new d[]{Production, Test};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
        Companion = new c();
    }

    private d(String str, int i, String str2, String str3) {
        this.key = str2;
        this.merchantIdentifier = str3;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMerchantIdentifier() {
        return this.merchantIdentifier;
    }
}
