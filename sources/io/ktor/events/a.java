package io.ktor.events;

import androidx.camera.camera2.pipe.p;
import io.reactivex.rxjava3.functions.b;
import io.reactivex.rxjava3.internal.schedulers.k;
import java.util.concurrent.TimeUnit;
import kotlin.collections.q;
import kotlin.coroutines.e;
import okio.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, e {
    public final /* synthetic */ int a;

    public static final void a(c cVar) {
        p pVar = c.h;
        if (c.i == null) {
            c.i = new c();
            k kVar = new k("Okio Watchdog");
            kVar.setDaemon(true);
            kVar.start();
        }
        long jNanoTime = System.nanoTime();
        long j = cVar.c;
        boolean z = cVar.a;
        if (j != 0 && z) {
            cVar.g = Math.min(j, cVar.c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            cVar.g = jNanoTime + j;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            cVar.g = cVar.c();
        }
        p pVar2 = c.h;
        int i = pVar2.b + 1;
        pVar2.b = i;
        c[] cVarArr = (c[]) pVar2.c;
        if (i == cVarArr.length) {
            c[] cVarArr2 = new c[i * 2];
            q.k(cVarArr, 0, cVarArr2, 0, 14);
            pVar2.c = cVarArr2;
        }
        pVar2.p(i, cVar);
        if (cVar.f == 1) {
            c.k.signal();
        }
    }

    public static c b() throws InterruptedException {
        p pVar = c.h;
        c cVar = ((c[]) pVar.c)[1];
        if (cVar == null) {
            long jNanoTime = System.nanoTime();
            c.k.await(c.l, TimeUnit.MILLISECONDS);
            if (((c[]) pVar.c)[1] != null || System.nanoTime() - jNanoTime < c.m) {
                return null;
            }
            return c.i;
        }
        long jNanoTime2 = cVar.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            c.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        pVar.u(cVar);
        cVar.e = 2;
        return cVar;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "IdentityFunction";
            default:
                return super.toString();
        }
    }

    @Override // io.reactivex.rxjava3.functions.b
    public Object apply(Object obj) {
        return obj;
    }
}
