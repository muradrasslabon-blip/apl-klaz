package com.adyen.checkout.action.core;

import androidx.work.impl.constraints.trackers.e;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.AnalyticsConfiguration;
import com.adyen.checkout.components.core.internal.Configuration;
import com.adyen.checkout.core.Environment;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {
    public final HashMap f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Environment environment, String str) {
        super(str, 0, environment);
        environment.getClass();
        str.getClass();
        this.f = new HashMap();
    }

    @Override // androidx.work.impl.constraints.trackers.e
    public final Configuration b() {
        return new GenericActionConfiguration((Locale) this.a, (Environment) this.b, (String) this.c, (AnalyticsConfiguration) this.d, (Amount) this.e, this.f);
    }
}
