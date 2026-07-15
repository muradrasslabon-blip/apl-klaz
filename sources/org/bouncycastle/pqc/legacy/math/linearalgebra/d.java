package org.bouncycastle.pqc.legacy.math.linearalgebra;

import androidx.camera.camera2.pipe.g1;
import io.ktor.http.i0;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public int[] a;

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return i0.d(this.a, ((d) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ iArr[length];
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = this.a;
        sb.append(iArr[0]);
        String string = sb.toString();
        for (int i = 1; i < iArr.length; i++) {
            StringBuilder sbV = g1.v(string, ", ");
            sbV.append(iArr[i]);
            string = sbV.toString();
        }
        return string.concat("]");
    }
}
