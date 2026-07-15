package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class jc implements androidx.compose.ui.window.c0 {
    public final int a;
    public final int b;

    public jc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // androidx.compose.ui.window.c0
    public final long a(androidx.compose.ui.unit.k kVar, long j, androidx.compose.ui.unit.m mVar, long j2) {
        int i = this.a;
        if (i == 3) {
            return c(kVar, j2);
        }
        if (i == 4) {
            return d(kVar, j2, j);
        }
        if (i == 1) {
            return b(kVar, j2, j);
        }
        if (i != 2) {
            return i == 5 ? mVar == androidx.compose.ui.unit.m.Ltr ? c(kVar, j2) : d(kVar, j2, j) : i == 6 ? mVar == androidx.compose.ui.unit.m.Ltr ? d(kVar, j2, j) : c(kVar, j2) : b(kVar, j2, j);
        }
        int i2 = (int) (j2 >> 32);
        int iD = ((kVar.d() - i2) / 2) + kVar.a;
        if (iD < 0) {
            iD = kVar.a;
        } else if (iD + i2 > ((int) (j >> 32))) {
            iD = kVar.c - i2;
        }
        int i3 = kVar.d;
        int i4 = this.b;
        int i5 = i3 + i4;
        int i6 = (int) (j2 & 4294967295L);
        if (i5 + i6 > ((int) (j & 4294967295L))) {
            i5 = (kVar.b - i6) - i4;
        }
        return (((long) iD) << 32) | (((long) i5) & 4294967295L);
    }

    public final long b(androidx.compose.ui.unit.k kVar, long j, long j2) {
        int i = (int) (j >> 32);
        int iD = ((kVar.d() - i) / 2) + kVar.a;
        if (iD < 0) {
            iD = kVar.a;
        } else if (iD + i > ((int) (j2 >> 32))) {
            iD = kVar.c - i;
        }
        int i2 = kVar.b - ((int) (j & 4294967295L));
        int i3 = this.b;
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = kVar.d + i3;
        }
        return (((long) iD) << 32) | (((long) i4) & 4294967295L);
    }

    public final long c(androidx.compose.ui.unit.k kVar, long j) {
        int i = kVar.a;
        int i2 = this.b;
        int i3 = i - (((int) (j >> 32)) + i2);
        if (i3 < 0) {
            i3 = kVar.c + i2;
        }
        return (((long) i3) << 32) | (((long) (((kVar.b + kVar.d) - ((int) (j & 4294967295L))) / 2)) & 4294967295L);
    }

    public final long d(androidx.compose.ui.unit.k kVar, long j, long j2) {
        int i = kVar.c;
        int i2 = this.b;
        int i3 = i + i2;
        int i4 = (int) (j >> 32);
        if (i3 + i4 > ((int) (j2 >> 32))) {
            i3 = kVar.a - (i4 + i2);
        }
        return (((long) i3) << 32) | (((long) (((kVar.b + kVar.d) - ((int) (j & 4294967295L))) / 2)) & 4294967295L);
    }
}
