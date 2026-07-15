package com.braze.support;

import com.braze.ui.BrazeWebViewActivity;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.JavascriptInterfaceBase;
import com.braze.ui.UserJavascriptInterfaceBase;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ y(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return q.b(str);
            case 1:
                return com.braze.triggers.managers.a.a(str);
            case 2:
                return com.braze.triggers.managers.b.c(str);
            case 3:
                return com.braze.triggers.managers.b.f(str);
            case 4:
                return com.braze.triggers.managers.b.d(str);
            case 5:
                return com.braze.triggers.managers.b.e(str);
            case 6:
                return com.braze.triggers.managers.b.b(str);
            case 7:
                return com.braze.triggers.managers.b.a(str);
            case 8:
                return com.braze.triggers.managers.f.a(str);
            case 9:
                return com.braze.triggers.managers.h.c(str);
            case 10:
                return com.braze.triggers.managers.h.a(str);
            case 11:
                return com.braze.triggers.managers.h.b(str);
            case 12:
                return com.braze.triggers.utils.c.c(str);
            case 13:
                return com.braze.triggers.utils.c.b(str);
            case 14:
                return com.braze.triggers.utils.c.a(str);
            case 15:
                return BrazeWebViewActivity.C00321.handleUrlOverride$lambda$0(str);
            case 16:
                return BrazeWebViewClient.handleUrlOverride$lambda$7$lambda$6(str);
            case 17:
                return JavascriptInterfaceBase.parseProperties$lambda$2(str);
            case 18:
                return JavascriptInterfaceBase.logPurchaseWithJSON$lambda$0(str);
            case 19:
                return JavascriptInterfaceBase.logPurchaseWithJSON$lambda$1(str);
            case 20:
                return UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$12(str);
            case 21:
                return UserJavascriptInterfaceBase.setDateOfBirth$lambda$7(str);
            case 22:
                return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$25(str);
            case 23:
                return UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$26(str);
            case 24:
                return UserJavascriptInterfaceBase.incrementCustomUserAttribute$lambda$23(str);
            case 25:
                return UserJavascriptInterfaceBase.setGender$lambda$3(str);
            case 26:
                return UserJavascriptInterfaceBase.setCustomUserAttributeArray$lambda$19(str);
            case 27:
                return UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$14(str);
            case 28:
                return UserJavascriptInterfaceBase.setDateOfBirth$lambda$5(str);
            default:
                return UserJavascriptInterfaceBase.setDateOfBirth$lambda$6(str);
        }
    }
}
