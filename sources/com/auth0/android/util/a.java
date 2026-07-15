package com.auth0.android.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.app.s;
import com.amazon.device.ads.DtbConstants;
import com.auth0.android.request.internal.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final /* synthetic */ int a = 0;
    public final String b;

    public a() {
        TextUtils.isEmpty("Auth0.Android");
        TextUtils.isEmpty("3.15.0");
        HashMap map = new HashMap();
        map.put(DtbConstants.NATIVE_OS_NAME, String.valueOf(Build.VERSION.SDK_INT));
        if (!TextUtils.isEmpty(null)) {
            map.put("auth0.android", null);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        mapUnmodifiableMap.getClass();
        HashMap map2 = new HashMap();
        map2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, "Auth0.Android");
        map2.put("version", "3.15.0");
        map2.put("env", mapUnmodifiableMap);
        String strJ = c.a.j(map2);
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = strJ.getBytes(charset);
        bytes.getClass();
        byte[] bArrEncode = Base64.encode(bytes, 10);
        bArrEncode.getClass();
        this.b = new String(bArrEncode, charset);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return s.v(new StringBuilder("<"), this.b, '>');
            default:
                return super.toString();
        }
    }

    public a(String str) {
        this.b = str;
    }
}
