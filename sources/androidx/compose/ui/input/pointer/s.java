package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.Modifier;
import com.adjust.sdk.network.ErrorCodes;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final a a = new a(1000);
    public static final a b;
    public static final a c;
    public static final StackTraceElement[] d;

    static {
        new a(ErrorCodes.IO_EXCEPTION);
        b = new a(1008);
        c = new a(1002);
        d = new StackTraceElement[0];
    }

    public static final boolean a(t tVar) {
        return (tVar.b() || tVar.h || !tVar.d) ? false : true;
    }

    public static final boolean b(t tVar) {
        return !tVar.h && tVar.d;
    }

    public static final boolean c(t tVar) {
        return (tVar.b() || !tVar.h || tVar.d) ? false : true;
    }

    public static final boolean d(t tVar) {
        return tVar.h && !tVar.d;
    }

    public static final boolean e(long j, long j2) {
        return j == j2;
    }

    public static final boolean f(t tVar, long j, long j2) {
        int i = tVar.i == 1 ? 1 : 0;
        long j3 = tVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (fIntBitsToFloat > f2) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j & 4294967295L)) + fIntBitsToFloat4);
    }

    public static Modifier g(Modifier modifier, a aVar) {
        return modifier.j0(new n(aVar));
    }

    public static final long h(t tVar, boolean z) {
        long jH = androidx.compose.ui.geometry.b.h(tVar.c, tVar.g);
        if (z || !tVar.b()) {
            return jH;
        }
        return 0L;
    }

    public static final void i(l lVar, long j, Function1 function1, boolean z) {
        MotionEvent motionEventA = lVar.a();
        if (motionEventA == null) {
            com.google.gson.internal.b.n("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        function1.invoke(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEventA.setAction(action);
    }

    public static String j(long j) {
        return "PointerId(value=" + j + ')';
    }
}
