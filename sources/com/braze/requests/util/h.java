package com.braze.requests.util;

import com.braze.support.BrazeImageUtils;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ h(int i, int i2, int i3) {
        this.a = i3;
        this.b = i;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return g.b(this.b, this.c);
            case 1:
                return BrazeImageUtils.getRemoteBitmap$lambda$19(this.b, this.c);
            case 2:
                return BrazeImageUtils.getDestinationHeightAndWidthPixels$lambda$23(this.b, this.c);
            case 3:
                return BrazeImageUtils.getLocalBitmap$lambda$12(this.b, this.c);
            case 4:
                return ContentCardAdapter.markOnScreenCardsAsRead$lambda$5(this.b, this.c);
            default:
                return DefaultInAppMessageViewWrapper.ViewOnLayoutChangeListenerC00382.onLayoutChange$lambda$0(this.b, this.c);
        }
    }
}
