package androidx.activity;

import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends androidx.navigationevent.g {
    public final c0 a;
    public final LifecycleOwner b;

    public d0(c0 c0Var, LifecycleOwner lifecycleOwner) {
        c0Var.getClass();
        this.a = c0Var;
        this.b = lifecycleOwner;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.n.d(this.a, d0Var.a) && kotlin.jvm.internal.n.d(this.b, d0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        LifecycleOwner lifecycleOwner = this.b;
        return iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.a + ", owner=" + this.b + ')';
    }
}
