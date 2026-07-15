package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.ebay.kleinanzeigen.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.appcompat.view.menu.d {
    public j j;
    public Drawable k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final SparseBooleanArray s;
    public g t;
    public g u;
    public i v;
    public h w;
    public final androidx.webkit.internal.i x;
    public int y;

    public l(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
        this.f = R.layout.abc_action_menu_layout;
        this.g = R.layout.abc_action_menu_item_layout;
        this.s = new SparseBooleanArray();
        this.x = new androidx.webkit.internal.i(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(androidx.appcompat.view.menu.r rVar, View view, ViewGroup viewGroup) {
        View actionView = rVar.getActionView();
        if (actionView == null || rVar.e()) {
            androidx.appcompat.view.menu.c0 c0Var = view instanceof androidx.appcompat.view.menu.c0 ? (androidx.appcompat.view.menu.c0) view : (androidx.appcompat.view.menu.c0) this.d.inflate(this.g, viewGroup, false);
            c0Var.c(rVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) c0Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.h);
            if (this.w == null) {
                this.w = new h(this);
            }
            actionMenuItemView.setPopupCallback(this.w);
            actionView = (View) c0Var;
        }
        actionView.setVisibility(rVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.LayoutParams)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void d(androidx.appcompat.view.menu.p pVar, boolean z) {
        l();
        g gVar = this.u;
        if (gVar != null && gVar.b()) {
            gVar.i.dismiss();
        }
        androidx.appcompat.view.menu.a0 a0Var = this.e;
        if (a0Var != null) {
            a0Var.d(pVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void e(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i = ((ActionMenuPresenter$SavedState) parcelable).a) > 0 && (menuItemFindItem = this.c.findItem(i)) != null) {
            f((androidx.appcompat.view.menu.h0) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.b0
    public final boolean f(androidx.appcompat.view.menu.h0 h0Var) {
        boolean z;
        if (h0Var.hasVisibleItems()) {
            androidx.appcompat.view.menu.h0 h0Var2 = h0Var;
            while (true) {
                androidx.appcompat.view.menu.p pVar = h0Var2.z;
                if (pVar == this.c) {
                    break;
                }
                h0Var2 = (androidx.appcompat.view.menu.h0) pVar;
            }
            androidx.appcompat.view.menu.r rVar = h0Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof androidx.appcompat.view.menu.c0) && ((androidx.appcompat.view.menu.c0) childAt).getItemData() == rVar) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                this.y = h0Var.A.a;
                int size = h0Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = h0Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                g gVar = new g(this, this.b, h0Var, view);
                this.u = gVar;
                gVar.g = z;
                androidx.appcompat.view.menu.x xVar = gVar.i;
                if (xVar != null) {
                    xVar.p(z);
                }
                g gVar2 = this.u;
                if (!gVar2.b()) {
                    if (gVar2.e == null) {
                        com.braze.l1.a("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    gVar2.d(0, 0, false, false);
                }
                androidx.appcompat.view.menu.a0 a0Var = this.e;
                if (a0Var != null) {
                    a0Var.g(h0Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final Parcelable g() {
        ActionMenuPresenter$SavedState actionMenuPresenter$SavedState = new ActionMenuPresenter$SavedState();
        actionMenuPresenter$SavedState.a = this.y;
        return actionMenuPresenter$SavedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.b0
    public final void i(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.h;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.p pVar = this.c;
            if (pVar != null) {
                pVar.i();
                ArrayList arrayListL = this.c.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    androidx.appcompat.view.menu.r rVar = (androidx.appcompat.view.menu.r) arrayListL.get(i2);
                    if ((rVar.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        androidx.appcompat.view.menu.r itemData = childAt instanceof androidx.appcompat.view.menu.c0 ? ((androidx.appcompat.view.menu.c0) childAt).getItemData() : null;
                        View viewA = a(rVar, childAt, viewGroup);
                        if (rVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.h).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.j) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.h).requestLayout();
        androidx.appcompat.view.menu.p pVar2 = this.c;
        if (pVar2 != null) {
            pVar2.i();
            ArrayList arrayList2 = pVar2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                androidx.core.view.c cVar = ((androidx.appcompat.view.menu.r) arrayList2.get(i3)).A;
                if (cVar != null) {
                    cVar.a = this;
                }
            }
        }
        androidx.appcompat.view.menu.p pVar3 = this.c;
        if (pVar3 != null) {
            pVar3.i();
            arrayList = pVar3.j;
        }
        if (this.m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((androidx.appcompat.view.menu.r) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        j jVar = this.j;
        if (z2) {
            if (jVar == null) {
                this.j = new j(this, this.a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.j.getParent();
            if (viewGroup3 != this.h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.h;
                j jVar2 = this.j;
                actionMenuView.getClass();
                ActionMenuView.LayoutParams layoutParamsJ = ActionMenuView.j();
                layoutParamsJ.a = true;
                actionMenuView.addView(jVar2, layoutParamsJ);
            }
        } else if (jVar != null) {
            Object parent = jVar.getParent();
            Object obj = this.h;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.j);
            }
        }
        ((ActionMenuView) this.h).setOverflowReserved(this.m);
    }

    @Override // androidx.appcompat.view.menu.b0
    public final boolean j() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        l lVar = this;
        androidx.appcompat.view.menu.p pVar = lVar.c;
        if (pVar != null) {
            arrayListL = pVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = lVar.q;
        int i3 = lVar.p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) lVar.h;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            androidx.appcompat.view.menu.r rVar = (androidx.appcompat.view.menu.r) arrayListL.get(i4);
            int i7 = rVar.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (lVar.r && rVar.C) {
                i2 = 0;
            }
            i4++;
        }
        if (lVar.m && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = lVar.s;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            androidx.appcompat.view.menu.r rVar2 = (androidx.appcompat.view.menu.r) arrayListL.get(i9);
            int i11 = rVar2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = rVar2.b;
            if (z3) {
                View viewA = lVar.a(rVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                rVar2.g(z);
            } else if ((i11 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i12);
                boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                if (z5) {
                    View viewA2 = lVar.a(rVar2, null, viewGroup);
                    viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewA2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z5 &= i3 + i10 > 0;
                }
                if (z5 && i12 != 0) {
                    sparseBooleanArray.put(i12, true);
                } else if (z4) {
                    sparseBooleanArray.put(i12, false);
                    for (int i13 = 0; i13 < i9; i13++) {
                        androidx.appcompat.view.menu.r rVar3 = (androidx.appcompat.view.menu.r) arrayListL.get(i13);
                        if (rVar3.b == i12) {
                            if ((rVar3.x & 32) == 32) {
                                i8++;
                            }
                            rVar3.g(false);
                        }
                    }
                }
                if (z5) {
                    i8--;
                }
                rVar2.g(z5);
            } else {
                rVar2.g(false);
                i9++;
                i = 2;
                lVar = this;
                z = true;
            }
            i9++;
            i = 2;
            lVar = this;
            z = true;
        }
        return z;
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void k(Context context, androidx.appcompat.view.menu.p pVar) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = pVar;
        Resources resources = context.getResources();
        com.google.firebase.platforminfo.c cVarK = com.google.firebase.platforminfo.c.k(context);
        if (!this.n) {
            this.m = true;
        }
        this.o = ((Context) cVarK.b).getResources().getDisplayMetrics().widthPixels / 2;
        this.q = cVarK.m();
        int measuredWidth = this.o;
        if (this.m) {
            if (this.j == null) {
                j jVar = new j(this, this.a);
                this.j = jVar;
                if (this.l) {
                    jVar.setImageDrawable(this.k);
                    this.k = null;
                    this.l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.j.getMeasuredWidth();
        } else {
            this.j = null;
        }
        this.p = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        Object obj;
        i iVar = this.v;
        if (iVar != null && (obj = this.h) != null) {
            ((View) obj).removeCallbacks(iVar);
            this.v = null;
            return true;
        }
        g gVar = this.t;
        if (gVar == null) {
            return false;
        }
        if (gVar.b()) {
            gVar.i.dismiss();
        }
        return true;
    }

    public final boolean m() {
        g gVar = this.t;
        return gVar != null && gVar.b();
    }

    public final boolean n() {
        androidx.appcompat.view.menu.p pVar;
        int i = 0;
        if (this.m && !m() && (pVar = this.c) != null && this.h != null && this.v == null) {
            pVar.i();
            if (!pVar.j.isEmpty()) {
                i iVar = new i(i, this, new g(this, this.b, this.c, this.j));
                this.v = iVar;
                ((View) this.h).post(iVar);
                return true;
            }
        }
        return false;
    }
}
