package com.kameleoon.network;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final e a;
    public final String b;
    public final boolean c;

    public d(e eVar, float f) {
        this(eVar, String.format(Locale.US, "%f", Float.valueOf(f)), false);
    }

    public final String toString() {
        String strEncode;
        String strReplace = this.b;
        if (strReplace == null || strReplace.isEmpty()) {
            return "";
        }
        if (this.c) {
            try {
                strEncode = URLEncoder.encode(strReplace, Constants.ENCODING);
            } catch (UnsupportedEncodingException e) {
                com.kameleoon.logging.b.f("UnsupportedEncodingException occurred: %s", e);
                strEncode = URLEncoder.encode(strReplace);
            }
            strReplace = strEncode.replace("+", "%20");
        }
        return this.a + "=" + strReplace;
    }

    public d(e eVar, int i) {
        this(eVar, String.valueOf(i), false);
    }

    public d(e eVar, String str, boolean z) {
        this.a = eVar;
        this.b = str;
        this.c = z;
    }
}
