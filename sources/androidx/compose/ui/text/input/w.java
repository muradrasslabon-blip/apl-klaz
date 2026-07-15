package androidx.compose.ui.text.input;

import androidx.camera.camera2.pipe.g1;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.q0;
import androidx.compose.ui.text.z0;
import com.confiant.android.sdk.h5;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final h5 d = new h5(14, new k0(14, 0), new q0(5));
    public final androidx.compose.ui.text.h a;
    public final long b;
    public final z0 c;

    public w(androidx.compose.ui.text.h hVar, long j, z0 z0Var) {
        z0 z0Var2;
        this.a = hVar;
        this.b = androidx.compose.ui.text.t.c(hVar.b.length(), j);
        if (z0Var != null) {
            z0Var2 = new z0(androidx.compose.ui.text.t.c(hVar.b.length(), z0Var.a));
        } else {
            z0Var2 = null;
        }
        this.c = z0Var2;
    }

    public static w a(w wVar, androidx.compose.ui.text.h hVar, long j, int i) {
        if ((i & 1) != 0) {
            hVar = wVar.a;
        }
        if ((i & 2) != 0) {
            j = wVar.b;
        }
        z0 z0Var = (i & 4) != 0 ? wVar.c : null;
        wVar.getClass();
        return new w(hVar, j, z0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return z0.c(this.b, wVar.b) && kotlin.jvm.internal.n.d(this.c, wVar.c) && kotlin.jvm.internal.n.d(this.a, wVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = z0.c;
        int iA = g1.a(iHashCode, 31, this.b);
        z0 z0Var = this.c;
        return iA + (z0Var != null ? Long.hashCode(z0Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) z0.i(this.b)) + ", composition=" + this.c + ')';
    }

    public w(String str, long j, int i) {
        this(new androidx.compose.ui.text.h((i & 1) != 0 ? "" : str), (i & 2) != 0 ? z0.b : j, (z0) null);
    }
}
