package androidx.compose.material3.windowsizeclass;

import androidx.compose.ui.unit.f;
import java.util.List;
import java.util.Set;
import kotlin.collections.e0;
import kotlin.collections.t;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparable {
    public static final Set b;
    public static final List c;
    public final int a;

    static {
        int i = 0;
        int i2 = 1;
        int i3 = 2;
        b = t.M(new a[]{new a(i), new a(i2), new a(i3)});
        List listH = w.h(new a(i3), new a(i2), new a(i));
        c = listH;
        e0.y0(listH);
    }

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    public static String a(int i) {
        StringBuilder sb = new StringBuilder("WindowHeightSizeClass.");
        sb.append(i == 0 ? "Compact" : i == 1 ? "Medium" : i == 2 ? "Expanded" : "");
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return f.a(androidx.constraintlayout.compose.a.q(this.a), androidx.constraintlayout.compose.a.q(((a) obj).a));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.a == ((a) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
