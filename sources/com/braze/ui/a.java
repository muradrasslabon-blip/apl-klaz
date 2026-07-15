package com.braze.ui;

import android.webkit.ConsoleMessage;
import com.braze.ui.BrazeWebViewActivity;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView$messageWebView$6;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ConsoleMessage b;

    public /* synthetic */ a(ConsoleMessage consoleMessage, int i) {
        this.a = i;
        this.b = consoleMessage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        ConsoleMessage consoleMessage = this.b;
        switch (i) {
            case 0:
                return BrazeWebViewActivity.AnonymousClass1.onConsoleMessage$lambda$0(consoleMessage);
            default:
                return InAppMessageHtmlBaseView$messageWebView$6.onConsoleMessage$lambda$0(consoleMessage);
        }
    }
}
