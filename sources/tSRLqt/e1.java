package tSRLqt;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class e1 {
    public static final /* synthetic */ int[] a;

    static {
        r.ILN = 3984;
        r.tBn = 3574;
        int[] iArr = new int[r.values().length];
        a = iArr;
        try {
            iArr[r.COMPLETE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[r.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[r.TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
