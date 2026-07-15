package com.adyen.checkout.components.core.internal.ui;

import android.app.Activity;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.exception.CancellationException;
import kotlinx.coroutines.flow.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface a extends b {
    h b();

    void i(CancellationException cancellationException);

    void l(Action action, Activity activity);
}
