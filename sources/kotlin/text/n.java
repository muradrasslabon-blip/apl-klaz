package kotlin.text;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n CANON_EQ;
    public static final n COMMENTS;
    public static final n DOT_MATCHES_ALL;
    public static final n IGNORE_CASE;
    public static final n LITERAL;
    public static final n MULTILINE;
    public static final n UNIX_LINES;
    private final int mask;
    private final int value;

    static {
        n nVar = new n("IGNORE_CASE", 0, 2);
        IGNORE_CASE = nVar;
        n nVar2 = new n("MULTILINE", 1, 8);
        MULTILINE = nVar2;
        n nVar3 = new n("LITERAL", 2, 16);
        LITERAL = nVar3;
        n nVar4 = new n("UNIX_LINES", 3, 1);
        UNIX_LINES = nVar4;
        n nVar5 = new n("COMMENTS", 4, 4);
        COMMENTS = nVar5;
        n nVar6 = new n("DOT_MATCHES_ALL", 5, 32);
        DOT_MATCHES_ALL = nVar6;
        n nVar7 = new n("CANON_EQ", 6, UserVerificationMethods.USER_VERIFY_PATTERN);
        CANON_EQ = nVar7;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7};
        $VALUES = nVarArr;
        $ENTRIES = new kotlin.enums.b(nVarArr);
    }

    public n(String str, int i, int i2) {
        this.value = i2;
        this.mask = i2;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}
