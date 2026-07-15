package com.surveymonkey.surveymonkeyandroidsdk.loaders;

import android.os.AsyncTask;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RetrieveSPageTask extends AsyncTask<String, Void, JSONObject> {
    private static final String EMBED_DATA = "embed_data";

    public final JSONObject a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int iIndexOf = str.indexOf("id=\"embed_data");
        if (iIndexOf == -1) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf + 14);
        jSONObject.put(SMConstants.SURVEY_STATUS, new JSONObject(strSubstring.substring(strSubstring.indexOf("'{") + 1, strSubstring.indexOf("}'") + 1)));
        jSONObject.put(SMConstants.HTML, str);
        return jSONObject;
    }

    @Override // android.os.AsyncTask
    public JSONObject doInBackground(String[] strArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        String str = strArr[0];
        JSONObject jSONObject = new JSONObject();
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            JSONObject jSONObjectA = a(a(new BufferedInputStream(httpURLConnection.getInputStream())));
            httpURLConnection.disconnect();
            return jSONObjectA;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            Log.w("Server error", e);
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return jSONObject;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public final String a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return new String(sb);
            }
            sb.append(line);
            sb.append(System.getProperty("line.separator"));
        }
    }
}
