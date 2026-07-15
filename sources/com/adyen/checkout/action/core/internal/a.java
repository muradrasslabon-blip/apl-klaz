package com.adyen.checkout.action.core.internal;

import androidx.work.impl.constraints.trackers.e;
import com.adyen.checkout.core.Environment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends e {
    public final com.adyen.checkout.action.core.a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Environment environment, String str) {
        super(str, 0, environment);
        environment.getClass();
        str.getClass();
        this.f = new com.adyen.checkout.action.core.a(environment, str);
    }
}
