package androidx.compose.runtime.snapshots;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.s0;
import kotlin.collections.t0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements ListIterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final /* synthetic */ Object c;

    public f0(t0 t0Var, int i) {
        this.c = t0Var;
        this.b = ((List) t0Var.b).listIterator(kotlin.collections.c0.B(i, t0Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            case 1:
                ListIterator listIterator = (ListIterator) this.b;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                if (((kotlin.jvm.internal.h0) obj).a < ((g0) this.c).d - 1) {
                }
                break;
        }
        return ((ListIterator) obj).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                if (((kotlin.jvm.internal.h0) obj).a >= 0) {
                }
                break;
        }
        return ((ListIterator) obj).hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                kotlin.jvm.internal.h0 h0Var = (kotlin.jvm.internal.h0) obj;
                int i2 = h0Var.a + 1;
                g0 g0Var = (g0) this.c;
                q.a(i2, g0Var.d);
                h0Var.a = i2;
                break;
        }
        return ((ListIterator) obj).previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((kotlin.jvm.internal.h0) obj2).a + 1;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((s0) obj).size();
                break;
            default:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((t0) obj).size();
                break;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                kotlin.jvm.internal.h0 h0Var = (kotlin.jvm.internal.h0) obj;
                int i2 = h0Var.a;
                g0 g0Var = (g0) this.c;
                q.a(i2, g0Var.d);
                h0Var.a = i2 - 1;
                break;
        }
        return ((ListIterator) obj).next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((kotlin.jvm.internal.h0) obj2).a;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((s0) obj).size();
                break;
            default:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((t0) obj).size();
                break;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            case 1:
                ((ListIterator) this.b).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            case 1:
                ((ListIterator) this.b).set(obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f0(s0 s0Var, int i) {
        this.c = s0Var;
        this.b = s0Var.a.listIterator(kotlin.collections.c0.B(i, s0Var));
    }

    public f0(kotlin.jvm.internal.h0 h0Var, g0 g0Var) {
        this.b = h0Var;
        this.c = g0Var;
    }
}
