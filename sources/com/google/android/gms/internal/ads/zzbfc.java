package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbfc implements Runnable {
    final ValueCallback zza;
    final /* synthetic */ zzbeu zzb;
    final /* synthetic */ WebView zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzbfe zze;

    public zzbfc(zzbfe zzbfeVar, final zzbeu zzbeuVar, final WebView webView, final boolean z) {
        this.zzb = zzbeuVar;
        this.zzc = webView;
        this.zzd = z;
        Objects.requireNonNull(zzbfeVar);
        this.zze = zzbfeVar;
        this.zza = new ValueCallback() { // from class: com.google.android.gms.internal.ads.zzbfb
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Object obj) {
                this.zza.zze.zzd(zzbeuVar, webView, (String) obj, z);
            }
        };
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.zzc;
        if (webView.getSettings().getJavaScriptEnabled()) {
            try {
                webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zza);
            } catch (Throwable unused) {
                this.zza.onReceiveValue("");
            }
        }
    }
}
