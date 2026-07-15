package ebk.ui.post_ad.drafts;

import ebk.data.entities.models.ad.a8;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    public static p a(a8 a8Var) {
        int i = a8Var == null ? -1 : n.a[a8Var.ordinal()];
        if (i == 1) {
            return p.GIVE_AWAY;
        }
        if (i == 2) {
            return p.NEGOTIABLE;
        }
        if (i != 3) {
            return null;
        }
        return p.FIXED;
    }

    public static a8 b(p pVar) {
        int i = pVar == null ? -1 : n.b[pVar.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return a8.FREE;
        }
        if (i == 2) {
            return a8.VB;
        }
        if (i == 3) {
            return a8.FIXED;
        }
        androidx.transition.l0.r();
        return null;
    }
}
