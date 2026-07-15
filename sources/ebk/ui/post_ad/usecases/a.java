package ebk.ui.post_ad.usecases;

import ebk.ui.post_ad.drafts.FallbackDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements c {
    public final FallbackDisplayInfo a;

    public a(FallbackDisplayInfo fallbackDisplayInfo) {
        this.a = fallbackDisplayInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.n.d(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        FallbackDisplayInfo fallbackDisplayInfo = this.a;
        if (fallbackDisplayInfo == null) {
            return 0;
        }
        return fallbackDisplayInfo.hashCode();
    }

    public final String toString() {
        return "Failure(fallbackDisplayInfo=" + this.a + ")";
    }
}
