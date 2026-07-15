package com.adyen.checkout.sessions.core.internal;

import com.adyen.checkout.sessions.core.SessionPaymentResult;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends l {
    public final SessionPaymentResult a;

    public i(SessionPaymentResult sessionPaymentResult) {
        this.a = sessionPaymentResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.a.equals(((i) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotFullyPaidOrder(result=" + this.a + ")";
    }
}
