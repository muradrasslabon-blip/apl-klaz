package com.microsoft.clarity.observers;

import android.webkit.WebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ WebView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(WebView webView, int i) {
        super(1);
        this.b = i;
        this.c = webView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        WebView webView = this.c;
        switch (i) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(kotlin.jvm.internal.n.d(weakReference.get(), webView));
            case 1:
                WeakReference weakReference2 = (WeakReference) obj;
                weakReference2.getClass();
                return Boolean.valueOf(kotlin.jvm.internal.n.d(weakReference2.get(), webView));
            case 2:
                WeakReference weakReference3 = (WeakReference) obj;
                weakReference3.getClass();
                return Boolean.valueOf(kotlin.jvm.internal.n.d(weakReference3.get(), webView));
            default:
                WeakReference weakReference4 = (WeakReference) obj;
                weakReference4.getClass();
                return Boolean.valueOf(kotlin.jvm.internal.n.d(weakReference4.get(), webView));
        }
    }
}
