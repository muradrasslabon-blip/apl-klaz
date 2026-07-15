package com.braze.ui.actions;

import androidx.appcompat.app.s;
import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageWebViewClientListener;
import com.braze.ui.inappmessage.utils.BackgroundInAppMessagePreparer;
import com.braze.ui.inappmessage.views.InAppMessageBaseView;
import com.braze.ui.support.UriUtils;
import ebk.ui.auth.authentication.e;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        String str = this.b;
        switch (i) {
            case 0:
                return UriAction.getIntentArrayWithConfiguredBackStack$lambda$10(str);
            case 1:
                return UriAction.getIntentArrayWithConfiguredBackStack$lambda$12(str);
            case 2:
                return UriAction.getWebViewActivityIntent$lambda$7(str);
            case 3:
                return BrazeActionParser.getBrazeActionVersionAndJson$lambda$8(str);
            case 4:
                return BrazeActionParser.execute$lambda$2(str);
            case 5:
                return DefaultBannerWebViewClientListener.onOtherUrlAction$lambda$3(str);
            case 6:
                return BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$55(str);
            case 7:
                return DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$6(str);
            case 8:
                return DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$7(str);
            case 9:
                return DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$8(str);
            case 10:
                return BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$12(str);
            case 11:
                return BackgroundInAppMessagePreparer.handleLocalImage$lambda$15(str);
            case 12:
                return BackgroundInAppMessagePreparer.handleLocalImage$lambda$16(str);
            case 13:
                return BackgroundInAppMessagePreparer.prepareInAppMessageWithZippedAssetHtml$lambda$4(str);
            case 14:
                return BackgroundInAppMessagePreparer.prepareInAppMessageWithZippedAssetHtml$lambda$7(str);
            case 15:
                return InAppMessageBaseView.Companion.getAppropriateImageUrl$lambda$0(str);
            case 16:
                return UriUtils.isActivityRegisteredInManifest$lambda$3(str);
            case 17:
                System.out.println((Object) s.r("Clicked on ", str));
                return c0Var;
            case 18:
                System.out.println((Object) s.r("Clicked on ", str));
                return c0Var;
            case 19:
                System.out.println((Object) s.r("Clicked on ", str));
                return c0Var;
            case 20:
                return e.a(str);
            default:
                return str;
        }
    }
}
