package com.braze.triggers.utils;

import com.braze.ui.BrazeDeeplinkHandler;
import com.braze.ui.BrazeWebViewActivity;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.UriAction;
import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.actions.brazeactions.steps.BaseBrazeActionStep$Companion$runOnUser$1;
import com.braze.ui.banners.jsinterface.BannerJavascriptInterface;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.braze.ui.contentcards.BrazeContentCardUtils;
import com.braze.ui.contentcards.ContentCardsFragment;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.contentcards.managers.BrazeContentCardsManager;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return c.c();
            case 1:
                return BrazeDeeplinkHandler.createUriActionFromUrlString$lambda$0();
            case 2:
                return BrazeDeeplinkHandler.createUriActionFromUrlString$lambda$1();
            case 3:
                return BrazeWebViewActivity.onCreate$lambda$1();
            case 4:
                return BrazeWebViewActivity.C00321.onRenderProcessGone$lambda$1();
            case 5:
                return BrazeWebViewClient.onRenderProcessGone$lambda$13();
            case 6:
                return BrazeWebViewClient.onPageFinished$lambda$2$lambda$1();
            case 7:
                return BrazeWebViewClient.markPageFinished$lambda$5$lambda$4();
            case 8:
                return UserJavascriptInterfaceBase.parseStringArrayFromJsonString$lambda$34();
            case 9:
                return UriAction.getIntentArrayWithConfiguredBackStack$lambda$13();
            case 10:
                return UriAction.openUriWithWebViewActivity$lambda$3();
            case 11:
                return UriAction.openUriWithWebViewActivityFromPush$lambda$5();
            case 12:
                return UriAction.getIntentArrayWithConfiguredBackStack$lambda$9();
            case 13:
                return BrazeActionParser.execute$lambda$1();
            case 14:
                return BaseBrazeActionStep$Companion$runOnUser$1.onError$lambda$0();
            case 15:
                return BannerJavascriptInterface.logButtonClick$lambda$1();
            case 16:
                return BannerJavascriptInterface.logClick$lambda$2();
            case 17:
                return BannerJavascriptInterface.requestPushPermission$lambda$5();
            case 18:
                return DefaultBannerWebViewClientListener.onOtherUrlAction$lambda$2();
            case 19:
                return DefaultBannerWebViewClientListener.onCloseAction$lambda$0();
            case 20:
                return DefaultBannerWebViewClientListener.onCustomEventAction$lambda$1();
            case 21:
                return BrazeContentCardUtils.getUriActionForCard$lambda$2();
            case 22:
                return ContentCardsFragment.onPause$lambda$4();
            case 23:
                return ContentCardsFragment.contentCardsUpdate$lambda$11();
            case 24:
                return ContentCardsFragment.contentCardsUpdate$lambda$12();
            case 25:
                return ContentCardsFragment.networkUnavailable$lambda$16();
            case 26:
                return ContentCardAdapter.markOnScreenCardsAsRead$lambda$4();
            case 27:
                return BrazeContentCardsManager.instance_delegate$lambda$0();
            case 28:
                return BrazeInAppMessageManager.registerInAppMessageManager$lambda$18();
            default:
                return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$24();
        }
    }
}
