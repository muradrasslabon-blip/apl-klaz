package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements androidx.compose.runtime.tooling.c, Iterable, kotlin.jvm.internal.markers.a {
    public int b;
    public int d;
    public int e;
    public boolean g;
    public int h;
    public HashMap j;
    public androidx.collection.c0 k;
    public int[] a = new int[0];
    public Object[] c = new Object[0];
    public final Object f = new Object();
    public ArrayList i = new ArrayList();

    public final b h(int i) {
        if (this.g) {
            t.a("use active SlotWriter to create an anchor location instead");
        }
        if (i < 0 || i >= this.b) {
            m1.a("Parameter index is out of range");
        }
        ArrayList arrayList = this.i;
        int iE = e2.e(arrayList, i, this.b);
        if (iE >= 0) {
            return (b) arrayList.get(iE);
        }
        b bVar = new b(i);
        arrayList.add(-(iE + 1), bVar);
        return bVar;
    }

    public final int i(b bVar) {
        if (this.g) {
            t.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!bVar.a()) {
            m1.a("Anchor refers to a group that was removed");
        }
        return bVar.a;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new o0(this, 0, this.b);
    }

    public final void j() {
        this.j = new HashMap();
    }

    public final b2 k() {
        if (this.g) {
            com.braze.l1.a("Cannot read while a writer is pending");
            return null;
        }
        this.e++;
        return new b2(this);
    }

    public final f2 l() {
        if (this.g) {
            t.a("Cannot start a writer when another writer is pending");
        }
        if (this.e > 0) {
            t.a("Cannot start a writer when a reader is pending");
        }
        this.g = true;
        this.h++;
        return new f2(this);
    }

    public final boolean m(b bVar) {
        int iE;
        return bVar.a() && (iE = e2.e(this.i, bVar.a, this.b)) >= 0 && kotlin.jvm.internal.n.d(this.i.get(iE), bVar);
    }

    public final p0 n(int i) {
        int i2;
        ArrayList arrayList;
        int iE;
        HashMap map = this.j;
        if (map != null) {
            if (this.g) {
                t.a("use active SlotWriter to crate an anchor for location instead");
            }
            b bVar = (i < 0 || i >= (i2 = this.b) || (iE = e2.e((arrayList = this.i), i, i2)) < 0) ? null : (b) arrayList.get(iE);
            if (bVar != null) {
                return (p0) map.get(bVar);
            }
        }
        return null;
    }

    @Override // androidx.compose.runtime.tooling.c
    public final Iterable d() {
        return this;
    }
}
