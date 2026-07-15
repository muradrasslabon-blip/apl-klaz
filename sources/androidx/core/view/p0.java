package androidx.core.view;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public p0() {
        if (androidx.work.impl.model.f.b == null) {
            androidx.work.impl.model.f.b = new androidx.work.impl.model.f(9);
        }
    }

    public int a(int i) {
        if (i < this.c) {
            return ((ByteBuffer) this.d).getShort(this.b + i);
        }
        return 0;
    }

    public void b() {
        if (((kotlin.collections.builders.f) this.d).h == this.c) {
            return;
        }
        androidx.camera.core.internal.c.g();
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i = this.a;
            kotlin.collections.builders.f fVar = (kotlin.collections.builders.f) this.d;
            if (i >= fVar.f || fVar.c[i] >= 0) {
                return;
            } else {
                this.a = i + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.b) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.b) {
            tag = c(view);
        } else {
            tag = view.getTag(this.a);
            if (!((Class) this.d).isInstance(tag)) {
                tag = null;
            }
        }
        if (h(tag, obj)) {
            b bVarH = ViewCompat.h(view);
            if (bVarH == null) {
                bVarH = new b();
            }
            ViewCompat.d0(view, bVarH);
            view.setTag(this.a, obj);
            ViewCompat.N(this.c, view);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.a < ((kotlin.collections.builders.f) this.d).f;
    }

    public void remove() {
        kotlin.collections.builders.f fVar = (kotlin.collections.builders.f) this.d;
        b();
        if (this.b == -1) {
            com.braze.l1.a("Call next() before removing element from the iterator.");
            return;
        }
        fVar.c();
        fVar.l(this.b);
        this.b = -1;
        this.c = fVar.h;
    }
}
