package ebk.ui.post_ad.drafts;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final o Companion;
    public static final p NEGOTIABLE = new p("NEGOTIABLE", 0);
    public static final p GIVE_AWAY = new p("GIVE_AWAY", 1);
    public static final p FIXED = new p("FIXED", 2);

    private static final /* synthetic */ p[] $values() {
        return new p[]{NEGOTIABLE, GIVE_AWAY, FIXED};
    }

    static {
        p[] pVarArr$values = $values();
        $VALUES = pVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(pVarArr$values);
        Companion = new o();
    }

    private p(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }
}
