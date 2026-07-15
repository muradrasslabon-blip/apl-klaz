package hPSuxb;

import android.util.Pair;
import androidx.camera.camera2.adapter.b0;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static int a = 8927;
    public static int b = 6071;
    public static String c = a.c("\\ghKDOFNvf{");
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    public static String i;

    static {
        a.c("1(<mXO\u0001");
        d = a.c("^eubOH\tCq(XEv\u0004QPHS@]HUW]\u0015\u0018");
        e = a.c("(?");
        f = a.c("Qj\u007faX^LIk(ocLWNP\u0007TDZZ");
        g = a.c("*?9 \u0018J\u0012\u000f1:z=\u0007@\u001a\u0007T");
        h = a.c("\"$");
        a.c("1(<cCB\u0001");
        a.c("\\a\u007faNIM\u0010?KscD\f");
        a.c("1(<cKT\u0001");
        i = a.c(")?9 \u0018J\u0012\u000f1:z=\u0007\n\u0013D\u001c\u0015A\u0015\u001eO");
    }

    public static IeltIF.b a(float[] fArr) {
        Pair pairD = d(fArr);
        float fFloatValue = ((Float) pairD.first).floatValue();
        float fFloatValue2 = ((Float) pairD.second).floatValue();
        String strB = b.b(a.b(fArr, fFloatValue, fFloatValue2));
        int length = strB.length();
        long jA = b.a(strB);
        float fE = e(fFloatValue);
        float fE2 = e(fFloatValue2);
        return new IeltIF.b(String.format(Locale.US, g, Float.valueOf(fE), Float.valueOf(fE2), Long.valueOf(jA), strB), Integer.valueOf(length), Long.valueOf(((long) Math.round((fE2 * 100.0f) + (fE * 100.0f))) + jA));
    }

    public static IeltIF.b b(float[] fArr, float f2) {
        int i2 = d.a;
        int length = fArr.length;
        if (Integer.bitCount(length) != 1) {
            com.google.gson.internal.b.n(d.b);
            return null;
        }
        d.a(0, length, fArr, new float[length]);
        int length2 = fArr.length;
        Float[] fArr2 = new Float[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            fArr2[i3] = Float.valueOf(Math.abs(fArr[i3]));
        }
        Arrays.sort(fArr2);
        float fFloatValue = fArr2[(int) Math.floor((length2 - 1) * f2)].floatValue();
        for (int i4 = 0; i4 < length2; i4++) {
            if (Math.abs(fArr[i4]) < fFloatValue) {
                fArr[i4] = 0.0f;
            }
        }
        float f3 = fArr[0];
        float[] fArr3 = new float[fArr.length - 1];
        System.arraycopy(fArr, 1, fArr3, 0, fArr.length - 1);
        Pair pairD = d(fArr3);
        float fFloatValue2 = ((Float) pairD.first).floatValue();
        float fFloatValue3 = ((Float) pairD.second).floatValue();
        String strB = b.b(a.b(fArr3, fFloatValue2, fFloatValue3));
        int length3 = strB.length();
        long jA = b.a(strB);
        float fE = e(fFloatValue2);
        float fE2 = e(fFloatValue3);
        float fE3 = e(f3);
        return new IeltIF.b(String.format(Locale.US, i, Float.valueOf(fE), Float.valueOf(fE2), Float.valueOf(fE3), Long.valueOf(jA), strB), Integer.valueOf(length3), Long.valueOf(((long) Math.round((fE3 * 100.0f) + (fE2 * 100.0f) + (fE * 100.0f))) + jA));
    }

    public static Pair c(float[] fArr, float f2) {
        String strD;
        long jLongValue;
        String str = "";
        String strD2 = f;
        long j = 0;
        try {
            float[] fArr2 = new float[fArr.length];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            IeltIF.b bVarA = a(fArr);
            int iIntValue = ((Integer) bVarA.b).intValue();
            IeltIF.b bVarB = b(fArr2, f2);
            if (iIntValue - ((Integer) bVarB.b).intValue() < 20) {
                strD = (String) bVarA.a;
                try {
                    jLongValue = bVarA.c.longValue();
                } catch (Exception e2) {
                    e = e2;
                    str = strD;
                    String message = e.getMessage();
                    IeltIF.a.c(c, b0.d(d, message, new StringBuilder()), new Throwable[0]);
                    strD2 = b0.d(h, message, b0.f(strD2));
                    strD = str;
                    jLongValue = 0;
                }
            } else {
                String str2 = (String) bVarB.a;
                try {
                    jLongValue = bVarB.c.longValue();
                    strD = str2;
                } catch (Exception e3) {
                    str = str2;
                    e = e3;
                    String message2 = e.getMessage();
                    IeltIF.a.c(c, b0.d(d, message2, new StringBuilder()), new Throwable[0]);
                    strD2 = b0.d(h, message2, b0.f(strD2));
                    strD = str;
                    jLongValue = 0;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
        if (strD.isEmpty()) {
            IeltIF.a.c(c, strD2, new Throwable[0]);
            strD = b0.d(e, strD2, new StringBuilder());
        } else {
            j = jLongValue;
        }
        return new Pair(strD, Long.valueOf(j));
    }

    public static Pair d(float[] fArr) {
        int i2;
        int i3;
        int i4 = 0;
        float f2 = fArr[0];
        int length = fArr.length;
        float f3 = f2;
        loop0: while (i4 < length) {
            float f4 = fArr[i4];
            if (f4 < f2) {
                if ((b ^ 6071) != 0) {
                    while (true) {
                        int i5 = b;
                        int i6 = i5 + 39;
                        if (i6 == 88) {
                            b = (i5 ^ 1136) + i5;
                            if (a <= 8926) {
                                while (true) {
                                    i3 = a;
                                    int i7 = i3 + 52;
                                    if (i7 != 86) {
                                        if (i7 == 97) {
                                            a = ((i3 ^ 1786) + i3) % 90;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                while (true) {
                                    a = (a % 41) + i3;
                                }
                            }
                        } else if (i6 == 133) {
                            b = ((i5 * 126) + i5) >> 82;
                            break;
                        }
                    }
                }
                f2 = f4;
            } else if (f4 > f3) {
                if ((a ^ 8927) != 0) {
                    while (a + 65 != 92) {
                    }
                    while (true) {
                        a = (a ^ 1335) * 6231;
                    }
                } else {
                    f3 = f4;
                }
            }
            i4++;
            if ((a ^ 8927) != 0) {
                while (true) {
                    i2 = a;
                    int i8 = i2 + 78;
                    if (i8 == 54) {
                        a = (i2 ^ 1542) + i2;
                    } else {
                        if (i8 == 232) {
                            a = (i2 % 53) * 330;
                            break;
                        }
                        if (i8 == 286) {
                            a = ((i2 >> 51) % 119) * 47;
                            break loop0;
                        }
                        if (i8 == 364) {
                            break loop0;
                        }
                    }
                }
                while (true) {
                    a = (a >> 12) + i2;
                }
            }
        }
        return new Pair(Float.valueOf(f2), Float.valueOf(f3));
    }

    public static float e(float f2) {
        return Math.round(f2 * 100.0f) / 100.0f;
    }
}
