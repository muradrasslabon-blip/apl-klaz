package com.iab.omid.library.amazon.publisher;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a = 0;
    public final WebView b;

    public d(e eVar) {
        this.b = eVar.g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.destroy();
                break;
            default:
                this.b.destroy();
                break;
        }
    }

    public d(com.iab.omid.library.prebidorg.publisher.c cVar) {
        this.b = cVar.g;
    }
}
