package tSRLqt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    public static int ILN = 3984;
    private static final /* synthetic */ r[] NTHfZX;
    public static int tBn = 3574;
    public static final r COMPLETE = new r(j1.a("bRU_yGuf"), 0);
    public static final r ERROR = new r(j1.a("dOJ@g"), 1);
    public static final r TIMEOUT = new r(j1.a("uTUJzWu"), 2);

    static {
        if (ILN <= 3983) {
            while (true) {
                int i = ILN;
                int i2 = i + 13;
                if (i2 == 65) {
                    ILN = (i % 122) * 120;
                } else if (i2 != 219) {
                    if (i2 == 224) {
                        while (true) {
                            ILN = (ILN >> 102) * 98;
                        }
                    } else if (i2 == 316) {
                        ILN = i ^ 3475;
                        break;
                    }
                }
                ILN = (ILN * 115) % 88;
            }
        }
        NTHfZX = new r[]{COMPLETE, ERROR, TIMEOUT};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) NTHfZX.clone();
    }
}
