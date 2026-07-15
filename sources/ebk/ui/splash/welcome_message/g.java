package ebk.ui.splash.welcome_message;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g TIMESLOT = new g("TIMESLOT", 0);
    public static final g WEEKDAY = new g("WEEKDAY", 1);
    public static final g NICE_MESSAGE = new g("NICE_MESSAGE", 2);

    private static final /* synthetic */ g[] $values() {
        return new g[]{TIMESLOT, WEEKDAY, NICE_MESSAGE};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = g0.d(gVarArr$values);
    }

    private g(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
