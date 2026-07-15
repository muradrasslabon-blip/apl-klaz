package com.microsoft.clarity.models.observers;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends e {
    public final f b;
    public final String c;
    public final com.microsoft.clarity.models.ingest.d d;
    public final String e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(WebView webView, long j, f fVar, String str, i iVar) {
        super(j);
        fVar.getClass();
        iVar.getClass();
        this.b = fVar;
        this.c = str;
        com.microsoft.clarity.models.ingest.d dVar = com.microsoft.clarity.models.ingest.d.WebViewStatus;
        this.d = dVar;
        this.e = "[" + j + ',' + dVar.a() + ',' + webView.getId() + ',' + webView.getUniqueDrawingId() + ",\"page-url\",\"" + str + "\"," + iVar.ordinal() + ']';
        this.f = webView.hashCode();
    }

    @Override // com.microsoft.clarity.models.observers.e
    public final f b() {
        return this.b;
    }

    @Override // com.microsoft.clarity.models.observers.e
    public final String c() {
        return this.e;
    }

    @Override // com.microsoft.clarity.models.observers.e
    public final String d() {
        return this.c;
    }

    @Override // com.microsoft.clarity.models.observers.e
    public final int e() {
        return this.d.a();
    }

    @Override // com.microsoft.clarity.models.observers.e
    public final int f() {
        return this.f;
    }
}
