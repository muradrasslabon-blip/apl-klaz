package com.braze.images;

import android.net.Uri;
import com.braze.support.BrazeImageUtils;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.actions.UriAction;
import com.braze.ui.actions.brazeactions.BrazeActionParser;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ h(Uri uri, int i) {
        this.a = i;
        this.b = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Uri uri = this.b;
        switch (i) {
            case 0:
                return DefaultBrazeImageLoader.shouldSkipCaching$lambda$3(uri);
            case 1:
                return BrazeImageUtils.getLocalBitmap$lambda$8(uri);
            case 2:
                return BrazeImageUtils.getBitmap$lambda$7(uri);
            case 3:
                return BrazeImageUtils.getLocalBitmap$lambda$9(uri);
            case 4:
                return BrazeWebViewClient.handleUrlOverride$lambda$8(uri);
            case 5:
                return BrazeWebViewClient.handleQueryAction$lambda$10(uri);
            case 6:
                return UriAction.openUriWithActionViewFromPush$lambda$6(uri);
            case 7:
                return BrazeActionParser.getBrazeActionVersionAndJson$lambda$7(uri);
            case 8:
                return BrazeActionParser.execute$lambda$3(uri);
            default:
                return BrazeActionParser.execute$lambda$4(uri);
        }
    }
}
