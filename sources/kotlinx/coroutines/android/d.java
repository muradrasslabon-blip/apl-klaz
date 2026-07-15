package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.datastore.core.p0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.f;
import kotlin.jvm.internal.n;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends w implements k0 {
    public final Handler b;
    public final String c;
    public final boolean d;
    public final d e;

    public d(Handler handler, String str, boolean z) {
        this.b = handler;
        this.c = str;
        this.d = z;
        this.e = z ? this : new d(handler, str, true);
    }

    @Override // kotlinx.coroutines.k0
    public final r0 F(long j, Runnable runnable, f fVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.b.postDelayed(runnable, j)) {
            return new p0(1, this, runnable);
        }
        Z(fVar, runnable);
        return z1.a;
    }

    @Override // kotlinx.coroutines.k0
    public final void O(long j, l lVar) {
        c cVar = new c(0, lVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.b.postDelayed(cVar, j)) {
            lVar.w(new ebk.ui.vip.construction_unit_list.ui.b(13, this, cVar));
        } else {
            Z(lVar.e, cVar);
        }
    }

    @Override // kotlinx.coroutines.w
    public final void S(f fVar, Runnable runnable) {
        if (this.b.post(runnable)) {
            return;
        }
        Z(fVar, runnable);
    }

    @Override // kotlinx.coroutines.w
    public final boolean X(f fVar) {
        return (this.d && n.d(Looper.myLooper(), this.b.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.w
    public final w Y(int i) {
        kotlinx.coroutines.internal.b.c(i);
        return this;
    }

    public final void Z(f fVar, Runnable runnable) {
        b0.h(fVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        kotlinx.coroutines.scheduling.f fVar2 = kotlinx.coroutines.p0.a;
        kotlinx.coroutines.scheduling.e.b.S(fVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.b == this.b && dVar.d == this.d;
    }

    public final int hashCode() {
        return (this.d ? 1231 : 1237) ^ System.identityHashCode(this.b);
    }

    @Override // kotlinx.coroutines.w
    public final String toString() {
        d dVar;
        String str;
        kotlinx.coroutines.scheduling.f fVar = kotlinx.coroutines.p0.a;
        d dVar2 = kotlinx.coroutines.internal.l.a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.e;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.c;
        if (string == null) {
            string = this.b.toString();
        }
        return this.d ? androidx.camera.camera2.adapter.b0.c(string, ".immediate") : string;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
