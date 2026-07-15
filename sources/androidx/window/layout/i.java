package androidx.window.layout;

import android.graphics.Rect;
import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final androidx.window.core.b a;
    public final float b;

    public i(Rect rect, float f) {
        this.a = new androidx.window.core.b(rect);
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!i.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        i iVar = (i) obj;
        return n.d(this.a, iVar.a) && this.b == iVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowMetrics(_bounds=");
        sb.append(this.a);
        sb.append(", density=");
        return s.t(sb, this.b, ')');
    }

    public i(androidx.window.core.b bVar, float f) {
        this.a = bVar;
        this.b = f;
    }
}
