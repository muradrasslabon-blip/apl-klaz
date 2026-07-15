package ebk.ui.msgbox.messages.entities;

import androidx.appcompat.app.s;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final boolean a;
    public final int b;
    public final List c;

    public b(int i, List list, boolean z) {
        this.a = z;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && n.d(this.c, bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.c(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessagesFullScreenImageScreenStatus(shouldShow=");
        sb.append(this.a);
        sb.append(", initialImageIndex=");
        sb.append(this.b);
        sb.append(", imageUrls=");
        return s.w(sb, this.c, ")");
    }

    public /* synthetic */ b(int i) {
        this(0, g0.a, false);
    }
}
