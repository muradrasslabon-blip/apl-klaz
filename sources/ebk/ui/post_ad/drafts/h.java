package ebk.ui.post_ad.drafts;

import ebk.data.entities.models.ad.u0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static i a(u0 u0Var) {
        int i = u0Var == null ? -1 : g.a[u0Var.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return i.OFFER;
        }
        if (i == 2) {
            return i.WANTED;
        }
        androidx.transition.l0.r();
        return null;
    }

    public static u0 b(i iVar) {
        int i = iVar == null ? -1 : g.b[iVar.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return u0.OFFERED;
        }
        if (i == 2) {
            return u0.WANTED;
        }
        androidx.transition.l0.r();
        return null;
    }
}
