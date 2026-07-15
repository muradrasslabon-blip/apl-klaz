package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.internal.n0;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class e extends c {
    public final d e;
    public Object f;
    public boolean g;
    public int h;

    public e(d dVar, n[] nVarArr) {
        super(dVar.c, nVarArr);
        this.e = dVar;
        this.h = dVar.e;
    }

    public final void e(int i, m mVar, Object obj, int i2) {
        n[] nVarArr = (n[]) this.d;
        int i3 = i2 * 5;
        if (i3 <= 30) {
            int iD = 1 << com.adyen.checkout.sessions.core.internal.ui.model.a.D(i, i3);
            if (mVar.h(iD)) {
                nVarArr[i2].a(mVar.d, Integer.bitCount(mVar.a) * 2, mVar.f(iD));
                this.b = i2;
                return;
            } else {
                int iT = mVar.t(iD);
                m mVarS = mVar.s(iT);
                nVarArr[i2].a(mVar.d, Integer.bitCount(mVar.a) * 2, iT);
                e(i, mVarS, obj, i2 + 1);
                return;
            }
        }
        n nVar = nVarArr[i2];
        Object[] objArr = mVar.d;
        nVar.a(objArr, objArr.length, 0);
        while (true) {
            n nVar2 = nVarArr[i2];
            if (kotlin.jvm.internal.n.d(nVar2.b[nVar2.d], obj)) {
                this.b = i2;
                return;
            } else {
                nVarArr[i2].d += 2;
            }
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c, java.util.Iterator
    public final Object next() {
        if (this.e.e != this.h) {
            androidx.camera.core.internal.c.g();
            return null;
        }
        if (!this.c) {
            q0.a();
            return null;
        }
        n nVar = ((n[]) this.d)[this.b];
        this.f = nVar.b[nVar.d];
        this.g = true;
        return super.next();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c, java.util.Iterator
    public final void remove() {
        if (!this.g) {
            com.google.gson.internal.b.r();
            return;
        }
        boolean z = this.c;
        d dVar = this.e;
        if (!z) {
            n0.b(dVar).remove(this.f);
        } else {
            if (!z) {
                q0.a();
                return;
            }
            n nVar = ((n[]) this.d)[this.b];
            Object obj = nVar.b[nVar.d];
            n0.b(dVar).remove(this.f);
            e(obj != null ? obj.hashCode() : 0, dVar.c, obj, 0);
        }
        this.f = null;
        this.g = false;
        this.h = dVar.e;
    }
}
