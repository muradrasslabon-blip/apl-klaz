package androidx.compose.ui.input.pointer.util;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final /* synthetic */ int a;
    public int b;
    public long[] c;

    public b(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = new long[32];
                break;
        }
    }

    public final void a(long j) {
        switch (this.a) {
            case 0:
                if (!b(j)) {
                    int i = this.b;
                    long[] jArrCopyOf = this.c;
                    if (i >= jArrCopyOf.length) {
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length * 2));
                        this.c = jArrCopyOf;
                    }
                    jArrCopyOf[i] = j;
                    if (i >= this.b) {
                        this.b = i + 1;
                    }
                }
                break;
            default:
                int i2 = this.b;
                long[] jArr = this.c;
                if (i2 == jArr.length) {
                    this.c = Arrays.copyOf(jArr, i2 * 2);
                }
                long[] jArr2 = this.c;
                int i3 = this.b;
                this.b = i3 + 1;
                jArr2[i3] = j;
                break;
        }
    }

    public boolean b(long j) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.c[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public long c(int i) {
        if (i >= 0 && i < this.b) {
            return this.c[i];
        }
        int i2 = this.b;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Invalid index ");
        sb.append(i);
        sb.append(", size is ");
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public void d(long j) {
        int i = this.b;
        int i2 = 0;
        while (i2 < i) {
            if (j == this.c[i2]) {
                int i3 = this.b - 1;
                while (i2 < i3) {
                    long[] jArr = this.c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.b--;
                return;
            }
            i2++;
        }
    }
}
