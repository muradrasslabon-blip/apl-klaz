package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h2 {
    public final e c;
    public AnimatorSet d;

    public g(e eVar) {
        this.c = eVar;
    }

    @Override // androidx.fragment.app.h2
    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        AnimatorSet animatorSet = this.d;
        i2 i2Var = this.c.a;
        if (animatorSet == null) {
            i2Var.c(this);
            return;
        }
        if (!i2Var.g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            i.a.a(animatorSet);
        }
        if (FragmentManager.L(2)) {
            i2Var.toString();
        }
    }

    @Override // androidx.fragment.app.h2
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        i2 i2Var = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            i2Var.c(this);
            return;
        }
        animatorSet.start();
        if (FragmentManager.L(2)) {
            Objects.toString(i2Var);
        }
    }

    @Override // androidx.fragment.app.h2
    public final void d(androidx.activity.b bVar, ViewGroup viewGroup) {
        viewGroup.getClass();
        i2 i2Var = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            i2Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !i2Var.c.mTransitioning) {
            return;
        }
        if (FragmentManager.L(2)) {
            i2Var.toString();
        }
        long jA = h.a.a(animatorSet);
        long jA2 = (long) (bVar.a() * jA);
        if (jA2 == 0) {
            jA2 = 1;
        }
        if (jA2 == jA) {
            jA2 = jA - 1;
        }
        if (FragmentManager.L(2)) {
            animatorSet.toString();
            i2Var.toString();
        }
        i.a.b(animatorSet, jA2);
    }

    @Override // androidx.fragment.app.h2
    public final void e(ViewGroup viewGroup) {
        g gVar;
        viewGroup.getClass();
        e eVar = this.c;
        if (eVar.a()) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        l0 l0VarB = eVar.b(context);
        this.d = l0VarB != null ? l0VarB.b : null;
        i2 i2Var = eVar.a;
        Fragment fragment = i2Var.c;
        boolean z = i2Var.a == m2.GONE;
        View view = fragment.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            gVar = this;
            animatorSet.addListener(new f(viewGroup, view, z, i2Var, gVar));
        } else {
            gVar = this;
        }
        AnimatorSet animatorSet2 = gVar.d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
