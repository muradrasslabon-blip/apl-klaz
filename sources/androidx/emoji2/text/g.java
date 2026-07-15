package androidx.emoji2.text;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.u0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public int a;
    public final Object b;
    public final Object c;

    public g(l1 l1Var) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = l1Var;
    }

    public static g b(l1 l1Var, int i) {
        if (i == 0) {
            return new t0(l1Var);
        }
        if (i == 1) {
            return new u0(l1Var);
        }
        com.google.gson.internal.b.n("invalid orientation");
        return null;
    }

    public abstract void a(androidx.sqlite.a aVar);

    public abstract void c(androidx.sqlite.a aVar);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.a) {
            return 0;
        }
        return n() - this.a;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i);

    public abstract void s(androidx.sqlite.a aVar);

    public abstract void t(androidx.sqlite.a aVar);

    public abstract void u(androidx.sqlite.a aVar);

    public abstract void v(androidx.sqlite.a aVar);

    public abstract androidx.appcompat.app.t0 w(androidx.sqlite.a aVar);

    public g(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public g(String str, Map map, int i) {
        this.b = str;
        this.c = map;
        this.a = i;
    }

    public g(i iVar) {
        this.a = 0;
        this.c = new d();
        this.b = iVar;
    }
}
