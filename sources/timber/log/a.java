package timber.log;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends b {
    @Override // timber.log.b
    public final void a(String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void b(Throwable th, Object... objArr) {
        for (b bVar : c.c) {
            bVar.b(th, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void c(String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.c(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void d(Throwable th) {
        for (b bVar : c.c) {
            bVar.d(th);
        }
    }

    @Override // timber.log.b
    public final void e(Throwable th, String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.e(th, str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void f(Exception exc, String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.f(exc, str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void g(String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.g(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void i(int i, String str, String str2, Throwable th) {
        str2.getClass();
        throw new AssertionError();
    }

    @Override // timber.log.b
    public final void k(String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.k(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void l(String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.l(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void m(Throwable th) {
        for (b bVar : c.c) {
            bVar.m(th);
        }
    }

    @Override // timber.log.b
    public final void n(Throwable th, String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.n(th, str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void o(String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.o(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // timber.log.b
    public final void p(Throwable th) {
        for (b bVar : c.c) {
            bVar.p(th);
        }
    }

    @Override // timber.log.b
    public final void q(Throwable th, String str, Object... objArr) {
        for (b bVar : c.c) {
            bVar.q(th, str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final void r(String str) {
        b[] bVarArr = c.c;
        int length = bVarArr.length;
        int i = 0;
        while (i < length) {
            b bVar = bVarArr[i];
            i++;
            bVar.a.set(str);
        }
    }
}
