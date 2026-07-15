package ebk.ui.bottom_nav;

import androidx.appcompat.app.s;
import java.util.Map;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final boolean a;
    public final Integer b;
    public final Map c;
    public final boolean d;

    public h(boolean z, Integer num, Map map, boolean z2) {
        map.getClass();
        this.a = z;
        this.b = num;
        this.c = map;
        this.d = z2;
    }

    public static h a(h hVar, boolean z, Integer num, Map map, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = hVar.a;
        }
        if ((i & 2) != 0) {
            num = hVar.b;
        }
        if ((i & 4) != 0) {
            map = hVar.c;
        }
        if ((i & 8) != 0) {
            z2 = hVar.d;
        }
        hVar.getClass();
        map.getClass();
        return new h(z, num, map, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && n.d(this.b, hVar.b) && n.d(this.c, hVar.c) && this.d == hVar.d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.d) + s.f((iHashCode + (num == null ? 0 : num.hashCode())) * 31, this.c, 31);
    }

    public final String toString() {
        return "BottomNavViewState(handleClicksInViewModel=" + this.a + ", currentTabId=" + this.b + ", badgesStatus=" + this.c + ", showSplashScreen=" + this.d + ")";
    }
}
