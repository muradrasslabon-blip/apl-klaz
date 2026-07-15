package ebk.ui.post_ad.usecases;

import ebk.ui.post_ad.drafts.FallbackDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends n1 {
    public final FallbackDisplayInfo a;

    public o1(FallbackDisplayInfo fallbackDisplayInfo) {
        this.a = fallbackDisplayInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o1) && kotlin.jvm.internal.n.d(this.a, ((o1) obj).a);
    }

    public final int hashCode() {
        FallbackDisplayInfo fallbackDisplayInfo = this.a;
        if (fallbackDisplayInfo == null) {
            return 0;
        }
        return fallbackDisplayInfo.hashCode();
    }

    public final String toString() {
        return "DraftNotFound(fallbackDisplayInfo=" + this.a + ")";
    }
}
