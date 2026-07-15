package com.braze.requests.util;

import android.net.Uri;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public final String a;
    public final Uri b;
    public final URL c;
    public final boolean d;

    public d(Uri uri) {
        uri.getClass();
        this.b = uri;
        String string = uri.toString();
        this.a = string;
        this.c = new URL(string);
        this.d = false;
    }

    public final String toString() {
        return this.a;
    }

    public /* synthetic */ d(String str) {
        this(str, false);
    }

    public d(String str, boolean z) {
        str.getClass();
        this.b = Uri.parse(str);
        this.a = str;
        this.c = new URL(str);
        this.d = z;
    }
}
