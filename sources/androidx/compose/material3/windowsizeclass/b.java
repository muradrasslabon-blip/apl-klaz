package androidx.compose.material3.windowsizeclass;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final int a;
    public final int b;

    public b(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            int i = bVar.a;
            Set set = c.b;
            if (this.a == i) {
                int i2 = bVar.b;
                Set set2 = a.b;
                if (this.b == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Set set = c.b;
        int iHashCode = Integer.hashCode(this.a) * 31;
        Set set2 = a.b;
        return Integer.hashCode(this.b) + iHashCode;
    }

    public final String toString() {
        return "WindowSizeClass(" + ((Object) c.a(this.a)) + ", " + ((Object) a.a(this.b)) + ')';
    }
}
