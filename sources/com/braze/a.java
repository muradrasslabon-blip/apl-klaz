package com.braze;

import com.braze.models.inappmessage.InAppMessageHtmlBase;
import com.braze.push.BrazeFirebaseMessagingService;
import com.braze.push.BrazeNotificationUtils;
import com.braze.push.BrazePushReceiver;
import com.braze.support.StringUtils;
import com.braze.support.WebContentUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(String str, String str2, int i) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        String str2 = this.b;
        switch (i) {
            case 0:
                return Braze.logPushStoryPageClicked$lambda$68(str2, str);
            case 1:
                return Braze.addSerializedCardJsonToStorage$lambda$168(str2, str);
            case 2:
                return Braze.addSerializedCardJsonToStorage$lambda$170$lambda$169(str2, str);
            case 3:
                return Braze.changeUser$lambda$137$lambda$135(str2, str);
            case 4:
                return com.braze.communication.dust.i.a(str2, str);
            case 5:
                return com.braze.communication.dust.i.b(str2, str);
            case 6:
                return com.braze.images.a.a(str2, str);
            case 7:
                return com.braze.images.a.d(str2, str);
            case 8:
                return com.braze.images.a.b(str2, str);
            case 9:
                return com.braze.images.a.c(str2, str);
            case 10:
                return com.braze.managers.j.b(str2, str);
            case 11:
                return InAppMessageHtmlBase.logButtonClick$lambda$5(str2, str);
            case 12:
                return com.braze.models.outgoing.event.a.d(str2, str);
            case 13:
                return com.braze.models.outgoing.event.a.b(str2, str);
            case 14:
                return com.braze.models.outgoing.event.a.p(str2, str);
            case 15:
                return com.braze.models.outgoing.event.a.f(str2, str);
            case 16:
                return com.braze.models.outgoing.event.a.l(str2, str);
            case 17:
                return com.braze.models.outgoing.event.a.n(str2, str);
            case 18:
                return com.braze.models.outgoing.event.a.j(str2, str);
            case 19:
                return com.braze.models.outgoing.event.a.r(str2, str);
            case 20:
                return com.braze.models.outgoing.event.a.t(str2, str);
            case 21:
                return BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage$lambda$8(str2, str);
            case 22:
                return BrazeNotificationUtils.handleContentCardsSerializedCardIfPresent$lambda$72(str2, str);
            case 23:
                return BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$7(str2, str);
            case 24:
                return com.braze.storage.j.a(str2, str);
            case 25:
                return com.braze.storage.p.a(str2, str);
            case 26:
                return StringUtils.getCacheFileSuffix$lambda$2(str2, str);
            case 27:
                return WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$1(str2, str);
            case 28:
                return WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$3(str2, str);
            default:
                return WebContentUtils.replacePrefetchedUrlsWithLocalAssets$lambda$13(str2, str);
        }
    }
}
