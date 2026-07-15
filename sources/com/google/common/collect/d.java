package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class d implements Iterator {
    public final /* synthetic */ int a = 0;
    public final Iterator b;
    public Object c;
    public final /* synthetic */ Object d;

    public d(m mVar) {
        this.d = mVar;
        Collection collection = mVar.b;
        this.c = collection;
        this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        m mVar = (m) this.d;
        mVar.c();
        if (mVar.b == ((Collection) this.c)) {
            return;
        }
        androidx.camera.core.internal.c.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Iterator it = this.b;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.c = (Collection) entry.getValue();
                return ((e) this.d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.c = entry2;
                return entry2.getKey();
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (i) {
            case 0:
                ebk.data.repository.messagebox.j.R("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                it.remove();
                ((e) obj).d.e -= ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                ebk.data.repository.messagebox.j.R("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                it.remove();
                ((f) obj).b.e -= collection.size();
                collection.clear();
                this.c = null;
                break;
            default:
                it.remove();
                m mVar = (m) obj;
                mVar.e.e--;
                mVar.d();
                break;
        }
    }

    public d(m mVar, ListIterator listIterator) {
        this.d = mVar;
        this.c = mVar.b;
        this.b = listIterator;
    }

    public d(f fVar, Iterator it) {
        this.b = it;
        this.d = fVar;
    }

    public d(e eVar) {
        this.d = eVar;
        this.b = eVar.c.entrySet().iterator();
    }
}
