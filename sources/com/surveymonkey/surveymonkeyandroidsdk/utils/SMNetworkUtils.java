package com.surveymonkey.surveymonkeyandroidsdk.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.text.TextUtils;
import androidx.camera.camera2.adapter.b0;
import com.surveymonkey.surveymonkeyandroidsdk.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class SMNetworkUtils {
    public static final SMNetworkUtils INSTANCE = new SMNetworkUtils();

    public enum ConnectivityType {
        NO_CONNECTION("No connection"),
        WIFI("WiFi"),
        CELLULAR("Cellular"),
        ETHERNET("Ethernet");

        private final String value;

        ConnectivityType(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static final String buildURL(String str, JSONObject jSONObject) {
        str.getClass();
        String strConcat = BuildConfig.SURVEY_BASE_URL.concat(str);
        if (jSONObject == null) {
            return strConcat;
        }
        StringBuilder sbF = b0.f(strConcat);
        INSTANCE.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (jSONObject.get(next) instanceof String) {
                    arrayList.add(String.format("%1$s=%2$s", Arrays.copyOf(new Object[]{next, Uri.encode(jSONObject.getString(next))}, 2)));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        sbF.append("?" + TextUtils.join("&", arrayList));
        return sbF.toString();
    }

    public static final String getConnectivityType(Context context) {
        context.getClass();
        ConnectivityType connectivityType = ConnectivityType.NO_CONNECTION;
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
            connectivityType = ConnectivityType.WIFI;
        }
        return connectivityType.getValue();
    }
}
