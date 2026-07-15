package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.ui.window.c0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements c0 {
    public final androidx.compose.foundation.contextmenu.k a;
    public androidx.compose.ui.unit.l b;
    public androidx.compose.ui.unit.m c;
    public androidx.compose.ui.unit.l d;
    public androidx.compose.ui.unit.j e;

    public n(androidx.compose.foundation.contextmenu.k kVar) {
        this.a = kVar;
    }

    @Override // androidx.compose.ui.window.c0
    public final long a(androidx.compose.ui.unit.k kVar, long j, androidx.compose.ui.unit.m mVar, long j2) {
        androidx.compose.ui.unit.j jVar = this.e;
        if (jVar != null) {
            androidx.compose.ui.unit.l lVar = this.b;
            if ((lVar == null ? false : androidx.compose.ui.unit.l.a(lVar.a, j)) && this.c == mVar) {
                androidx.compose.ui.unit.l lVar2 = this.d;
                if (lVar2 != null ? androidx.compose.ui.unit.l.a(lVar2.a, j2) : false) {
                    return jVar.a;
                }
            }
        }
        long jA = this.a.a(kVar, j, mVar, j2);
        this.b = new androidx.compose.ui.unit.l(j);
        this.c = mVar;
        this.d = new androidx.compose.ui.unit.l(j2);
        this.e = new androidx.compose.ui.unit.j(jA);
        return jA;
    }
}
