package ebk.ui.payment;

import ebk.data.entities.models.ad.a8;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e UNDEFINED = new e(a8.BACKEND_DEFINITION_UNDEFINED_1, 0);
    public static final e ITEM_DAMAGED = new e("ITEM_DAMAGED", 1);
    public static final e ITEM_SOLD = new e("ITEM_SOLD", 2);
    public static final e NO_PAYMENT = new e("NO_PAYMENT", 3);
    public static final e NO_VERIFICATION = new e("NO_VERIFICATION", 4);
    public static final e BUYER_CANCEL = new e("BUYER_CANCEL", 5);
    public static final e OTHERS = new e("OTHERS", 6);

    private static final /* synthetic */ e[] $values() {
        return new e[]{UNDEFINED, ITEM_DAMAGED, ITEM_SOLD, NO_PAYMENT, NO_VERIFICATION, BUYER_CANCEL, OTHERS};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = g0.d(eVarArr$values);
    }

    private e(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
