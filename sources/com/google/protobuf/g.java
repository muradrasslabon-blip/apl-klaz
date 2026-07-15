package com.google.protobuf;

import com.amazon.aps.shared.util.APSSharedUtil;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g implements Iterable, Serializable {
    public static final f b = new f(g0.b);
    public static final d c;
    public int a;

    static {
        c = c.a() ? new d(1) : new d(0);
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

    public abstract byte b(int i);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        f fVar = (f) this;
        int iD = fVar.d();
        int i2 = size;
        for (int i3 = iD; i3 < iD + size; i3++) {
            i2 = (i2 * 31) + fVar.d[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = y1.b(this);
        } else {
            f fVar = (f) this;
            int iC = c(0, 47, fVar.size());
            strConcat = y1.b(iC == 0 ? b : new e(fVar.d, fVar.d(), iC)).concat(APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        return androidx.camera.camera2.adapter.b0.d(strConcat, "\">", androidx.compose.material.c.n("<ByteString@", hexString, " size=", " contents=\"", size));
    }
}
