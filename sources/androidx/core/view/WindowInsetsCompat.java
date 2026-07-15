package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class WindowInsetsCompat {
    public static final WindowInsetsCompat b;
    public final h2 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = f2.x;
        } else if (i >= 30) {
            b = d2.w;
        } else {
            b = h2.b;
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat == null) {
            this.a = new h2(this);
            return;
        }
        h2 h2Var = windowInsetsCompat.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (h2Var instanceof g2)) {
            this.a = new g2(this, (g2) h2Var);
        } else if (i >= 34 && (h2Var instanceof f2)) {
            this.a = new f2(this, (f2) h2Var);
        } else if (i >= 31 && (h2Var instanceof e2)) {
            this.a = new e2(this, (e2) h2Var);
        } else if (i >= 30 && (h2Var instanceof d2)) {
            this.a = new d2(this, (d2) h2Var);
        } else if (i >= 29 && (h2Var instanceof c2)) {
            this.a = new c2(this, (c2) h2Var);
        } else if (i >= 28 && (h2Var instanceof b2)) {
            this.a = new b2(this, (b2) h2Var);
        } else if (h2Var instanceof a2) {
            this.a = new a2(this, (a2) h2Var);
        } else if (h2Var instanceof z1) {
            this.a = new z1(this, (z1) h2Var);
        } else {
            this.a = new h2(this);
        }
        h2Var.e(this);
    }

    public static androidx.core.graphics.d p(androidx.core.graphics.d dVar, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, dVar.a - i);
        int iMax2 = Math.max(0, dVar.b - i2);
        int iMax3 = Math.max(0, dVar.c - i3);
        int iMax4 = Math.max(0, dVar.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? dVar : androidx.core.graphics.d.c(iMax, iMax2, iMax3, iMax4);
    }

    public static WindowInsetsCompat v(WindowInsets windowInsets) {
        return w(windowInsets, null);
    }

    public static WindowInsetsCompat w(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WindowInsetsCompat windowInsetsCompatZ = ViewCompat.z(view);
            h2 h2Var = windowInsetsCompat.a;
            h2Var.y(windowInsetsCompatZ);
            View rootView = view.getRootView();
            h2Var.d(rootView);
            h2Var.p(rootView);
            h2Var.q();
            h2Var.A(view.getWindowSystemUiVisibility());
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public WindowInsetsCompat a() {
        return this.a.a();
    }

    @Deprecated
    public WindowInsetsCompat b() {
        return this.a.b();
    }

    @Deprecated
    public WindowInsetsCompat c() {
        return this.a.c();
    }

    public j d() {
        return this.a.h();
    }

    public androidx.core.graphics.d e(int i) {
        return this.a.i(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return Objects.equals(this.a, ((WindowInsetsCompat) obj).a);
        }
        return false;
    }

    public androidx.core.graphics.d f(int i) {
        return this.a.j(i);
    }

    @Deprecated
    public androidx.core.graphics.d g() {
        return this.a.l();
    }

    @Deprecated
    public androidx.core.graphics.d h() {
        return this.a.m();
    }

    public int hashCode() {
        h2 h2Var = this.a;
        if (h2Var == null) {
            return 0;
        }
        return h2Var.hashCode();
    }

    @Deprecated
    public int i() {
        return this.a.n().d;
    }

    @Deprecated
    public int j() {
        return this.a.n().a;
    }

    @Deprecated
    public int k() {
        return this.a.n().c;
    }

    @Deprecated
    public int l() {
        return this.a.n().b;
    }

    public boolean m() {
        androidx.core.graphics.d dVarE = e(-1);
        androidx.core.graphics.d dVar = androidx.core.graphics.d.e;
        return (dVarE.equals(dVar) && f((-1) ^ i2.c()).equals(dVar) && d() == null) ? false : true;
    }

    @Deprecated
    public boolean n() {
        return !this.a.n().equals(androidx.core.graphics.d.e);
    }

    public WindowInsetsCompat o(int i, int i2, int i3, int i4) {
        return this.a.r(i, i2, i3, i4);
    }

    public boolean q() {
        return this.a.s();
    }

    public boolean r() {
        return this.a.t();
    }

    public boolean s(int i) {
        return this.a.u(i);
    }

    @Deprecated
    public WindowInsetsCompat t(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        y1 x1Var = i5 >= 36 ? new x1(this) : i5 >= 35 ? new w1(this) : i5 >= 34 ? new v1(this) : i5 >= 31 ? new u1(this) : i5 >= 30 ? new t1(this) : i5 >= 29 ? new s1(this) : new r1(this);
        x1Var.h(androidx.core.graphics.d.c(i, i2, i3, i4));
        return x1Var.b();
    }

    public WindowInsets u() {
        h2 h2Var = this.a;
        if (h2Var instanceof z1) {
            return ((z1) h2Var).c;
        }
        return null;
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new g2(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new f2(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new e2(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new d2(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new c2(this, windowInsets);
        } else if (i >= 28) {
            this.a = new b2(this, windowInsets);
        } else {
            this.a = new a2(this, windowInsets);
        }
    }
}
