package ebk.martech.braze.contentCards.model;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final a Companion;
    private final String rawValue;
    public static final b CAROUSEL = new b("CAROUSEL", 0, "carousel");
    public static final b NOTIFICATION_CENTER = new b("NOTIFICATION_CENTER", 1, "notification_center");

    private static final /* synthetic */ b[] $values() {
        return new b[]{CAROUSEL, NOTIFICATION_CENTER};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = g0.d(bVarArr$values);
        Companion = new a();
    }

    private b(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
