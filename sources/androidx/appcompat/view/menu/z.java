package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class z {
    public final Context a;
    public final p b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public a0 h;
    public x i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final y k = new y(this);

    public z(Context context, p pVar, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = pVar;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final x a() {
        x g0Var;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                g0Var = new j(context2, this.e, this.d, this.c);
            } else {
                g0Var = new g0(context2, this.b, this.e, this.d, this.c);
            }
            g0Var.l(this.b);
            g0Var.s(this.k);
            g0Var.o(this.e);
            g0Var.b(this.h);
            g0Var.p(this.g);
            g0Var.q(this.f);
            this.i = g0Var;
        }
        return this.i;
    }

    public final boolean b() {
        x xVar = this.i;
        return xVar != null && xVar.a();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        x xVarA = a();
        xVarA.t(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            xVarA.r(i);
            xVarA.u(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            xVarA.a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        xVarA.show();
    }
}
