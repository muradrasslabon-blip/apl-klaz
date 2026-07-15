package kotlinx.datetime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    public static final t APRIL;
    public static final t AUGUST;
    public static final t DECEMBER;
    public static final t FEBRUARY;
    public static final t JANUARY;
    public static final t JULY;
    public static final t JUNE;
    public static final t MARCH;
    public static final t MAY;
    public static final t NOVEMBER;
    public static final t OCTOBER;
    public static final t SEPTEMBER;

    static {
        t tVar = new t("JANUARY", 0);
        JANUARY = tVar;
        t tVar2 = new t("FEBRUARY", 1);
        FEBRUARY = tVar2;
        t tVar3 = new t("MARCH", 2);
        MARCH = tVar3;
        t tVar4 = new t("APRIL", 3);
        APRIL = tVar4;
        t tVar5 = new t("MAY", 4);
        MAY = tVar5;
        t tVar6 = new t("JUNE", 5);
        JUNE = tVar6;
        t tVar7 = new t("JULY", 6);
        JULY = tVar7;
        t tVar8 = new t("AUGUST", 7);
        AUGUST = tVar8;
        t tVar9 = new t("SEPTEMBER", 8);
        SEPTEMBER = tVar9;
        t tVar10 = new t("OCTOBER", 9);
        OCTOBER = tVar10;
        t tVar11 = new t("NOVEMBER", 10);
        NOVEMBER = tVar11;
        t tVar12 = new t("DECEMBER", 11);
        DECEMBER = tVar12;
        t[] tVarArr = {tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7, tVar8, tVar9, tVar10, tVar11, tVar12};
        $VALUES = tVarArr;
        $ENTRIES = new kotlin.enums.b(tVarArr);
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
