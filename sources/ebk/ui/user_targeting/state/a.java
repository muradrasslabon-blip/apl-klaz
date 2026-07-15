package ebk.ui.user_targeting.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a HOW_IT_WORKS = new a("HOW_IT_WORKS", 0);
    public static final a TYPE_SELECTION = new a("TYPE_SELECTION", 1);
    public static final a FOLLOWER_TARGETING = new a("FOLLOWER_TARGETING", 2);
    public static final a FAVOURITE_TARGETING = new a("FAVOURITE_TARGETING", 3);
    public static final a MESSAGE_INPUT = new a("MESSAGE_INPUT", 4);

    private static final /* synthetic */ a[] $values() {
        return new a[]{HOW_IT_WORKS, TYPE_SELECTION, FOLLOWER_TARGETING, FAVOURITE_TARGETING, MESSAGE_INPUT};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = g0.d(aVarArr$values);
    }

    private a(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
