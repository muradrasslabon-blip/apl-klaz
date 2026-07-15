package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import androidx.camera.camera2.adapter.n0;
import io.ktor.http.e0;
import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends _COROUTINE.a {
    public final MeasurementManager b;

    public c(MeasurementManager measurementManager) {
        this.b = measurementManager;
    }

    public static Object g0(c cVar, a aVar, Continuation<? super c0> continuation) {
        new l(1, e0.f(continuation)).u();
        MeasurementManager measurementManager = cVar.b;
        throw null;
    }

    public static Object h0(c cVar, Continuation<? super Integer> continuation) {
        l lVar = new l(1, e0.f(continuation));
        lVar.u();
        cVar.b.getMeasurementApiStatus(new androidx.arch.core.executor.a(1), new androidx.core.os.c(lVar));
        return lVar.s();
    }

    public static Object j0(c cVar, Uri uri, InputEvent inputEvent, Continuation<? super c0> continuation) {
        l lVar = new l(1, e0.f(continuation));
        lVar.u();
        cVar.b.registerSource(uri, inputEvent, new androidx.arch.core.executor.a(1), new androidx.core.os.c(lVar));
        Object objS = lVar.s();
        return objS == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objS : c0.a;
    }

    public static Object k0(c cVar, d dVar, Continuation<? super c0> continuation) {
        Object objL = b0.l(new n0(cVar, null, 16), continuation);
        return objL == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objL : c0.a;
    }

    public static Object l0(c cVar, Uri uri, Continuation<? super c0> continuation) {
        l lVar = new l(1, e0.f(continuation));
        lVar.u();
        cVar.b.registerTrigger(uri, new androidx.arch.core.executor.a(1), new androidx.core.os.c(lVar));
        Object objS = lVar.s();
        return objS == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objS : c0.a;
    }

    public static Object n0(c cVar, e eVar, Continuation<? super c0> continuation) {
        new l(1, e0.f(continuation)).u();
        MeasurementManager measurementManager = cVar.b;
        throw null;
    }

    public static Object p0(c cVar, f fVar, Continuation<? super c0> continuation) {
        new l(1, e0.f(continuation)).u();
        MeasurementManager measurementManager = cVar.b;
        throw null;
    }

    @Override // _COROUTINE.a
    public Object H(Continuation<? super Integer> continuation) {
        return h0(this, continuation);
    }

    @Override // _COROUTINE.a
    public Object R(Uri uri, InputEvent inputEvent, Continuation<? super c0> continuation) {
        return j0(this, uri, inputEvent, continuation);
    }

    @Override // _COROUTINE.a
    public Object S(Uri uri, Continuation<? super c0> continuation) {
        return l0(this, uri, continuation);
    }

    public Object f0(a aVar, Continuation<? super c0> continuation) {
        return g0(this, aVar, continuation);
    }

    public Object i0(d dVar, Continuation<? super c0> continuation) {
        return k0(this, dVar, continuation);
    }

    public Object m0(e eVar, Continuation<? super c0> continuation) {
        return n0(this, eVar, continuation);
    }

    public Object o0(f fVar, Continuation<? super c0> continuation) {
        return p0(this, fVar, continuation);
    }
}
