package kotlinx.datetime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k FRIDAY;
    public static final k MONDAY;
    public static final k SATURDAY;
    public static final k SUNDAY;
    public static final k THURSDAY;
    public static final k TUESDAY;
    public static final k WEDNESDAY;

    static {
        k kVar = new k("MONDAY", 0);
        MONDAY = kVar;
        k kVar2 = new k("TUESDAY", 1);
        TUESDAY = kVar2;
        k kVar3 = new k("WEDNESDAY", 2);
        WEDNESDAY = kVar3;
        k kVar4 = new k("THURSDAY", 3);
        THURSDAY = kVar4;
        k kVar5 = new k("FRIDAY", 4);
        FRIDAY = kVar5;
        k kVar6 = new k("SATURDAY", 5);
        SATURDAY = kVar6;
        k kVar7 = new k("SUNDAY", 6);
        SUNDAY = kVar7;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7};
        $VALUES = kVarArr;
        $ENTRIES = new kotlin.enums.b(kVarArr);
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
