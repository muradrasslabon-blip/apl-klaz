package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m3 implements androidx.appcompat.view.menu.b0 {
    public androidx.appcompat.view.menu.p a;
    public androidx.appcompat.view.menu.r b;
    public final /* synthetic */ Toolbar c;

    public m3(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final boolean c(androidx.appcompat.view.menu.r rVar) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof androidx.appcompat.view.a) {
            ((androidx.appcompat.view.a) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.i);
        toolbar.removeView(toolbar.h);
        toolbar.i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        rVar.C = false;
        rVar.n.p(false);
        toolbar.w();
        return true;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final boolean f(androidx.appcompat.view.menu.h0 h0Var) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final Parcelable g() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final boolean h(androidx.appcompat.view.menu.r rVar) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = rVar.getActionView();
        toolbar.i = actionView;
        this.b = rVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.i);
            }
            Toolbar.LayoutParams layoutParamsH = Toolbar.h();
            layoutParamsH.a = (toolbar.n & 112) | 8388611;
            layoutParamsH.b = 2;
            toolbar.i.setLayoutParams(layoutParamsH);
            toolbar.addView(toolbar.i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((Toolbar.LayoutParams) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        rVar.C = true;
        rVar.n.p(false);
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof androidx.appcompat.view.a) {
            ((androidx.appcompat.view.a) callback).onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void i(boolean z) {
        if (this.b != null) {
            androidx.appcompat.view.menu.p pVar = this.a;
            if (pVar != null) {
                int size = pVar.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            c(this.b);
        }
    }

    @Override // androidx.appcompat.view.menu.b0
    public final boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void k(Context context, androidx.appcompat.view.menu.p pVar) {
        androidx.appcompat.view.menu.r rVar;
        androidx.appcompat.view.menu.p pVar2 = this.a;
        if (pVar2 != null && (rVar = this.b) != null) {
            pVar2.d(rVar);
        }
        this.a = pVar;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void e(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void d(androidx.appcompat.view.menu.p pVar, boolean z) {
    }
}
