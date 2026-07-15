package ebk.ui.category.category_bottom_sheet.state;

import androidx.appcompat.app.s;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public final int a;
    public final List b;
    public final Map c;
    public final List d;
    public final boolean e;
    public final l f;
    public final boolean g;

    public i(int i, List list, Map map, List list2, boolean z, l lVar, boolean z2) {
        list2.getClass();
        lVar.getClass();
        this.a = i;
        this.b = list;
        this.c = map;
        this.d = list2;
        this.e = z;
        this.f = lVar;
        this.g = z2;
    }

    public static i a(i iVar, int i, LinkedHashMap linkedHashMap, List list, boolean z, l lVar, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            i = iVar.a;
        }
        int i3 = i;
        List list2 = iVar.b;
        Map map = linkedHashMap;
        if ((i2 & 4) != 0) {
            map = iVar.c;
        }
        Map map2 = map;
        if ((i2 & 8) != 0) {
            list = iVar.d;
        }
        List list3 = list;
        if ((i2 & 16) != 0) {
            z = iVar.e;
        }
        boolean z3 = z;
        if ((i2 & 32) != 0) {
            lVar = iVar.f;
        }
        l lVar2 = lVar;
        if ((i2 & 64) != 0) {
            z2 = iVar.g;
        }
        iVar.getClass();
        list3.getClass();
        lVar2.getClass();
        return new i(i3, list2, map2, list3, z3, lVar2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b.equals(iVar.b) && n.d(this.c, iVar.c) && n.d(this.d, iVar.d) && this.e == iVar.e && this.f == iVar.f && this.g == iVar.g;
    }

    public final int hashCode() {
        int iD = s.d(Integer.hashCode(this.a) * 31, 31, this.b);
        Map map = this.c;
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + s.e(s.d((iD + (map == null ? 0 : map.hashCode())) * 31, 31, this.d), 31, this.e)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CategoryBottomSheetModelState(currentKeysIndex=");
        sb.append(this.a);
        sb.append(", categoriesKeys=");
        sb.append(this.b);
        sb.append(", categoriesTree=");
        sb.append(this.c);
        sb.append(", titles=");
        sb.append(this.d);
        sb.append(", isLoading=");
        sb.append(this.e);
        sb.append(", transitionDirection=");
        sb.append(this.f);
        sb.append(", isBuyerFlowExtensionEnabled=");
        return s.y(sb, this.g, ")");
    }
}
