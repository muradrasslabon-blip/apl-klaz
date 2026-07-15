package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1833pK implements C4W {
    public Message A00;
    public C1832pJ A01;

    public C1833pK() {
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        C1832pJ.A01(this);
    }

    public final C1833pK A01(Message message, C1832pJ c1832pJ) {
        this.A00 = message;
        this.A01 = c1832pJ;
        return this;
    }

    public final void A02() {
        ((Message) AbstractC01163y.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler handler) {
        boolean success = handler.sendMessageAtFrontOfQueue((Message) AbstractC01163y.A01(this.A00));
        A00();
        return success;
    }
}
