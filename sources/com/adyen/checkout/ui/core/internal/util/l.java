package com.adyen.checkout.ui.core.internal.util;

import com.adjust.sdk.OnDeeplinkResolvedListener;
import kotlinx.coroutines.a2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements OnDeeplinkResolvedListener {
    public final /* synthetic */ kotlinx.coroutines.l a;

    @Override // com.adjust.sdk.OnDeeplinkResolvedListener
    public void onDeeplinkResolved(String str) {
        kotlinx.coroutines.l lVar = this.a;
        if (lVar.t() instanceof a2) {
            lVar.resumeWith(str);
        }
    }
}
