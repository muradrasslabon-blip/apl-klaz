package ebk.ui.category.category_picker.state;

import androidx.appcompat.app.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final ebk.ui.category.category_picker.entities.e a;
    public final boolean b;
    public final int c;
    public final List d;
    public final Map e;

    public a(ebk.ui.category.category_picker.entities.e eVar, boolean z, int i, List list, Map map) {
        eVar.getClass();
        this.a = eVar;
        this.b = z;
        this.c = i;
        this.d = list;
        this.e = map;
    }

    public static a a(a aVar, ebk.ui.category.category_picker.entities.e eVar, boolean z, int i, LinkedHashMap linkedHashMap, int i2) {
        if ((i2 & 1) != 0) {
            eVar = aVar.a;
        }
        ebk.ui.category.category_picker.entities.e eVar2 = eVar;
        if ((i2 & 2) != 0) {
            z = aVar.b;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            i = aVar.c;
        }
        int i3 = i;
        List list = aVar.d;
        Map map = linkedHashMap;
        if ((i2 & 16) != 0) {
            map = aVar.e;
        }
        aVar.getClass();
        eVar2.getClass();
        return new a(eVar2, z2, i3, list, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d.equals(aVar.d) && n.d(this.e, aVar.e);
    }

    public final int hashCode() {
        int iD = s.d(s.c(this.c, s.e(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
        Map map = this.e;
        return iD + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "CategoryPickerModelState(origin=" + this.a + ", isLoading=" + this.b + ", currentKeysIndex=" + this.c + ", categoriesKeys=" + this.d + ", categoriesTree=" + this.e + ")";
    }
}
