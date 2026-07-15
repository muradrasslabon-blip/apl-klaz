package com.google.common.base;

import androidx.camera.camera2.pipe.g1;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements l, Serializable {
    public final transient Object a = new Object();
    public final l b;
    public volatile transient boolean c;
    public transient Object d;

    public m(l lVar) {
        lVar.getClass();
        this.b = lVar;
    }

    @Override // com.google.common.base.l
    public final Object get() {
        if (!this.c) {
            synchronized (this.a) {
                try {
                    if (!this.c) {
                        Object obj = this.b.get();
                        this.d = obj;
                        this.c = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.d;
    }

    public final String toString() {
        return g1.t(new StringBuilder("Suppliers.memoize("), this.c ? g1.t(new StringBuilder("<supplier that returned "), this.d, ">") : this.b, ")");
    }
}
