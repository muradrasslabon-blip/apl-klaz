package androidx.fragment.app;

import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends androidx.lifecycle.k1 {
    public static final l1 h = new l1();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public m1(boolean z) {
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m1.class == obj.getClass()) {
            m1 m1Var = (m1) obj;
            if (this.b.equals(m1Var.b) && this.c.equals(m1Var.c) && this.d.equals(m1Var.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.k1
    public final void g6() {
        if (FragmentManager.L(3)) {
            toString();
        }
        this.f = true;
    }

    public final void h6(Fragment fragment) {
        if (this.g) {
            FragmentManager.L(2);
            return;
        }
        String str = fragment.mWho;
        HashMap map = this.b;
        if (map.containsKey(str)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (FragmentManager.L(2)) {
            fragment.toString();
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final void i6(String str, boolean z) {
        FragmentManager.L(3);
        j6(str, z);
    }

    public final void j6(String str, boolean z) {
        HashMap map = this.c;
        m1 m1Var = (m1) map.get(str);
        if (m1Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(m1Var.c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m1Var.i6((String) it.next(), true);
                }
            }
            m1Var.g6();
            map.remove(str);
        }
        HashMap map2 = this.d;
        ViewModelStore viewModelStore = (ViewModelStore) map2.get(str);
        if (viewModelStore != null) {
            viewModelStore.a();
            map2.remove(str);
        }
    }

    public final void k6(Fragment fragment) {
        if (this.g) {
            FragmentManager.L(2);
        } else {
            if (this.b.remove(fragment.mWho) == null || !FragmentManager.L(2)) {
                return;
            }
            fragment.toString();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
