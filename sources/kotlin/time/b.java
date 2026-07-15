package kotlin.time;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import io.ktor.util.r;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Comparable {
    public static final p b = new p(1);
    public static final long c = k.c(4611686018427387903L);
    public static final long d = k.c(-4611686018427387903L);
    public static final long e = 9223372036854759646L;
    public final long a;

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jA = k.a(j, j3);
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return k.c(jA);
        }
        long j4 = ((jA * 1000000) + (j2 - (j3 * 1000000))) << 1;
        int i = c.a;
        return j4;
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strP = x.P(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strP.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strP.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strP, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strP, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return kotlin.jvm.internal.n.f(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || f(j)) ? h(j, e.MILLISECONDS) : j >> 1;
    }

    public static final int e(long j) {
        if (f(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final boolean f(long j) {
        return j == c || j == d;
    }

    public static final long g(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
                return k.c(j3 / 1000000);
            }
            long j4 = j3 << 1;
            int i2 = c.a;
            return j4;
        }
        long jA = k.a(j >> 1, j2 >> 1);
        if (jA == 9223372036854759646L) {
            com.google.gson.internal.b.n("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jA == 4611686018427387903L || jA == -4611686018427387903L) {
            return k.c(jA);
        }
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return k.c(r.f(jA, -4611686018427387903L, 4611686018427387903L));
        }
        long j5 = (jA * 1000000) << 1;
        int i3 = c.a;
        return j5;
    }

    public static final long h(long j, e eVar) {
        eVar.getClass();
        if (j == c) {
            return Long.MAX_VALUE;
        }
        if (j == d) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        e eVar2 = (((int) j) & 1) == 0 ? e.NANOSECONDS : e.MILLISECONDS;
        eVar2.getClass();
        return eVar.a().convert(j2, eVar2.a());
    }

    public static final long i(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = c.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.a, ((b) obj).a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.a == ((b) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long jI = this.a;
        if (jI == 0) {
            return "0s";
        }
        if (jI == c) {
            return "Infinity";
        }
        if (jI == d) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = jI < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (jI < 0) {
            jI = i(jI);
        }
        long jH = h(jI, e.DAYS);
        int iH = f(jI) ? 0 : (int) (h(jI, e.HOURS) % 24);
        int iH2 = f(jI) ? 0 : (int) (h(jI, e.MINUTES) % 60);
        int iH3 = f(jI) ? 0 : (int) (h(jI, e.SECONDS) % 60);
        int iE = e(jI);
        boolean z2 = jH != 0;
        boolean z3 = iH != 0;
        boolean z4 = iH2 != 0;
        boolean z5 = (iH3 == 0 && iE == 0) ? false : true;
        if (z2) {
            sb.append(jH);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iH);
            sb.append('h');
            i = i2;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iH2);
            sb.append('m');
            i = i3;
        }
        if (z5) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iH3 != 0 || z2 || z3 || z4) {
                b(sb, iH3, iE, 9, ApsMetricsDataMap.APSMETRICS_FIELD_SDK, false);
            } else if (iE >= 1000000) {
                b(sb, iE / 1000000, iE % 1000000, 6, "ms", false);
            } else if (iE >= 1000) {
                b(sb, iE / 1000, iE % 1000, 3, "us", false);
            } else {
                sb.append(iE);
                sb.append("ns");
            }
            i = i4;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
