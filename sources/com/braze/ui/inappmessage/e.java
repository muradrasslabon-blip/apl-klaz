package com.braze.ui.inappmessage;

import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazeInAppMessageManager.verifyOrientationStatus$lambda$58();
            case 1:
                return BrazeInAppMessageManager.verifyOrientationStatus$lambda$59();
            case 2:
                return BrazeInAppMessageManager.verifyOrientationStatus$lambda$60();
            case 3:
                return BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$23();
            case 4:
                return BrazeInAppMessageManager.verifyOrientationStatus$lambda$61();
            case 5:
                return BrazeInAppMessageManager.resumeWebviewIfNecessary$lambda$63();
            case 6:
                return BrazeInAppMessageManager.pauseWebviewIfNecessary$lambda$62();
            case 7:
                return BrazeInAppMessageManager.registerInAppMessageManager$lambda$9();
            case 8:
                return BrazeInAppMessageManager.registerInAppMessageManager$lambda$11();
            case 9:
                return BrazeInAppMessageManager.registerInAppMessageManager$lambda$14$lambda$13();
            case 10:
                return BrazeInAppMessageManager.registerInAppMessageManager$lambda$16$lambda$15();
            case 11:
                return DefaultInAppMessageViewWrapper.closeInAppMessageView$lambda$26();
            case 12:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$6();
            case 13:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$13();
            case 14:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$14();
            case 15:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$15();
            case 16:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$8();
            case 17:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$9();
            case 18:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$10();
            case 19:
                return DefaultInAppMessageViewWrapper.close$lambda$3();
            case 20:
                return DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$11();
            case 21:
                return DefaultInAppMessageViewWrapper.close$lambda$5$lambda$4();
            case 22:
                return DefaultInAppMessageViewWrapper.createButtonClickListeners$lambda$21$lambda$17();
            case 23:
                return DefaultInAppMessageViewWrapper.open$lambda$0();
            case 24:
                return DefaultInAppMessageViewWrapper.closeInAppMessageView$lambda$24();
            case 25:
                return DefaultInAppMessageViewWrapper.Companion.setAllViewGroupChildrenAsNonAccessibilityImportant$lambda$0();
            case 26:
                return DefaultInAppMessageViewWrapper.Companion.resetAllViewGroupChildrenToPreviousAccessibilityFlagOrAuto$lambda$1();
            case 27:
                return DefaultInAppMessageViewWrapper.AnonymousClass1.onAnimationEnd$lambda$0();
            case 28:
                return DefaultInAppMessageViewWrapper$open$4$dismissInAppMessageCallback$1.onBackInvoked$lambda$0();
            default:
                return DefaultInAppMessageViewWrapper$open$dismissInAppMessageCallbackFallback$1.handleOnBackPressed$lambda$0();
        }
    }
}
