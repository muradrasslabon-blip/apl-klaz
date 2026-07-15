package androidx.viewpager2.adapter;

import android.view.ViewParent;
import androidx.camera.camera2.pipe.g1;
import androidx.collection.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public c a;
    public d b;
    public androidx.savedstate.a c;
    public ViewPager2 d;
    public long e = -1;
    public final /* synthetic */ f f;

    public e(f fVar) {
        this.f = fVar;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        com.google.firebase.datatransport.c.b(parent, "Expected ViewPager2 instance. Got: ");
        return null;
    }

    public final void b(boolean z) {
        int currentItem;
        Fragment fragment;
        f fVar = this.f;
        b bVar = fVar.g;
        u uVar = fVar.c;
        FragmentManager fragmentManager = fVar.b;
        if (fragmentManager.P() || this.d.getScrollState() != 0 || uVar.d() || fVar.getItemCount() == 0 || (currentItem = this.d.getCurrentItem()) >= fVar.getItemCount()) {
            return;
        }
        long j = currentItem;
        if ((j != this.e || z) && (fragment = (Fragment) uVar.b(j)) != null && fragment.isAdded()) {
            this.e = j;
            fragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
            ArrayList<List> arrayList = new ArrayList();
            Fragment fragment2 = null;
            for (int i = 0; i < uVar.h(); i++) {
                long jE = uVar.e(i);
                Fragment fragment3 = (Fragment) uVar.i(i);
                if (fragment3.isAdded()) {
                    if (jE != this.e) {
                        aVar.i(fragment3, Lifecycle.State.STARTED);
                        bVar.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = bVar.a.iterator();
                        if (it.hasNext()) {
                            throw g1.k(it);
                        }
                        arrayList.add(arrayList2);
                    } else {
                        fragment2 = fragment3;
                    }
                    fragment3.setMenuVisibility(jE == this.e);
                }
            }
            if (fragment2 != null) {
                aVar.i(fragment2, Lifecycle.State.RESUMED);
                bVar.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = bVar.a.iterator();
                if (it2.hasNext()) {
                    throw g1.k(it2);
                }
                arrayList.add(arrayList3);
            }
            if (aVar.a.isEmpty()) {
                return;
            }
            aVar.m();
            Collections.reverse(arrayList);
            for (List list : arrayList) {
                bVar.getClass();
                b.a(list);
            }
        }
    }
}
