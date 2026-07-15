package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public final i a;
    public final Throwable b;

    public d0(i iVar) {
        this.a = iVar;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        i iVar = this.a;
        if (iVar != null && iVar == d0Var.a) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || d0Var.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public d0(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
