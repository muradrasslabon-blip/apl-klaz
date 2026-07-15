package ebk.ui.ces.state;

import io.ktor.http.g0;
import kotlin.h;
import kotlin.j;
import kotlin.k;
import kotlinx.serialization.g;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    private static final h $cachedSerializer$delegate;
    public static final d Companion;
    private final int number;
    public static final e VeryLow = new e("VeryLow", 0, 1);
    public static final e Low = new e("Low", 1, 2);
    public static final e Neutral = new e("Neutral", 2, 3);
    public static final e High = new e("High", 3, 4);
    public static final e VeryHigh = new e("VeryHigh", 4, 5);

    private static final /* synthetic */ e[] $values() {
        return new e[]{VeryLow, Low, Neutral, High, VeryHigh};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = g0.d(eVarArr$values);
        Companion = new d();
        $cachedSerializer$delegate = j.e(k.PUBLICATION, new ebk.ui.bottom_nav.favorites.a(8));
    }

    private e(String str, int i, int i2) {
        this.number = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        e[] eVarArrValues = values();
        eVarArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.ui.ces.state.Score", (Enum[]) eVarArrValues);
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

    public final int getNumber() {
        return this.number;
    }
}
