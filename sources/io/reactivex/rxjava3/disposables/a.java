package io.reactivex.rxjava3.disposables;

import androidx.compose.runtime.changelist.m0;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, c {
    public m0 a;
    public volatile boolean b;

    public static void f(m0 m0Var) {
        if (m0Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : (Object[]) m0Var.d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).b();
                } catch (Throwable th) {
                    io.reactivex.rxjava3.exceptions.c.K(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw d.b((Throwable) arrayList.get(0));
        }
    }

    @Override // io.reactivex.rxjava3.disposables.c
    public final boolean a(b bVar) {
        if (!d(bVar)) {
            return false;
        }
        bVar.b();
        return true;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                m0 m0Var = this.a;
                this.a = null;
                f(m0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.c
    public final boolean c(b bVar) {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        m0 m0Var = this.a;
                        if (m0Var == null) {
                            m0Var = new m0();
                            int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            m0Var.a = iNumberOfLeadingZeros - 1;
                            m0Var.c = (int) (0.75f * iNumberOfLeadingZeros);
                            m0Var.d = new Object[iNumberOfLeadingZeros];
                            this.a = m0Var;
                        }
                        m0Var.a(bVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        bVar.b();
        return false;
    }

    @Override // io.reactivex.rxjava3.disposables.c
    public final boolean d(b bVar) {
        Object obj;
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                m0 m0Var = this.a;
                if (m0Var != null) {
                    Object[] objArr = (Object[]) m0Var.d;
                    int i = m0Var.a;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                    Object obj2 = objArr[i2];
                    if (obj2 != null) {
                        if (obj2.equals(bVar)) {
                            m0Var.f(objArr, i2, i);
                        } else {
                            do {
                                i2 = (i2 + 1) & i;
                                obj = objArr[i2];
                                if (obj == null) {
                                }
                            } while (!obj.equals(bVar));
                            m0Var.f(objArr, i2, i);
                        }
                        return true;
                    }
                }
                return false;
            } finally {
            }
        }
    }

    public final void e() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                m0 m0Var = this.a;
                this.a = null;
                f(m0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
