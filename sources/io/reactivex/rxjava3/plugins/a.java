package io.reactivex.rxjava3.plugins;

import androidx.camera.core.internal.c;
import androidx.transition.l0;
import ebk.f;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import kotlin.jvm.internal.k0;
import kotlinx.atomicfu.b;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.r;
import org.bouncycastle.pqc.crypto.lms.h;
import org.bouncycastle.pqc.crypto.lms.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static volatile f a;

    public static final void a(d dVar) {
        dVar.getClass();
        if ((dVar instanceof r ? (r) dVar : null) != null) {
            return;
        }
        c.k(k0.a(dVar.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
    }

    public static final l b(kotlinx.serialization.encoding.c cVar) {
        cVar.getClass();
        l lVar = cVar instanceof l ? (l) cVar : null;
        if (lVar != null) {
            return lVar;
        }
        c.k(k0.a(cVar.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    public static final kotlinx.atomicfu.a c(boolean z) {
        kotlinx.atomicfu.a aVar = new kotlinx.atomicfu.a();
        aVar.a = z ? 1 : 0;
        return aVar;
    }

    public static final b d(int i) {
        b bVar = new b();
        bVar.a = i;
        return bVar;
    }

    public static final kotlinx.atomicfu.d e(Object obj) {
        kotlinx.atomicfu.d dVar = new kotlinx.atomicfu.d();
        dVar.a = obj;
        return dVar;
    }

    public static h f(k kVar, org.bouncycastle.pqc.crypto.lms.d dVar, int i, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length >= kVar.b) {
            return new h(kVar, dVar, i, bArr, 1 << kVar.c, bArr2);
        }
        l0.f(kVar.b, "root seed is less than ");
        return null;
    }

    public static void g(Throwable th) {
        f fVar = a;
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.a("onError called with a null Throwable.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof QueueOverflowException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th, th);
        }
        if (fVar != null) {
            try {
                fVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
