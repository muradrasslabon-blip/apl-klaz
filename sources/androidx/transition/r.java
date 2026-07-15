package androidx.transition;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements k0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;

    public r(View view, ArrayList arrayList) {
        this.a = view;
        this.b = arrayList;
    }

    @Override // androidx.transition.k0
    public final void e(Transition transition) {
        transition.D(this);
        transition.a(this);
    }

    @Override // androidx.transition.k0
    public final void f(Transition transition) {
        transition.D(this);
        this.a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // androidx.transition.k0
    public final void a() {
    }

    @Override // androidx.transition.k0
    public final void d() {
    }

    @Override // androidx.transition.k0
    public final void g(Transition transition) {
    }
}
