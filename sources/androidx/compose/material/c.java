package androidx.compose.material;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import androidx.compose.ui.Modifier;
import androidx.fragment.app.Fragment;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static void A(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static int B(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static KotlinNothingValueException C(String str) {
        androidx.compose.ui.internal.a.c(str);
        return new KotlinNothingValueException();
    }

    public static int D(int i, int i2, int i3, int i4) {
        return ((i + i2) - i3) % i4;
    }

    public static int a(float f, float f2, float f3) {
        return Math.round((f / f2) * f3);
    }

    public static int b(int i, int i2, double d) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static int c(int i, int i2, int i3, int i4) {
        return ((i + i2) - i3) + i4;
    }

    public static androidx.appcompat.widget.v d(long j, androidx.compose.runtime.d0 d0Var) {
        return d0Var.a(new androidx.compose.ui.graphics.w(j));
    }

    public static Modifier e(androidx.compose.ui.h hVar, Modifier modifier) {
        return modifier.j0(new androidx.compose.foundation.layout.d1(hVar));
    }

    public static String f(Class cls, String str, String str2) {
        return str + cls + str2;
    }

    public static String g(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String h(String str, String str2, long j) {
        return str + j + str2;
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String j(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2, long j) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str, String str2, String str3, String str4, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static KotlinNothingValueException o(String str) {
        androidx.compose.ui.util.a.c(str);
        return new KotlinNothingValueException();
    }

    public static NoWhenBranchMatchedException p(int i, androidx.compose.runtime.r rVar, boolean z) {
        rVar.f0(i);
        rVar.r(z);
        return new NoWhenBranchMatchedException();
    }

    public static void q(int i, int i2, int i3, int i4, int i5) {
        androidx.compose.ui.input.key.c.a(i);
        androidx.compose.ui.input.key.c.a(i2);
        androidx.compose.ui.input.key.c.a(i3);
        androidx.compose.ui.input.key.c.a(i4);
        androidx.compose.ui.input.key.c.a(i5);
    }

    public static void r(int i, Function2 function2, androidx.compose.runtime.r rVar, boolean z) {
        function2.invoke(rVar, Integer.valueOf(i));
        rVar.r(z);
    }

    public static void s(androidx.compose.runtime.r rVar, boolean z, boolean z2, boolean z3) {
        rVar.r(z);
        rVar.r(z2);
        rVar.r(z3);
    }

    public static /* synthetic */ void t(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                okhttp3.internal.f.m();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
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

    public static /* synthetic */ void u(Object obj) {
        if (obj == null) {
            return;
        }
        androidx.transition.l0.o();
    }

    public static void v(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void w(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    public static void x(StringBuilder sb, String str, int i, String str2, int i2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    public static void y(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void z(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }
}
