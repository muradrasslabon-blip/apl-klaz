package androidx.camera.core.internal;

import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.y;
import androidx.camera.core.u0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u0 {
    public final y a;

    public b(y yVar) {
        this.a = yVar;
    }

    @Override // androidx.camera.core.u0
    public final long a() {
        return this.a.a();
    }

    @Override // androidx.camera.core.u0
    public final int b() {
        int iOrdinal = this.a.b().ordinal();
        if (iOrdinal == 1) {
            return 2;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // androidx.camera.core.u0
    public final void c(androidx.camera.core.impl.utils.l lVar) {
        this.a.c(lVar);
    }

    @Override // androidx.camera.core.u0
    public final u2 e() {
        return this.a.e();
    }
}
