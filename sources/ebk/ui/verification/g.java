package ebk.ui.verification;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g INTRO = new g("INTRO", 0);
    public static final g ENTER_PHONE_NUMBER = new g("ENTER_PHONE_NUMBER", 1);
    public static final g ENTER_PHONE_NUMBER_DONE = new g("ENTER_PHONE_NUMBER_DONE", 2);
    public static final g ENTER_VERIFICATION_CODE = new g("ENTER_VERIFICATION_CODE", 3);
    public static final g ENTER_VERIFICATION_CODE_BACK = new g("ENTER_VERIFICATION_CODE_BACK", 4);

    private static final /* synthetic */ g[] $values() {
        return new g[]{INTRO, ENTER_PHONE_NUMBER, ENTER_PHONE_NUMBER_DONE, ENTER_VERIFICATION_CODE, ENTER_VERIFICATION_CODE_BACK};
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
