package ebk.ui.home.vm;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e0[] $VALUES;
    public static final e0 ALLOW = new e0("ALLOW", 0);
    public static final e0 DISALLOW = new e0("DISALLOW", 1);

    private static final /* synthetic */ e0[] $values() {
        return new e0[]{ALLOW, DISALLOW};
    }

    static {
        e0[] e0VarArr$values = $values();
        $VALUES = e0VarArr$values;
        $ENTRIES = g0.d(e0VarArr$values);
    }

    private e0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) $VALUES.clone();
    }
}
