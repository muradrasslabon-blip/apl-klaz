package ebk.ui.post_ad.ad_capping_dialog.state;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final ebk.data.entities.models.ad.capping.c a;

    public a(ebk.data.entities.models.ad.capping.c cVar) {
        this.a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && n.d(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        ebk.data.entities.models.ad.capping.c cVar = this.a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "AdCappingDialogModelState(adCapping=" + this.a + ")";
    }
}
