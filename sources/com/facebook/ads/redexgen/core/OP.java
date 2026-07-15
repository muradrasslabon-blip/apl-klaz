package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class OP {

    @Nullable
    public static OO A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static OO A00(C1328ge c1328ge) {
        if (A00 == null) {
            A00 = new OO(c1328ge);
        }
        return A00;
    }

    public static void A01(C1328ge c1328ge) {
        if (AbstractC0785Us.A0F(c1328ge)) {
            A03(c1328ge);
        }
    }

    public static void A02(C1328ge c1328ge) {
        if (AbstractC0785Us.A0E(c1328ge)) {
            A03(c1328ge);
        }
    }

    public static void A03(C1328ge c1328ge) {
        if (A01.compareAndSet(false, true)) {
            Y4.A01.execute(new C1431iN(c1328ge));
        }
    }
}
