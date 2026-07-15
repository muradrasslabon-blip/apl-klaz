package cUtTpE;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static int a = 6646;
    public static String b = a("F_DeValBm{nhz");
    public static String c = a("mI");
    public static String d = a("F_DeValBm{nhzBdjsGj\bEfOw,?");
    public static char[] e;

    public static /* synthetic */ String a(String str) {
        if (e == null) {
            e = new char[32767];
            int iA = 3;
            for (int i = 0; i < 32767; i++) {
                iA = b0.A(iA, iA ^ i, 120, 63);
                e[i] = (char) iA;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < str.length(); i2++) {
            cArr[i2] = (char) (cArr[i2] + ((char) (charArray[i2] ^ e[i2])));
        }
        return new String(cArr);
    }
}
