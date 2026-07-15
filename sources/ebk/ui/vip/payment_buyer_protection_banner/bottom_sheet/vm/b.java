package ebk.ui.vip.payment_buyer_protection_banner.bottom_sheet.vm;

import ebk.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements c {
    public final i a;

    public b(i iVar) {
        iVar.getClass();
        this.a = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a == ((b) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpenChromeCustomTab(url=" + this.a + ")";
    }
}
