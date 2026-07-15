package com.braze.managers;

import android.net.Uri;
import com.amazon.device.ads.DtbConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static String a(String str, String str2, String str3, String str4, int i) {
        androidx.room.coroutines.f.x(str, str2, str3);
        if (!kotlin.text.w.x(str, "http://", false) && !kotlin.text.w.x(str, DtbConstants.HTTPS, false)) {
            str = DtbConstants.HTTPS.concat(str);
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendPath("sse");
        builderBuildUpon.appendQueryParameter("mite", str2);
        builderBuildUpon.appendQueryParameter("auth", str3);
        builderBuildUpon.appendQueryParameter("attempts", String.valueOf(i));
        if (str4 != null) {
            builderBuildUpon.appendQueryParameter("rcs", str4);
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }
}
