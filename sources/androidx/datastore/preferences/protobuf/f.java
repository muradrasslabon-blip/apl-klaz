package androidx.datastore.preferences.protobuf;

import com.amazon.aps.shared.util.APSSharedUtil;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable, Serializable {
    public static final f c = new f(b0.b);
    public static final d d;
    public int a = 0;
    public final byte[] b;

    static {
        d = b.a() ? new d(1) : new d(0);
    }

    public f(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int c(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            com.google.gson.internal.b.v(androidx.appcompat.app.s.m(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            com.google.gson.internal.b.v(androidx.camera.camera2.pipe.g1.m(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        com.google.gson.internal.b.v(androidx.camera.camera2.pipe.g1.m(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static f d(int i, int i2, byte[] bArr) {
        byte[] bArrCopyOfRange;
        c(i, i + i2, bArr.length);
        switch (d.a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2 + i);
                break;
            default:
                bArrCopyOfRange = new byte[i2];
                System.arraycopy(bArr, i, bArrCopyOfRange, 0, i2);
                break;
        }
        return new f(bArrCopyOfRange);
    }

    public byte b(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof f) && size() == ((f) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i = this.a;
            int i2 = fVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > fVar.size()) {
                    com.google.android.exoplayer2.extractor.mp3.c.h(size, size());
                    return false;
                }
                if (size > fVar.size()) {
                    StringBuilder sbZ = androidx.appcompat.app.s.z(size, "Ran off end of other: 0, ", ", ");
                    sbZ.append(fVar.size());
                    throw new IllegalArgumentException(sbZ.toString());
                }
                byte[] bArr = fVar.b;
                int iG = g() + size;
                int iG2 = g();
                int iG3 = fVar.g();
                while (iG2 < iG) {
                    if (this.b[iG2] == bArr[iG3]) {
                        iG2++;
                        iG3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void f(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public int g() {
        return 0;
    }

    public byte h(int i) {
        return this.b[i];
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iG = g();
        int i2 = size;
        for (int i3 = iG; i3 < iG + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this);
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = ebk.data.repository.messagebox.j.a0(this);
        } else {
            int iC = c(0, 47, size());
            strConcat = ebk.data.repository.messagebox.j.a0(iC == 0 ? c : new e(this.b, g(), iC)).concat(APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        return androidx.camera.camera2.adapter.b0.d(strConcat, "\">", androidx.compose.material.c.n("<ByteString@", hexString, " size=", " contents=\"", size));
    }
}
