package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements Iterator {
    public final /* synthetic */ int a;
    public int b = -1;
    public boolean c;
    public Iterator d;
    public final /* synthetic */ AbstractMap e;

    public /* synthetic */ e1(AbstractMap abstractMap, int i) {
        this.a = i;
        this.e = abstractMap;
    }

    public final Iterator a() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                if (this.d == null) {
                    this.d = ((c1) abstractMap).b.entrySet().iterator();
                }
                break;
            default:
                if (this.d == null) {
                    this.d = ((com.google.protobuf.j1) abstractMap).c.entrySet().iterator();
                }
                break;
        }
        return this.d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                c1 c1Var = (c1) abstractMap;
                if (this.b + 1 < c1Var.a.size() || (!c1Var.b.isEmpty() && a().hasNext())) {
                }
                break;
            default:
                com.google.protobuf.j1 j1Var = (com.google.protobuf.j1) abstractMap;
                if (this.b + 1 < j1Var.b.size() || (!j1Var.c.isEmpty() && a().hasNext())) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                this.c = true;
                int i2 = this.b + 1;
                this.b = i2;
                c1 c1Var = (c1) abstractMap;
                if (i2 >= c1Var.a.size()) {
                }
                break;
            default:
                this.c = true;
                int i3 = this.b + 1;
                this.b = i3;
                com.google.protobuf.j1 j1Var = (com.google.protobuf.j1) abstractMap;
                if (i3 >= j1Var.b.size()) {
                }
                break;
        }
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                c1 c1Var = (c1) abstractMap;
                if (!this.c) {
                    com.braze.l1.a("remove() was called before next()");
                } else {
                    this.c = false;
                    int i2 = c1.f;
                    c1Var.b();
                    if (this.b >= c1Var.a.size()) {
                        a().remove();
                    } else {
                        int i3 = this.b;
                        this.b = i3 - 1;
                        c1Var.i(i3);
                    }
                }
                break;
            default:
                com.google.protobuf.j1 j1Var = (com.google.protobuf.j1) abstractMap;
                if (!this.c) {
                    com.braze.l1.a("remove() was called before next()");
                } else {
                    this.c = false;
                    int i4 = com.google.protobuf.j1.g;
                    j1Var.b();
                    if (this.b >= j1Var.b.size()) {
                        a().remove();
                    } else {
                        int i5 = this.b;
                        this.b = i5 - 1;
                        j1Var.h(i5);
                    }
                }
                break;
        }
    }
}
