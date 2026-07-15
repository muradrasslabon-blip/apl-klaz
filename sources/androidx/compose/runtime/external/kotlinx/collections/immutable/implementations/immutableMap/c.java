package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public final Object[] d;

    public c(kotlinx.collections.immutable.implementations.immutableMap.k kVar, n[] nVarArr) {
        this.a = 1;
        kVar.getClass();
        this.d = nVarArr;
        this.c = true;
        n nVar = nVarArr[0];
        Object[] objArr = kVar.d;
        int iBitCount = Integer.bitCount(kVar.a) * 2;
        nVar.getClass();
        objArr.getClass();
        nVar.b = objArr;
        nVar.c = iBitCount;
        nVar.d = 0;
        this.b = 0;
        b();
    }

    public void a() {
        n[] nVarArr = (n[]) this.d;
        int i = this.b;
        n nVar = nVarArr[i];
        if (nVar.d < nVar.c) {
            return;
        }
        while (-1 < i) {
            int iC = c(i);
            if (iC == -1) {
                n nVar2 = nVarArr[i];
                int i2 = nVar2.d;
                Object[] objArr = nVar2.b;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    nVar2.d = i2 + 1;
                    iC = c(i);
                }
            }
            if (iC != -1) {
                this.b = iC;
                return;
            }
            if (i > 0) {
                n nVar3 = nVarArr[i - 1];
                int i3 = nVar3.d;
                int length2 = nVar3.b.length;
                nVar3.d = i3 + 1;
            }
            nVarArr[i].a(m.e.d, 0, 0);
            i--;
        }
        this.c = false;
    }

    public void b() {
        n[] nVarArr = (n[]) this.d;
        int i = this.b;
        n nVar = nVarArr[i];
        if (nVar.d < nVar.c) {
            return;
        }
        while (-1 < i) {
            int iD = d(i);
            if (iD == -1) {
                n nVar2 = nVarArr[i];
                int i2 = nVar2.d;
                Object[] objArr = nVar2.b;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    nVar2.d = i2 + 1;
                    iD = d(i);
                }
            }
            if (iD != -1) {
                this.b = iD;
                return;
            }
            if (i > 0) {
                n nVar3 = nVarArr[i - 1];
                int i3 = nVar3.d;
                int length2 = nVar3.b.length;
                nVar3.d = i3 + 1;
            }
            n nVar4 = nVarArr[i];
            Object[] objArr2 = kotlinx.collections.immutable.implementations.immutableMap.k.e.d;
            nVar4.getClass();
            objArr2.getClass();
            nVar4.b = objArr2;
            nVar4.c = 0;
            nVar4.d = 0;
            i--;
        }
        this.c = false;
    }

    public int c(int i) {
        n[] nVarArr = (n[]) this.d;
        n nVar = nVarArr[i];
        int i2 = nVar.d;
        if (i2 < nVar.c) {
            return i;
        }
        Object[] objArr = nVar.b;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        m mVar = (m) obj;
        if (i == 6) {
            n nVar2 = nVarArr[i + 1];
            Object[] objArr2 = mVar.d;
            nVar2.a(objArr2, objArr2.length, 0);
        } else {
            nVarArr[i + 1].a(mVar.d, Integer.bitCount(mVar.a) * 2, 0);
        }
        return c(i + 1);
    }

    public int d(int i) {
        n[] nVarArr = (n[]) this.d;
        n nVar = nVarArr[i];
        int i2 = nVar.d;
        if (i2 < nVar.c) {
            return i;
        }
        Object[] objArr = nVar.b;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        kotlinx.collections.immutable.implementations.immutableMap.k kVar = (kotlinx.collections.immutable.implementations.immutableMap.k) obj;
        if (i == 6) {
            n nVar2 = nVarArr[i + 1];
            Object[] objArr2 = kVar.d;
            int length2 = objArr2.length;
            nVar2.getClass();
            nVar2.b = objArr2;
            nVar2.c = length2;
            nVar2.d = 0;
        } else {
            n nVar3 = nVarArr[i + 1];
            Object[] objArr3 = kVar.d;
            int iBitCount = Integer.bitCount(kVar.a) * 2;
            nVar3.getClass();
            objArr3.getClass();
            nVar3.b = objArr3;
            nVar3.c = iBitCount;
            nVar3.d = 0;
        }
        return d(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.a;
        Object[] objArr = this.d;
        switch (i) {
            case 0:
                if (!this.c) {
                    q0.a();
                } else {
                    Object next = ((n[]) objArr)[this.b].next();
                    a();
                }
                break;
            default:
                if (!this.c) {
                    q0.a();
                } else {
                    Object next2 = ((n[]) objArr)[this.b].next();
                    b();
                }
                break;
        }
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(m mVar, n[] nVarArr) {
        this.a = 0;
        this.d = nVarArr;
        this.c = true;
        nVarArr[0].a(mVar.d, Integer.bitCount(mVar.a) * 2, 0);
        this.b = 0;
        a();
    }
}
