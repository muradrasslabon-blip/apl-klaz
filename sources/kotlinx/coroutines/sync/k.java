package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends p {
    public final /* synthetic */ AtomicReferenceArray g;

    public k(long j, k kVar, int i) {
        super(j, kVar, i);
        this.g = new AtomicReferenceArray(j.f);
    }

    @Override // kotlinx.coroutines.internal.p
    public final int l() {
        return j.f;
    }

    @Override // kotlinx.coroutines.internal.p
    public final void m(int i, kotlin.coroutines.f fVar) {
        this.g.set(i, j.e);
        n();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.e + ", hashCode=" + hashCode() + ']';
    }
}
