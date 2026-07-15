package com.google.common.base;

import androidx.camera.camera2.pipe.g1;
import com.google.firebase.crashlytics.internal.model.t1;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements l, Serializable {
    public final Object a;

    public o(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return t1.x(this.a, ((o) obj).a);
        }
        return false;
    }

    @Override // com.google.common.base.l
    public final Object get() {
        return this.a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return g1.t(new StringBuilder("Suppliers.ofInstance("), this.a, ")");
    }
}
