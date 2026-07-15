package androidx.compose.runtime.internal;

import androidx.compose.runtime.w1;
import androidx.compose.runtime.x1;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements w1 {
    public final Set a;
    public final androidx.compose.runtime.collection.b b = new androidx.compose.runtime.collection.b(new x1[16], 0);

    public e(Set set) {
        this.a = set;
    }

    @Override // androidx.compose.runtime.w1
    public final void a() {
        androidx.compose.runtime.collection.b bVar = this.b;
        Object[] objArr = bVar.a;
        int i = bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            w1 w1Var = ((x1) objArr[i2]).a;
            this.a.remove(w1Var);
            w1Var.a();
        }
    }

    @Override // androidx.compose.runtime.w1
    public final void b() {
    }

    @Override // androidx.compose.runtime.w1
    public final void c() {
    }
}
