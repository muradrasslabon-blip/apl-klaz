package com.confiant.android.sdk;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q4 {
    public final WeakReference a;
    public final int b;

    public q4(View view) {
        int iIdentityHashCode = (System.identityHashCode(view) ^ 17) ^ (view != null ? view.hashCode() : 0);
        this.a = new WeakReference(view);
        this.b = iIdentityHashCode;
    }

    public final boolean equals(Object obj) {
        boolean z = this == obj;
        if (z) {
            if (!z) {
                androidx.transition.l0.r();
                return false;
            }
        } else if (!(obj instanceof q4) || this.a.get() != ((q4) obj).a.get()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b;
    }
}
