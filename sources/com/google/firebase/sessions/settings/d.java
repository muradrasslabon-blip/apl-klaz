package com.google.firebase.sessions.settings;

import android.net.Uri;
import com.adjust.sdk.Constants;
import com.amazon.device.ads.DtbConstants;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final com.google.firebase.sessions.b a;
    public final kotlin.coroutines.f b;

    public d(com.google.firebase.sessions.b bVar, kotlin.coroutines.f fVar) {
        bVar.getClass();
        fVar.getClass();
        this.a = bVar;
        this.b = fVar;
    }

    public static final URL a(d dVar) {
        dVar.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme(Constants.SCHEME).authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath(DtbConstants.NATIVE_OS_NAME).appendPath("gmp");
        com.google.firebase.sessions.b bVar = dVar.a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(bVar.a).appendPath("settings");
        com.google.firebase.sessions.a aVar = bVar.c;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", aVar.c).appendQueryParameter("display_version", aVar.b).build().toString());
    }
}
