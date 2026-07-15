package com.adyen.checkout.sessions.core;

import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.checkout.core.Environment;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final SessionSetupResponse a;
    public final Environment b;
    public final String c;

    public a(SessionSetupResponse sessionSetupResponse, Environment environment, String str) {
        sessionSetupResponse.getClass();
        environment.getClass();
        str.getClass();
        this.a = sessionSetupResponse;
        this.b = environment;
        this.c = str;
    }

    public final PaymentMethod a(String str) {
        PaymentMethodsApiResponse paymentMethodsApiResponse = this.a.getPaymentMethodsApiResponse();
        Object obj = null;
        List<PaymentMethod> paymentMethods = paymentMethodsApiResponse != null ? paymentMethodsApiResponse.getPaymentMethods() : null;
        if (paymentMethods == null) {
            paymentMethods = g0.a;
        }
        Iterator<T> it = paymentMethods.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (n.d(((PaymentMethod) next).getType(), str)) {
                obj = next;
                break;
            }
        }
        return (PaymentMethod) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && n.d(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 961)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CheckoutSession(sessionSetupResponse=");
        sb.append(this.a);
        sb.append(", order=null, environment=");
        sb.append(this.b);
        sb.append(", clientKey=");
        return b0.d(this.c, ")", sb);
    }
}
