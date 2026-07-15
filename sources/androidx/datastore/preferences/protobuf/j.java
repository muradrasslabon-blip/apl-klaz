package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[u1.values().length];
        a = iArr;
        try {
            iArr[u1.BOOL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[u1.BYTES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[u1.DOUBLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[u1.ENUM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[u1.FIXED32.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[u1.FIXED64.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[u1.FLOAT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[u1.INT32.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[u1.INT64.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[u1.MESSAGE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[u1.SFIXED32.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            a[u1.SFIXED64.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            a[u1.SINT32.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            a[u1.SINT64.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            a[u1.STRING.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            a[u1.UINT32.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            a[u1.UINT64.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
    }
}
