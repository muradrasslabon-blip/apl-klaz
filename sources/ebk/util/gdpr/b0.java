package ebk.util.gdpr;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b0[] $VALUES;
    public static final a0 Companion;
    private final int value;
    public static final b0 UNKNOWN = new b0("UNKNOWN", 0, 0);
    public static final b0 ENABLE = new b0("ENABLE", 1, 1);
    public static final b0 DISABLE = new b0("DISABLE", 2, 2);

    private static final /* synthetic */ b0[] $values() {
        return new b0[]{UNKNOWN, ENABLE, DISABLE};
    }

    static {
        b0[] b0VarArr$values = $values();
        $VALUES = b0VarArr$values;
        $ENTRIES = g0.d(b0VarArr$values);
        Companion = new a0();
    }

    private b0(String str, int i, int i2) {
        this.value = i2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean isDisable() {
        return this == DISABLE;
    }

    public final boolean isEnable() {
        return this == ENABLE;
    }
}
