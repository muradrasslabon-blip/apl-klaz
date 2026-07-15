package hPSuxb;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static char[] a;

    static {
        c("0aq~^U\u0000");
        c("=*.h");
        c("0jibF\u0005");
    }

    public static long a(long j) {
        if (j == 0) {
            return 0L;
        }
        long j2 = j | (j >>> 1);
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        return j6 - (j6 >>> 1);
    }

    public static String b(float[] fArr, float f, float f2) {
        int length = fArr.length;
        StringBuilder sb = new StringBuilder();
        float f3 = (f2 - f) / 60.0f;
        for (int i = 0; i < length; i++) {
            char cFloor = (char) (((int) Math.floor((fArr[i] - f) / f3)) + 65);
            if (fArr[i] == f2) {
                cFloor = '}';
            }
            if (cFloor == '\\') {
                cFloor = '.';
            } else if (cFloor == '.') {
                cFloor = '\\';
            }
            sb.append(cFloor);
        }
        return sb.toString();
    }

    public static /* synthetic */ String c(String str) {
        if (a == null) {
            a = new char[32767];
            int iA = 3;
            for (int i = 0; i < 32767; i++) {
                iA = b0.A(iA, iA ^ i, 81, 63);
                a[i] = (char) iA;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < str.length(); i2++) {
            cArr[i2] = (char) (cArr[i2] + ((char) (charArray[i2] ^ a[i2])));
        }
        return new String(cArr);
    }
}
