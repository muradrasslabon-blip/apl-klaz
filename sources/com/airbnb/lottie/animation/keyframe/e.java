package com.airbnb.lottie.animation.keyframe;

import android.view.animation.Interpolator;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public final b c;
    public com.adyen.checkout.components.core.internal.data.api.j e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = BitmapDescriptorFactory.HUE_RED;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public e(List list) {
        b dVar;
        if (list.isEmpty()) {
            dVar = new com.adyen.checkout.sessions.core.internal.data.model.g(2);
        } else {
            dVar = list.size() == 1 ? new d(list) : new c(list);
        }
        this.c = dVar;
    }

    public final void a(a aVar) {
        this.a.add(aVar);
    }

    public final com.airbnb.lottie.value.a b() {
        com.airbnb.lottie.a aVar = com.airbnb.lottie.d.a;
        return this.c.c();
    }

    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.k();
        }
        return this.h;
    }

    public final float d() {
        Interpolator interpolator;
        com.airbnb.lottie.value.a aVarB = b();
        return (aVarB == null || aVarB.c() || (interpolator = aVarB.d) == null) ? BitmapDescriptorFactory.HUE_RED : interpolator.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        com.airbnb.lottie.value.a aVarB = b();
        return aVarB.c() ? BitmapDescriptorFactory.HUE_RED : (this.d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.e == null && this.c.b(fE) && !l()) {
            return this.f;
        }
        com.airbnb.lottie.value.a aVarB = b();
        Interpolator interpolator = aVarB.e;
        Interpolator interpolator2 = aVarB.f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(aVarB, d()) : h(aVarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f = objG;
        return objG;
    }

    public abstract Object g(com.airbnb.lottie.value.a aVar, float f);

    public Object h(com.airbnb.lottie.value.a aVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        com.airbnb.lottie.a aVar = com.airbnb.lottie.d.a;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                com.airbnb.lottie.a aVar2 = com.airbnb.lottie.d.a;
                return;
            } else {
                ((a) arrayList.get(i)).a();
                i++;
            }
        }
    }

    public void j(float f) {
        com.airbnb.lottie.a aVar = com.airbnb.lottie.d.a;
        b bVar = this.c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = bVar.h();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = bVar.h();
            }
            f = this.g;
        } else if (f > c()) {
            f = c();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (bVar.e(f)) {
            i();
        }
    }

    public final void k(com.adyen.checkout.components.core.internal.data.api.j jVar) {
        com.adyen.checkout.components.core.internal.data.api.j jVar2 = this.e;
        if (jVar2 != null) {
            jVar2.getClass();
        }
        this.e = jVar;
    }

    public boolean l() {
        return false;
    }
}
