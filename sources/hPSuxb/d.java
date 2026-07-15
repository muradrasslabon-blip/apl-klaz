package hPSuxb;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static int a = 1469;
    public static String b = a.c("Tari^D\tGj{h&@A\u0001RHG@\\\u001bS_\u001a\u001d");

    public static void a(int i, int i2, float[] fArr, float[] fArr2) {
        int i3;
        int i4;
        if (i2 == 1) {
            return;
        }
        int i5 = i2 / 2;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = i + i7;
            float f = fArr[i8];
            float f2 = fArr[((i + i2) - 1) - i7];
            fArr2[i8] = f + f2;
            fArr2[i8 + i5] = (f - f2) / (((float) Math.cos(((((double) i7) + 0.5d) * 3.141592653589793d) / ((double) i2))) * 2.0f);
        }
        a(i, i5, fArr2, fArr);
        int i9 = i + i5;
        a(i9, i5, fArr2, fArr);
        loop1: while (i6 < i5 - 1) {
            int i10 = (i6 * 2) + i;
            int i11 = i + i6;
            fArr[i10] = fArr2[i11];
            int i12 = i11 + i5;
            fArr[i10 + 1] = fArr2[i12] + fArr2[i12 + 1];
            i6++;
            if (a <= 1468) {
                while (true) {
                    int i13 = a;
                    int i14 = i13 + 65;
                    if (i14 == 86) {
                        a = (i13 >> 14) + i13;
                        break loop1;
                    } else if (i14 == 99) {
                        a = (i13 + i13) >> 5;
                        break;
                    } else if (i14 == 135) {
                        break loop1;
                    } else if (i14 == 137) {
                        a = ((i13 >> 124) % 55) + i13;
                    }
                }
                while (true) {
                    a = (a % 114) * 98;
                }
            }
        }
        int i15 = i + i2;
        int i16 = i15 - 2;
        if (a <= 1468) {
            while (true) {
                int i17 = a;
                int i18 = i17 + 117;
                if (i18 != 4) {
                    if (i18 != 130) {
                        if (i18 != 208) {
                            if (i18 == 213) {
                                break;
                            }
                        } else {
                            while (true) {
                                a = b0.j(a, 34, i17, 32);
                            }
                        }
                    } else {
                        while (true) {
                            a = ((a ^ 3710) + i17) % 75;
                        }
                    }
                } else {
                    a = (i17 % 36) % 84;
                    break;
                }
            }
            a = ((a % 17) % 104) ^ 3161;
        }
        fArr[i16] = fArr2[i9 - 1];
        if (a <= 1468) {
            while (true) {
                i3 = a;
                int i19 = i3 + 78;
                if (i19 == 49) {
                    i4 = ((i3 % 26) + i3) >> 118;
                } else {
                    if (i19 == 111) {
                        break;
                    }
                    if (i19 == 160) {
                        i4 = (i3 ^ 5439) % 88;
                    } else if (i19 == 245) {
                        a = (a >> 125) ^ 5196;
                    }
                }
                a = i4;
                a = (a >> 125) ^ 5196;
            }
            a = i3 ^ 6359;
        }
        int i20 = i15 - 1;
        fArr[i20] = fArr2[i20];
    }
}
