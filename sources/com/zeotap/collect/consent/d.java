package com.zeotap.collect.consent;

import okhttp3.internal.platform.android.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Thread {
    public final /* synthetic */ e a;

    public d(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(100L);
        } catch (Exception e) {
            g.v(e.getMessage(), new Object[0]);
        }
        g.q("resolveTCFV2Consent callback on BG Thread", new Object[0]);
        e eVar = this.a;
        eVar.b.b(eVar.a);
    }
}
