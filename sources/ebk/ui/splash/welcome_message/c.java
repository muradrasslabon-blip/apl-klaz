package ebk.ui.splash.welcome_message;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final b Companion;
    private final int calendarValue;
    public static final c SUNDAY = new c("SUNDAY", 0, 1);
    public static final c MONDAY = new c("MONDAY", 1, 2);
    public static final c TUESDAY = new c("TUESDAY", 2, 3);
    public static final c WEDNESDAY = new c("WEDNESDAY", 3, 4);
    public static final c THURSDAY = new c("THURSDAY", 4, 5);
    public static final c FRIDAY = new c("FRIDAY", 5, 6);
    public static final c SATURDAY = new c("SATURDAY", 6, 7);

    private static final /* synthetic */ c[] $values() {
        return new c[]{SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = g0.d(cVarArr$values);
        Companion = new b();
    }

    private c(String str, int i, int i2) {
        this.calendarValue = i2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final int getCalendarValue() {
        return this.calendarValue;
    }
}
