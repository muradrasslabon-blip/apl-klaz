package com.braze.ui.inappmessage;

import com.braze.ui.inappmessage.factories.DefaultInAppMessageHtmlFullViewFactory;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageHtmlViewFactory;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageModalViewFactory;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageSlideupViewFactory;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageViewLifecycleListener;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageWebViewClientListener;
import com.braze.ui.inappmessage.views.IInAppMessageBackEventListener;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ g(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackInvoked$lambda$0();
            case 1:
                return InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackProgressed$lambda$2();
            case 2:
                return InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackCancelled$lambda$3();
            case 3:
                return InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackStarted$lambda$1();
            case 4:
                return InAppMessageManagerBase.setCustomInAppMessageManagerListener$lambda$4();
            case 5:
                return InAppMessageManagerBase.setCustomInAppMessageViewFactory$lambda$8();
            case 6:
                return DefaultInAppMessageHtmlFullViewFactory.createInAppMessageView$lambda$0();
            case 7:
                return DefaultInAppMessageHtmlViewFactory.createInAppMessageView$lambda$0();
            case 8:
                return DefaultInAppMessageModalViewFactory.createInAppMessageView$lambda$2$lambda$1();
            case 9:
                return DefaultInAppMessageSlideupViewFactory.createInAppMessageView$lambda$0();
            case 10:
                return DefaultInAppMessageViewLifecycleListener.onDismissed$lambda$6();
            case 11:
                return DefaultInAppMessageViewLifecycleListener.afterClosed$lambda$3();
            case 12:
                return DefaultInAppMessageViewLifecycleListener.onButtonClicked$lambda$5();
            case 13:
                return DefaultInAppMessageViewLifecycleListener.beforeClosed$lambda$2();
            case 14:
                return DefaultInAppMessageViewLifecycleListener.onClicked$lambda$4();
            case 15:
                return DefaultInAppMessageViewLifecycleListener.performClickAction$lambda$7();
            case 16:
                return DefaultInAppMessageViewLifecycleListener.performClickAction$lambda$8();
            case 17:
                return DefaultInAppMessageViewLifecycleListener.performClickAction$lambda$9();
            case 18:
                return DefaultInAppMessageViewLifecycleListener.afterOpened$lambda$1();
            case 19:
                return DefaultInAppMessageViewLifecycleListener.beforeOpened$lambda$0();
            case 20:
                return DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$5();
            case 21:
                return DefaultInAppMessageWebViewClientListener.onCloseAction$lambda$0();
            case 22:
                return DefaultInAppMessageWebViewClientListener.onCloseAction$lambda$1();
            case 23:
                return DefaultInAppMessageWebViewClientListener.onCustomEventAction$lambda$2();
            case 24:
                return DefaultInAppMessageWebViewClientListener.onCustomEventAction$lambda$3();
            case 25:
                return IInAppMessageBackEventListener.onBackStarted$lambda$0();
            case 26:
                return InAppMessageFullView.applyDisplayCutoutMarginsToCloseButton$lambda$6();
            case 27:
                return InAppMessageFullView.resetMessageMargins$lambda$3$lambda$2$lambda$1();
            case 28:
                return InAppMessageFullView.applyDisplayCutoutMarginsToContentArea$lambda$7();
            default:
                return InAppMessageHtmlBaseView._get_messageWebView_$lambda$0();
        }
    }
}
