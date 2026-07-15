package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements d {
    @Override // androidx.compose.foundation.lazy.grid.d
    public final ArrayList a(androidx.compose.ui.unit.c cVar, int i, int i2) {
        int iX = cVar.X(48.0f);
        int i3 = iX + i2;
        int i4 = i2 + i;
        if (i3 >= i4) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(Integer.valueOf(i));
            return arrayList;
        }
        int i5 = i4 / i3;
        ArrayList arrayList2 = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            arrayList2.add(Integer.valueOf(iX));
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && androidx.compose.ui.unit.f.b(48.0f, 48.0f);
    }

    public final int hashCode() {
        return Float.hashCode(48.0f);
    }
}
