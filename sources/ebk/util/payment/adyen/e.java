package ebk.util.payment.adyen;

import com.adyen.checkout.core.Environment;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e Production = new e("Production", 0, Environment.d);
    public static final e Test = new e("Test", 1, Environment.c);
    private final Environment value;

    private static final /* synthetic */ e[] $values() {
        return new e[]{Production, Test};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = g0.d(eVarArr$values);
    }

    private e(String str, int i, Environment environment) {
        this.value = environment;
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

    public final Environment getValue$app() {
        return this.value;
    }
}
