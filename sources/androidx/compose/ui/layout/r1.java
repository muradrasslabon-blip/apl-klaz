package androidx.compose.ui.layout;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r1 implements androidx.compose.ui.unit.c {
    public boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(r1 r1Var, s1 s1Var) {
        r1Var.getClass();
        if (s1Var instanceof androidx.compose.ui.node.c1) {
            ((androidx.compose.ui.node.c1) s1Var).l(r1Var.a);
        }
    }

    public static void i(r1 r1Var, s1 s1Var, long j) {
        r1Var.getClass();
        a(r1Var, s1Var);
        s1Var.d0(androidx.compose.ui.unit.j.d(j, s1Var.e), BitmapDescriptorFactory.HUE_RED, null);
    }

    public static void j(r1 r1Var, s1 s1Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (r1Var.d() == androidx.compose.ui.unit.m.Ltr || r1Var.e() == 0) {
            a(r1Var, s1Var);
            s1Var.d0(androidx.compose.ui.unit.j.d(j, s1Var.e), BitmapDescriptorFactory.HUE_RED, null);
        } else {
            int iE = (r1Var.e() - s1Var.a) - ((int) (j >> 32));
            a(r1Var, s1Var);
            s1Var.d0(androidx.compose.ui.unit.j.d((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), s1Var.e), BitmapDescriptorFactory.HUE_RED, null);
        }
    }

    public static void k(r1 r1Var, s1 s1Var, int i, int i2) {
        int i3 = u1.b;
        t1 t1Var = t1.c;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (r1Var.d() == androidx.compose.ui.unit.m.Ltr || r1Var.e() == 0) {
            a(r1Var, s1Var);
            s1Var.d0(androidx.compose.ui.unit.j.d(j, s1Var.e), BitmapDescriptorFactory.HUE_RED, t1Var);
        } else {
            int iE = (r1Var.e() - s1Var.a) - ((int) (j >> 32));
            a(r1Var, s1Var);
            s1Var.d0(androidx.compose.ui.unit.j.d((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), s1Var.e), BitmapDescriptorFactory.HUE_RED, t1Var);
        }
    }

    public static void l(r1 r1Var, s1 s1Var, long j) {
        int i = u1.b;
        t1 t1Var = t1.c;
        if (r1Var.d() == androidx.compose.ui.unit.m.Ltr || r1Var.e() == 0) {
            a(r1Var, s1Var);
            s1Var.d0(androidx.compose.ui.unit.j.d(j, s1Var.e), BitmapDescriptorFactory.HUE_RED, t1Var);
        } else {
            int iE = (r1Var.e() - s1Var.a) - ((int) (j >> 32));
            a(r1Var, s1Var);
            s1Var.d0(androidx.compose.ui.unit.j.d((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iE) << 32), s1Var.e), BitmapDescriptorFactory.HUE_RED, t1Var);
        }
    }

    public static /* synthetic */ void o(r1 r1Var, s1 s1Var, int i, int i2, Function1 function1, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = u1.b;
            function1 = t1.c;
        }
        r1Var.m(s1Var, i, i2, BitmapDescriptorFactory.HUE_RED, function1);
    }

    public static void p(r1 r1Var, s1 s1Var, long j) {
        int i = u1.b;
        t1 t1Var = t1.c;
        r1Var.getClass();
        a(r1Var, s1Var);
        s1Var.d0(androidx.compose.ui.unit.j.d(j, s1Var.e), BitmapDescriptorFactory.HUE_RED, t1Var);
    }

    public float b(q qVar) {
        return Float.NaN;
    }

    public abstract androidx.compose.ui.unit.m d();

    public abstract int e();

    public final void g(s1 s1Var, int i, int i2, float f) {
        a(this, s1Var);
        s1Var.d0(androidx.compose.ui.unit.j.d((((long) i2) & 4294967295L) | (((long) i) << 32), s1Var.e), f, null);
    }

    public final void m(s1 s1Var, int i, int i2, float f, Function1 function1) {
        a(this, s1Var);
        s1Var.d0(androidx.compose.ui.unit.j.d((((long) i2) & 4294967295L) | (((long) i) << 32), s1Var.e), f, function1);
    }
}
