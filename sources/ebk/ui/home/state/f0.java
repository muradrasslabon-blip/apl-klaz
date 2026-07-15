package ebk.ui.home.state;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f0[] $VALUES;
    public static final f0 Tall = new f0("Tall", 0);
    public static final f0 Wide = new f0("Wide", 1);
    public static final f0 Square = new f0("Square", 2);

    private static final /* synthetic */ f0[] $values() {
        return new f0[]{Tall, Wide, Square};
    }

    static {
        f0[] f0VarArr$values = $values();
        $VALUES = f0VarArr$values;
        $ENTRIES = g0.d(f0VarArr$values);
    }

    private f0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) $VALUES.clone();
    }
}
