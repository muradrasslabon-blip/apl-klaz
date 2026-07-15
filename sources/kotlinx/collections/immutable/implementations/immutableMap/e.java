package kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.n;
import kotlin.jvm.internal.n0;
import kotlin.p;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class e extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c {
    public final d e;
    public Object f;
    public boolean g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, n[] nVarArr) {
        super(dVar.c, nVarArr);
        dVar.getClass();
        this.e = dVar;
        this.h = dVar.e;
    }

    public final void e(int i, k kVar, Object obj, int i2, int i3, boolean z) {
        int i4;
        n[] nVarArr = (n[]) this.d;
        int i5 = i2 * 5;
        if (i5 <= 30) {
            int iJ = 1 << p.j(i, i5);
            if (!kVar.i(iJ)) {
                int iT = kVar.t(iJ);
                k kVarS = kVar.s(iT);
                n nVar = nVarArr[i2];
                Object[] objArr = kVar.d;
                int iBitCount = Integer.bitCount(kVar.a) * 2;
                nVar.getClass();
                objArr.getClass();
                nVar.b = objArr;
                nVar.c = iBitCount;
                nVar.d = iT;
                e(i, kVarS, obj, i2 + 1, i3, z);
                return;
            }
            int iF = kVar.f(iJ);
            if (iJ == (z ? 1 << p.j(i3, i5) : 0) && i2 < (i4 = this.b)) {
                n nVar2 = nVarArr[i4];
                Object[] objArr2 = kVar.d;
                Object[] objArr3 = {objArr2[iF], objArr2[iF + 1]};
                nVar2.getClass();
                nVar2.b = objArr3;
                nVar2.c = 2;
                nVar2.d = 0;
                return;
            }
            n nVar3 = nVarArr[i2];
            Object[] objArr4 = kVar.d;
            int iBitCount2 = Integer.bitCount(kVar.a) * 2;
            nVar3.getClass();
            objArr4.getClass();
            nVar3.b = objArr4;
            nVar3.c = iBitCount2;
            nVar3.d = iF;
            this.b = i2;
            return;
        }
        n nVar4 = nVarArr[i2];
        Object[] objArr5 = kVar.d;
        int length = objArr5.length;
        nVar4.getClass();
        nVar4.b = objArr5;
        nVar4.c = length;
        nVar4.d = 0;
        while (true) {
            n nVar5 = nVarArr[i2];
            if (kotlin.jvm.internal.n.d(nVar5.b[nVar5.d], obj)) {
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
        e eVar;
        if (!this.g) {
            com.google.gson.internal.b.r();
            return;
        }
        boolean z = this.c;
        d dVar = this.e;
        if (!z) {
            eVar = this;
            n0.b(dVar).remove(eVar.f);
        } else {
            if (!z) {
                q0.a();
                return;
            }
            n nVar = ((n[]) this.d)[this.b];
            Object obj = nVar.b[nVar.d];
            n0.b(dVar).remove(this.f);
            int iHashCode = obj != null ? obj.hashCode() : 0;
            k kVar = dVar.c;
            Object obj2 = this.f;
            eVar = this;
            eVar.e(iHashCode, kVar, obj, 0, obj2 != null ? obj2.hashCode() : 0, true);
        }
        eVar.f = null;
        eVar.g = false;
        eVar.h = dVar.e;
    }
}
