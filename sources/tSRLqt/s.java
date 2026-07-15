package tSRLqt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public static final s BMP;
    public static final s CPR;
    public static int EIa = 8151;
    private static final /* synthetic */ s[] NTHfZX;

    static {
        s sVar = new s(j1.a("cPH"), 0);
        BMP = sVar;
        s sVar2 = new s(j1.a("bMJ"), 1);
        CPR = sVar2;
        NTHfZX = new s[]{sVar, sVar2};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) NTHfZX.clone();
    }
}
