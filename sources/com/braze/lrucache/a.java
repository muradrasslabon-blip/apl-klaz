package com.braze.lrucache;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Callable {
    public final /* synthetic */ f a;

    public a(f fVar) {
        this.a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.a) {
            try {
                f fVar = this.a;
                if (fVar.i == null) {
                    return null;
                }
                while (fVar.h > fVar.f) {
                    fVar.d((String) ((Map.Entry) fVar.j.entrySet().iterator().next()).getKey());
                }
                if (this.a.a()) {
                    this.a.d();
                    this.a.k = 0;
                }
                return null;
            } finally {
            }
        }
    }
}
