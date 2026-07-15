package com.amazon.aps.ads.util;

import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.util.ApsUtils;
import com.amazon.aps.shared.util.ApsAsyncUtil;
import com.amazon.aps.shared.util.ApsResult;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ApsAsyncUtil.ApsReturnRunnable, ApsAsyncUtil.ApsExecutionListener {
    public final /* synthetic */ ApsAd a;

    public /* synthetic */ a(ApsAd apsAd) {
        this.a = apsAd;
    }

    @Override // com.amazon.aps.shared.util.ApsAsyncUtil.ApsExecutionListener
    public void onExecutionCompleted(ApsResult apsResult, Object obj) {
        ApsUtils.Companion.fireAAXImpressionPixel$lambda$2(this.a, apsResult, (Boolean) obj);
    }

    @Override // com.amazon.aps.shared.util.ApsAsyncUtil.ApsReturnRunnable
    public Object run() {
        return ApsUtils.Companion.fireAAXImpressionPixel$lambda$1(this.a);
    }
}
