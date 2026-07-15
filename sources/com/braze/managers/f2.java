package com.braze.managers;

import com.braze.models.Banner;
import com.braze.models.FeatureFlag;
import com.braze.models.cards.Card;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.inappmessage.InAppMessageControl;
import com.braze.models.inappmessage.InAppMessageHtmlBase;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f2 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ f2(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return w.n();
            case 1:
                return w.a();
            case 2:
                return x.i();
            case 3:
                return x.g();
            case 4:
                return x.a();
            case 5:
                return y0.b();
            case 6:
                return z.a();
            case 7:
                return z0.a();
            case 8:
                return Banner.forJsonPut$lambda$0();
            case 9:
                return FeatureFlag.forJsonPut$lambda$2();
            case 10:
                return com.braze.models.a.a();
            case 11:
                return com.braze.models.a.b();
            case 12:
                return Card._set_isIndicatorHighlighted_$lambda$0();
            case 13:
                return Card._set_isDismissed_$lambda$1();
            case 14:
                return Card._set_isDismissed_$lambda$3();
            case 15:
                return Card.isValidCard$lambda$13();
            case 16:
                return InAppMessageBase.forJsonPut$lambda$9();
            case 17:
                return InAppMessageBase.logImpression$lambda$4();
            case 18:
                return InAppMessageBase.logImpression$lambda$5();
            case 19:
                return InAppMessageBase.logImpression$lambda$3();
            case 20:
                return InAppMessageBase.enableDarkTheme$lambda$6();
            case 21:
                return InAppMessageBase.handleLogClick$lambda$11();
            case 22:
                return InAppMessageBase.handleLogClick$lambda$12();
            case 23:
                return InAppMessageBase.handleLogClick$lambda$10();
            case 24:
                return InAppMessageControl.logImpression$lambda$0();
            case 25:
                return InAppMessageControl.logImpression$lambda$2();
            case 26:
                return InAppMessageControl.logImpression$lambda$3();
            case 27:
                return InAppMessageControl.logImpression$lambda$1();
            case 28:
                return InAppMessageHtmlBase.logButtonClick$lambda$1();
            default:
                return InAppMessageHtmlBase.logButtonClick$lambda$2();
        }
    }
}
