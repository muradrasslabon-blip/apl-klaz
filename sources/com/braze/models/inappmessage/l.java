package com.braze.models.inappmessage;

import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.p;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.models.response.m;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ l(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return InAppMessageHtmlBase.logButtonClick$lambda$3();
            case 1:
                return InAppMessageImmersiveBase.enableDarkTheme$lambda$5();
            case 2:
                return InAppMessageImmersiveBase.logButtonClick$lambda$2();
            case 3:
                return InAppMessageImmersiveBase.logButtonClick$lambda$3();
            case 4:
                return InAppMessageImmersiveBase.logButtonClick$lambda$1();
            case 5:
                return InAppMessageSlideup.enableDarkTheme$lambda$0();
            case 6:
                return InAppMessageSlideup.forJsonPut$lambda$2();
            case 7:
                return MessageButton.enableDarkTheme$lambda$2$lambda$1();
            case 8:
                return b.a();
            case 9:
                return BrazeProperties.clone$lambda$2();
            case 10:
                return BrazeProperties.addProperty$lambda$1();
            case 11:
                return BrazeProperties.get$lambda$3();
            case 12:
                return com.braze.models.outgoing.d.a();
            case 13:
                return com.braze.models.outgoing.d.b();
            case 14:
                return com.braze.models.outgoing.event.a.a();
            case 15:
                return com.braze.models.outgoing.event.a.b();
            case 16:
                return com.braze.models.outgoing.event.b.c();
            case 17:
                return com.braze.models.outgoing.h.c();
            case 18:
                return p.c();
            case 19:
                return BrazeNotificationPayload.Companion.getTemplateFieldAtIndex$lambda$1();
            case 20:
                return BrazeNotificationPayload.Companion.getTemplateFieldAtIndex$lambda$0();
            case 21:
                return m.d();
            case 22:
                return m.i();
            case 23:
                return m.h();
            case 24:
                return m.f();
            case 25:
                return m.e();
            case 26:
                return m.b();
            case 27:
                return m.c();
            case 28:
                return m.a();
            default:
                return m.g();
        }
    }
}
