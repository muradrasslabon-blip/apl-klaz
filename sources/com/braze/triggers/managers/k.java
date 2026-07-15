package com.braze.triggers.managers;

import android.net.Uri;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageWebViewClientListener;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ String c;

    public /* synthetic */ k(Uri uri, String str, int i) {
        this.a = i;
        this.b = uri;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        Uri uri = this.b;
        switch (i) {
            case 0:
                return b.a(uri, str);
            case 1:
                return DefaultBannerWebViewClientListener.onOtherUrlAction$lambda$4(uri, str);
            default:
                return DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$9(uri, str);
        }
    }
}
