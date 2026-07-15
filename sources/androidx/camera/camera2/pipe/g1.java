package androidx.camera.camera2.pipe;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.SystemClock;
import android.os.Trace;
import androidx.compose.foundation.layout.b3;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g1 {
    public static void A(long j, String str, StringBuilder sb) {
        sb.append((Object) androidx.compose.ui.graphics.w.i(j));
        sb.append(str);
    }

    public static void B(com.adyen.checkout.sessions.core.internal.p pVar, long j) {
        pVar.o().g();
        pVar.J(j);
    }

    public static /* synthetic */ void C(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            }
            if (obj instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) obj).release();
                return;
            } else if (obj instanceof MediaDrm) {
                ((MediaDrm) obj).release();
                return;
            } else {
                okhttp3.internal.f.m();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void D(String str, String str2, String str3, StringBuilder sb, List list) {
        sb.append(list);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static int a(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int b(int i, int i2, androidx.compose.ui.text.a1 a1Var) {
        return (a1Var.hashCode() + i) * i2;
    }

    public static int c(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int d(ArrayList arrayList, int i, int i2) {
        return (arrayList.hashCode() + i) * i2;
    }

    public static long e(long j) {
        Trace.endSection();
        return SystemClock.elapsedRealtimeNanos() - j;
    }

    public static androidx.compose.foundation.interaction.l f(androidx.compose.runtime.r rVar) {
        androidx.compose.foundation.interaction.l lVar = new androidx.compose.foundation.interaction.l();
        rVar.p0(lVar);
        return lVar;
    }

    public static Modifier g(androidx.compose.ui.i iVar, Modifier modifier) {
        return modifier.j0(new b3(iVar));
    }

    public static FocusRequester h(androidx.compose.runtime.r rVar) {
        FocusRequester focusRequester = new FocusRequester();
        rVar.p0(focusRequester);
        return focusRequester;
    }

    public static dagger.internal.b i(androidx.camera.camera2.pipe.config.e eVar, int i) {
        return dagger.internal.a.a(new p(eVar, i, 1));
    }

    public static ClassCastException j(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static ClassCastException k(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String l(float f, String str, StringBuilder sb) {
        sb.append(f);
        sb.append(str);
        return sb.toString();
    }

    public static String m(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String n(Object obj, String str) {
        return str + obj;
    }

    public static String o(Object obj, String str, String str2) {
        return str + obj + str2;
    }

    public static String p(String str, int i, String str2, int i2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String q(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String r(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String s(String str, String str2, String str3, String str4, int i) {
        return str + str2 + str3 + i + str4;
    }

    public static String t(StringBuilder sb, Object obj, String str) {
        sb.append(obj);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder u(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder v(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder w(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void x(int i, androidx.compose.runtime.r rVar, int i2, androidx.compose.ui.node.e eVar) {
        rVar.p0(Integer.valueOf(i));
        rVar.b(Integer.valueOf(i2), eVar);
    }

    public static void y(int i, androidx.compose.runtime.r rVar, androidx.compose.ui.node.e eVar, androidx.compose.runtime.r rVar2, androidx.compose.ui.node.d dVar) {
        androidx.compose.runtime.s.B(rVar, Integer.valueOf(i), eVar);
        androidx.compose.runtime.s.K(rVar2, dVar);
    }

    public static void z(int i, androidx.compose.runtime.internal.c cVar, androidx.compose.runtime.r rVar, boolean z) {
        cVar.invoke(rVar, Integer.valueOf(i));
        rVar.r(z);
    }
}
