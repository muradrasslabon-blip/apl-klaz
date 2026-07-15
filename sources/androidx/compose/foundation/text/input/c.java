package androidx.compose.foundation.text.input;

import androidx.camera.camera2.pipe.g1;
import androidx.compose.ui.text.t;
import androidx.compose.ui.text.z0;
import java.util.List;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements CharSequence {
    public final List a;
    public final List b;
    public final CharSequence c;
    public final long d;
    public final z0 e;
    public final kotlin.m f;

    public c(CharSequence charSequence, long j, z0 z0Var, kotlin.m mVar, List list, List list2, int i) {
        z0Var = (i & 4) != 0 ? null : z0Var;
        mVar = (i & 8) != 0 ? null : mVar;
        list = (i & 16) != 0 ? null : list;
        list2 = (i & 32) != 0 ? null : list2;
        this.a = list;
        this.b = list2;
        this.c = charSequence instanceof c ? ((c) charSequence).c : charSequence;
        this.d = t.c(charSequence.length(), j);
        this.e = z0Var != null ? new z0(t.c(charSequence.length(), z0Var.a)) : null;
        this.f = mVar != null ? new kotlin.m(mVar.a, new z0(t.c(charSequence.length(), ((z0) mVar.b).a))) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.c.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (z0.c(this.d, cVar.d) && kotlin.jvm.internal.n.d(this.e, cVar.e) && kotlin.jvm.internal.n.d(this.f, cVar.f) && kotlin.jvm.internal.n.d(this.a, cVar.a)) {
            return w.o(this.c, cVar.c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        int i = z0.c;
        int iA = g1.a(iHashCode, 31, this.d);
        z0 z0Var = this.e;
        int iHashCode2 = (iA + (z0Var != null ? Long.hashCode(z0Var.a) : 0)) * 31;
        kotlin.m mVar = this.f;
        int iHashCode3 = (iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        List list = this.a;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.c.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.c.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.c.toString();
    }
}
