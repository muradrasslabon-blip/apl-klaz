package io.ktor.http.cio;

import androidx.transition.l0;
import java.io.Closeable;
import java.util.Iterator;
import kotlinx.datetime.internal.format.p;
import kotlinx.datetime.internal.format.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {
    public static final void a(kotlin.collections.builders.b bVar, kotlinx.datetime.internal.format.j jVar) {
        if (jVar instanceof kotlinx.datetime.internal.format.c) {
            bVar.add(((kotlinx.datetime.internal.format.c) jVar).a);
            return;
        }
        if (jVar instanceof kotlinx.datetime.internal.format.f) {
            Iterator it = ((kotlinx.datetime.internal.format.f) jVar).a.iterator();
            while (it.hasNext()) {
                a(bVar, (kotlinx.datetime.internal.format.n) it.next());
            }
            return;
        }
        if (jVar instanceof kotlinx.datetime.internal.format.h) {
            return;
        }
        if (jVar instanceof s) {
            a(bVar, ((s) jVar).a);
            return;
        }
        if (!(jVar instanceof kotlinx.datetime.internal.format.b)) {
            if (jVar instanceof p) {
                a(bVar, ((p) jVar).b);
                return;
            } else {
                l0.r();
                return;
            }
        }
        kotlinx.datetime.internal.format.b bVar2 = (kotlinx.datetime.internal.format.b) jVar;
        a(bVar, bVar2.a);
        Iterator it2 = bVar2.b.iterator();
        while (it2.hasNext()) {
            a(bVar, (kotlinx.datetime.internal.format.j) it2.next());
        }
    }

    public static final void b(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                kotlin.d.b(th, th2);
            }
        }
    }

    public static void e(org.bouncycastle.pqc.legacy.math.linearalgebra.e[] eVarArr, int i, int i2) {
        org.bouncycastle.pqc.legacy.math.linearalgebra.e eVar = eVarArr[i];
        eVarArr[i] = eVarArr[i2];
        eVarArr[i2] = eVar;
    }

    public abstract Object c(kotlin.jvm.internal.f fVar);

    public abstract j d(kotlin.jvm.internal.f fVar, Object obj);
}
