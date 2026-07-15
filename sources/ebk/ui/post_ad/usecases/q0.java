package ebk.ui.post_ad.usecases;

import ebk.ui.post_ad.drafts.FallbackDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements u0 {
    public final FallbackDisplayInfo a;

    public q0(FallbackDisplayInfo fallbackDisplayInfo) {
        fallbackDisplayInfo.getClass();
        this.a = fallbackDisplayInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && kotlin.jvm.internal.n.d(this.a, ((q0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ErrorLimitReached(fallbackDisplayInfo=" + this.a + ")";
    }
}
