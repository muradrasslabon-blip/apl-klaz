package androidx.camera.core.processing;

import androidx.collection.a1;
import androidx.compose.foundation.text.input.internal.e0;
import androidx.core.util.Consumer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Consumer {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((Consumer) this.b).getClass();
                ((Consumer) this.b).accept(obj);
                return;
            case 1:
                androidx.core.provider.f fVar = (androidx.core.provider.f) obj;
                if (fVar == null) {
                    fVar = new androidx.core.provider.f(-3);
                }
                ((e0) this.b).z(fVar);
                return;
            default:
                androidx.core.provider.f fVar2 = (androidx.core.provider.f) obj;
                synchronized (androidx.core.provider.g.c) {
                    try {
                        a1 a1Var = androidx.core.provider.g.d;
                        ArrayList arrayList = (ArrayList) a1Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        a1Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((Consumer) arrayList.get(i)).accept(fVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    public /* synthetic */ g() {
        this.a = 0;
    }
}
