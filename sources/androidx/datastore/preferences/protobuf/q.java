package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class q {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[u1.values().length];
        b = iArr;
        try {
            iArr[u1.DOUBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[u1.FLOAT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[u1.INT64.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[u1.UINT64.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[u1.INT32.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            b[u1.FIXED64.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            b[u1.FIXED32.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            b[u1.BOOL.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            b[u1.GROUP.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            b[u1.MESSAGE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            b[u1.STRING.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            b[u1.BYTES.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            b[u1.UINT32.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            b[u1.SFIXED32.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            b[u1.SFIXED64.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            b[u1.SINT32.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            b[u1.SINT64.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            b[u1.ENUM.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        int[] iArr2 = new int[v1.values().length];
        a = iArr2;
        try {
            iArr2[v1.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            a[v1.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            a[v1.FLOAT.ordinal()] = 3;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            a[v1.DOUBLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            a[v1.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            a[v1.STRING.ordinal()] = 6;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            a[v1.BYTE_STRING.ordinal()] = 7;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            a[v1.ENUM.ordinal()] = 8;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            a[v1.MESSAGE.ordinal()] = 9;
        } catch (NoSuchFieldError unused27) {
        }
    }
}
