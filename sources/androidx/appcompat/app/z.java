package androidx.appcompat.app;

import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements ActionMode.Callback {
    public final ActionMode.Callback a;
    public final /* synthetic */ m0 b;

    public z(m0 m0Var, ActionMode.Callback callback) {
        this.b = m0Var;
        this.a = callback;
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public final void a(ActionMode actionMode) {
        this.a.a(actionMode);
        m0 m0Var = this.b;
        if (m0Var.w != null) {
            m0Var.l.getDecorView().removeCallbacks(m0Var.x);
        }
        if (m0Var.v != null) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = m0Var.y;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.b();
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatA = ViewCompat.c(m0Var.v).a(BitmapDescriptorFactory.HUE_RED);
            m0Var.y = viewPropertyAnimatorCompatA;
            viewPropertyAnimatorCompatA.f(new v(this, 1));
        }
        n nVar = m0Var.n;
        if (nVar != null) {
            nVar.onSupportActionModeFinished(m0Var.u);
        }
        m0Var.u = null;
        ViewCompat.b0(m0Var.A);
        m0Var.h0();
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public final boolean b(ActionMode actionMode, Menu menu) {
        return this.a.b(actionMode, menu);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public final boolean c(ActionMode actionMode, MenuItem menuItem) {
        return this.a.c(actionMode, menuItem);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public final boolean d(ActionMode actionMode, Menu menu) {
        ViewCompat.b0(this.b.A);
        return this.a.d(actionMode, menu);
    }
}
