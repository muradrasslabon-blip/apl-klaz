package com.adyen.checkout.adyen3ds2.internal.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.adyen.checkout.ui.core.internal.ui.k;
import com.adyen.checkout.ui.core.internal.ui.l;
import com.adyen.checkout.ui.core.internal.ui.view.PaymentInProgressView;
import com.adyen.checkout.ui.core.internal.ui.x;
import com.adyen.threeds2.ChallengeResult;
import com.adyen.threeds2.ChallengeStatusHandler;
import com.braze.l1;
import kotlin.c0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements x, ChallengeStatusHandler {
    public static final c a = new c();
    public static final c b = new c();
    public static h c;
    public static ChallengeResult d;

    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public k a(l lVar, LayoutInflater layoutInflater) {
        return com.adyen.checkout.components.core.internal.util.a.B(this, lVar, layoutInflater);
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.x
    public k b(l lVar, Context context) {
        lVar.getClass();
        boolean zEquals = lVar.equals(a.a);
        AttributeSet attributeSet = null;
        if (zEquals) {
            return new PaymentInProgressView(context, attributeSet, 6, 0);
        }
        l1.a("Unsupported view type");
        return null;
    }

    @Override // com.adyen.threeds2.ChallengeStatusHandler
    public void onCompletion(ChallengeResult challengeResult) {
        challengeResult.getClass();
        h hVar = c;
        c0 c0Var = null;
        if (hVar != null) {
            hVar.onCompletion(challengeResult);
            d = null;
            c0Var = c0.a;
        }
        if (c0Var == null) {
            d = challengeResult;
        }
    }
}
