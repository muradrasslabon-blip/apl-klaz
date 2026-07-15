package org.bouncycastle.pqc.legacy.math.linearalgebra;

import androidx.camera.camera2.adapter.b0;
import io.ktor.http.o0;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public int a;
    public int b;

    public final int a(int i) {
        int i2 = (1 << this.a) - 2;
        int i3 = this.b;
        if (i2 != 0) {
            if (i == 0) {
                return 0;
            }
            if (i != 1) {
                if (i2 < 0) {
                    i = a(i);
                    i2 = -i2;
                }
                int iG = 1;
                while (i2 != 0) {
                    if ((i2 & 1) == 1) {
                        iG = o0.g(iG, i, i3);
                    }
                    i = o0.g(i, i, i3);
                    i2 >>>= 1;
                }
                return iG;
            }
        }
        return 1;
    }

    public final boolean b(int i) {
        int i2 = this.a;
        return i2 == 31 ? i >= 0 : i >= 0 && i < (1 << i2);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (this.a == bVar.a && this.b == bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Finite Field GF(2^");
        sb.append(this.a);
        sb.append(") = GF(2)[X]/<");
        int i = this.b;
        if (i == 0) {
            str = "0";
        } else {
            String str2 = ((byte) (i & 1)) == 1 ? "1" : "";
            int i2 = i >>> 1;
            int i3 = 1;
            while (i2 != 0) {
                if (((byte) (i2 & 1)) == 1) {
                    str2 = str2 + "+x^" + i3;
                }
                i2 >>>= 1;
                i3++;
            }
            str = str2;
        }
        return b0.d(str, "> ", sb);
    }
}
