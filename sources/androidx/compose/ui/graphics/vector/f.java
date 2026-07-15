package androidx.compose.ui.graphics.vector;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static int k;
    public static final com.google.firebase.heartbeatinfo.e l = new com.google.firebase.heartbeatinfo.e(5);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final f0 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public f(String str, float f, float f2, float f3, float f4, f0 f0Var, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f0Var;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.n.d(this.a, fVar.a) && androidx.compose.ui.unit.f.b(this.b, fVar.b) && androidx.compose.ui.unit.f.b(this.c, fVar.c) && this.d == fVar.d && this.e == fVar.e && this.f.equals(fVar.f) && androidx.compose.ui.graphics.w.c(this.g, fVar.g) && this.h == fVar.h && this.i == fVar.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + androidx.appcompat.app.s.b(this.e, androidx.appcompat.app.s.b(this.d, androidx.appcompat.app.s.b(this.c, androidx.appcompat.app.s.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = androidx.compose.ui.graphics.w.k;
        return Boolean.hashCode(this.i) + androidx.appcompat.app.s.c(this.h, g1.a(iHashCode, 31, this.g), 31);
    }
}
