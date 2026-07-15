package kotlin.time;

import androidx.camera.camera2.adapter.b0;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Comparable, Serializable {
    public static final g c = new g(-31557014167219200L, 0);
    public static final g d = new g(31556889864403199L, 999999999);
    public final long a;
    public final int b;

    public g(long j, int i) {
        this.a = j;
        this.b = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            com.google.gson.internal.b.n("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        int iF = kotlin.jvm.internal.n.f(this.a, gVar.a);
        return iF != 0 ? iF : kotlin.jvm.internal.n.e(this.b, gVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a == gVar.a && this.b == gVar.b;
    }

    public final int hashCode() {
        return (this.b * 51) + Long.hashCode(this.a);
    }

    public final String toString() {
        long j;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        long j2 = this.a;
        long j3 = j2 / 86400;
        if ((j2 ^ 86400) < 0 && j3 * 86400 != j2) {
            j3--;
        }
        long j4 = j2 % 86400;
        int i = (int) (j4 + (86400 & (((j4 ^ 86400) & ((-j4) | j4)) >> 63)));
        long j5 = 719468 + j3;
        if (j5 < 0) {
            long j6 = ((j3 + 719469) / 146097) - 1;
            j = j6 * 400;
            j5 += (-j6) * 146097;
        } else {
            j = 0;
        }
        long j7 = ((400 * j5) + 591) / 146097;
        long j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        if (j8 < 0) {
            j7--;
            j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        }
        int i2 = (int) j8;
        int i3 = ((i2 * 5) + 2) / 153;
        int iS = b0.s(i3, 2, 12, 1);
        int i4 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        int i5 = (int) (j7 + j + ((long) (i3 / 10)));
        int i6 = i / 3600;
        int i7 = i - (i6 * 3600);
        int i8 = i7 / 60;
        int i9 = i7 - (i8 * 60);
        int i10 = 0;
        if (Math.abs(i5) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i5 >= 0) {
                sb2.append(i5 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i5 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i5 >= 10000) {
                sb.append('+');
            }
            sb.append(i5);
        }
        sb.append('-');
        k.d(sb, sb, iS);
        sb.append('-');
        k.d(sb, sb, i4);
        sb.append('T');
        k.d(sb, sb, i6);
        sb.append(':');
        k.d(sb, sb, i8);
        sb.append(':');
        k.d(sb, sb, i9);
        int i11 = this.b;
        if (i11 != 0) {
            sb.append('.');
            while (true) {
                int i12 = i10 + 1;
                iArr = k.a;
                if (i11 % iArr[i12] != 0) {
                    break;
                }
                i10 = i12;
            }
            int i13 = i10 - (i10 % 3);
            String strValueOf = String.valueOf((i11 / iArr[i13]) + iArr[9 - i13]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }
}
