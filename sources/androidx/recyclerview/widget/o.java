package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends g1 {
    public static TimeInterpolator s;
    public boolean g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public final ArrayList q;
    public final ArrayList r;

    public o() {
        this.a = null;
        this.b = new ArrayList();
        this.c = 120L;
        this.d = 120L;
        this.e = 250L;
        this.f = 250L;
        this.g = true;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
    }

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((d2) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.g1
    public final boolean a(d2 d2Var, d2 d2Var2, androidx.compose.material.r0 r0Var, androidx.compose.material.r0 r0Var2) {
        int i;
        int i2;
        int i3 = r0Var.b;
        int i4 = r0Var.c;
        if (d2Var2.shouldIgnore()) {
            int i5 = r0Var.b;
            i2 = r0Var.c;
            i = i5;
        } else {
            i = r0Var2.b;
            i2 = r0Var2.c;
        }
        if (d2Var == d2Var2) {
            return g(d2Var, i3, i4, i, i2);
        }
        float translationX = d2Var.itemView.getTranslationX();
        float translationY = d2Var.itemView.getTranslationY();
        float alpha = d2Var.itemView.getAlpha();
        l(d2Var);
        d2Var.itemView.setTranslationX(translationX);
        d2Var.itemView.setTranslationY(translationY);
        d2Var.itemView.setAlpha(alpha);
        l(d2Var2);
        d2Var2.itemView.setTranslationX(-((int) ((i - i3) - translationX)));
        d2Var2.itemView.setTranslationY(-((int) ((i2 - i4) - translationY)));
        d2Var2.itemView.setAlpha(BitmapDescriptorFactory.HUE_RED);
        m mVar = new m();
        mVar.a = d2Var;
        mVar.b = d2Var2;
        mVar.c = i3;
        mVar.d = i4;
        mVar.e = i;
        mVar.f = i2;
        this.k.add(mVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.g1
    public final void d(d2 d2Var) {
        View view = d2Var.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((n) arrayList.get(size)).a == d2Var) {
                view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                c(d2Var);
                arrayList.remove(size);
            }
        }
        j(this.k, d2Var);
        if (this.h.remove(d2Var)) {
            view.setAlpha(1.0f);
            c(d2Var);
        }
        if (this.i.remove(d2Var)) {
            view.setAlpha(1.0f);
            c(d2Var);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, d2Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((n) arrayList5.get(size4)).a == d2Var) {
                    view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                    c(d2Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(d2Var)) {
                view.setAlpha(1.0f);
                c(d2Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(d2Var);
        this.o.remove(d2Var);
        this.r.remove(d2Var);
        this.p.remove(d2Var);
        i();
    }

    @Override // androidx.recyclerview.widget.g1
    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            n nVar = (n) arrayList.get(size);
            View view = nVar.a.itemView;
            view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
            c(nVar.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((d2) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            d2 d2Var = (d2) arrayList3.get(size3);
            d2Var.itemView.setAlpha(1.0f);
            c(d2Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            m mVar = (m) arrayList4.get(size4);
            d2 d2Var2 = mVar.a;
            if (d2Var2 != null) {
                k(mVar, d2Var2);
            }
            d2 d2Var3 = mVar.b;
            if (d2Var3 != null) {
                k(mVar, d2Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    n nVar2 = (n) arrayList6.get(size6);
                    View view2 = nVar2.a.itemView;
                    view2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    view2.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                    c(nVar2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    d2 d2Var4 = (d2) arrayList8.get(size8);
                    d2Var4.itemView.setAlpha(1.0f);
                    c(d2Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    m mVar2 = (m) arrayList10.get(size10);
                    d2 d2Var5 = mVar2.a;
                    if (d2Var5 != null) {
                        k(mVar2, d2Var5);
                    }
                    d2 d2Var6 = mVar2.b;
                    if (d2Var6 != null) {
                        k(mVar2, d2Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                androidx.transition.l0.o();
            }
        }
    }

    @Override // androidx.recyclerview.widget.g1
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(d2 d2Var, int i, int i2, int i3, int i4) {
        View view = d2Var.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) d2Var.itemView.getTranslationY());
        l(d2Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(d2Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        n nVar = new n();
        nVar.a = d2Var;
        nVar.b = translationX;
        nVar.c = translationY;
        nVar.d = i3;
        nVar.e = i4;
        this.j.add(nVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            androidx.transition.l0.o();
        }
    }

    public final void j(ArrayList arrayList, d2 d2Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m mVar = (m) arrayList.get(size);
            if (k(mVar, d2Var) && mVar.a == null && mVar.b == null) {
                arrayList.remove(mVar);
            }
        }
    }

    public final boolean k(m mVar, d2 d2Var) {
        if (mVar.b == d2Var) {
            mVar.b = null;
        } else {
            if (mVar.a != d2Var) {
                return false;
            }
            mVar.a = null;
        }
        d2Var.itemView.setAlpha(1.0f);
        d2Var.itemView.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        d2Var.itemView.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        c(d2Var);
        return true;
    }

    public final void l(d2 d2Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        d2Var.itemView.animate().setInterpolator(s);
        d(d2Var);
    }
}
