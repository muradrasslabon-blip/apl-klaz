package tSRLqt;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 {
    public static String a = j1.a("\f,4\"\u0004.\f\u0012\u0006\u0004\u0019\u000b\u0003\u001c\u0000\u00062\u001c\u00039,\u001d\u0003\u001f\u0017\b");

    public static String a() {
        long j;
        int i;
        long j2;
        int i2;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i3 = 1;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                j = 2;
                i = 1000000;
                if (i3 >= 1000000) {
                    break;
                }
                if (((4508713 % i3) * 11) % i3 == 0) {
                    i4++;
                }
                if (i3 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis > 2) {
                    break;
                }
                i5++;
                i3++;
            }
            int i6 = i5 / 100;
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            float f = 33.34f;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 1; i9 < 1000000; i9++) {
                f += i9;
                if ((19.239f * f) / 3.56f < 10000.0f) {
                    i7++;
                }
                if (i9 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis2 > 2) {
                    break;
                }
                i8++;
            }
            int i10 = i8 / 100;
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i11 = 0;
            int i12 = 0;
            for (double d = 1.0d; d < 1000000.0d; d += 1.0d) {
                if (Math.sqrt(d) > 30.0d) {
                    i11++;
                }
                if (((int) d) % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis3 > 2) {
                    break;
                }
                i12++;
            }
            int i13 = i11;
            int i14 = i12 / 100;
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            int i15 = 1;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i15 >= i) {
                    j2 = j;
                    i2 = i;
                    break;
                }
                j2 = j;
                i2 = i;
                if (Math.acos(i15 / i) + Math.asin(i15 / i) + Math.atan(i15 / i2) > 1.5d) {
                    i16++;
                }
                if (i15 % 100 == 0 && SystemClock.uptimeMillis() - jUptimeMillis4 > j2) {
                    break;
                }
                i17++;
                i15++;
                j = j2;
                i = i2;
            }
            int i18 = i17 / 100;
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            int i19 = i2;
            int i20 = 0;
            for (int i21 = 1; i21 < i19 && SystemClock.uptimeMillis() - jUptimeMillis5 <= j2; i21++) {
                i20++;
            }
            return i4 + "," + i6 + "," + i7 + "," + i10 + "," + i13 + "," + i14 + "," + i16 + "," + i18 + "," + i20;
        } catch (Exception e) {
            s0.a(e);
            return a;
        }
    }
}
