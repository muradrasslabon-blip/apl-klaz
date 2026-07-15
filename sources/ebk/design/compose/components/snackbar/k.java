package ebk.design.compose.components.snackbar;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k Neutral = new k("Neutral", 0);
    public static final k Info = new k("Info", 1);
    public static final k Success = new k("Success", 2);
    public static final k Urgent = new k("Urgent", 3);
    public static final k Error = new k("Error", 4);

    private static final /* synthetic */ k[] $values() {
        return new k[]{Neutral, Info, Success, Urgent, Error};
    }

    static {
        k[] kVarArr$values = $values();
        $VALUES = kVarArr$values;
        $ENTRIES = g0.d(kVarArr$values);
    }

    private k(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
