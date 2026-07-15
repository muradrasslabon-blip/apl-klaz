package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a;
    public Iterator b;
    public final Object c;

    public j0(kotlin.sequences.o oVar) {
        this.a = 1;
        this.c = oVar;
        this.b = oVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                Object next = this.b.next();
                ArrayList arrayList = (ArrayList) obj;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                androidx.collection.d1 d1Var = viewGroup != null ? new androidx.collection.d1(viewGroup, 1) : null;
                if (d1Var == null || !d1Var.hasNext()) {
                    while (!this.b.hasNext() && !arrayList.isEmpty()) {
                        this.b = (Iterator) kotlin.collections.e0.U(arrayList);
                        kotlin.collections.b0.y(arrayList);
                    }
                } else {
                    arrayList.add(this.b);
                    this.b = d1Var;
                }
                return next;
            default:
                return ((kotlin.sequences.o) obj).b.invoke(this.b.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public j0(androidx.collection.d1 d1Var) {
        this.a = 0;
        this.c = new ArrayList();
        this.b = d1Var;
    }
}
