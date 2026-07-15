package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public final ArrayList a;

    public b2(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }

    public static String d(b2 b2Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = b2Var.a.iterator();
        while (it.hasNext()) {
            arrayList.add(((y1) it.next()).getClass().getSimpleName());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            while (true) {
                sb.append((CharSequence) it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " | ");
            }
        }
        return sb.toString();
    }

    public final boolean a(Class cls) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((y1) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public final y1 b(Class cls) {
        for (y1 y1Var : this.a) {
            if (y1Var.getClass() == cls) {
                return y1Var;
            }
        }
        return null;
    }

    public final ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (y1 y1Var : this.a) {
            if (cls.isAssignableFrom(y1Var.getClass())) {
                arrayList.add(y1Var);
            }
        }
        return arrayList;
    }
}
