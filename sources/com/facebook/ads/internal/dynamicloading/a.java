package com.facebook.ads.internal.dynamicloading;

import android.content.Context;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.exoplayer2.audio.v;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Thread {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(v vVar, AudioTrack audioTrack) {
        super("ExoPlayer:AudioTrackReleaseThread");
        this.c = vVar;
        this.b = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        InputStream inputStream;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream2;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream2;
        int i;
        String str3;
        String str4;
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                super.run();
                try {
                    httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL("https://www.facebook.com/adnw_logging/").openConnection()));
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
                        httpURLConnection.setRequestProperty("Accept", "application/json");
                        httpURLConnection.setRequestProperty("Accept-Charset", Constants.ENCODING);
                        httpURLConnection.setRequestProperty("user-agent", "[FBAN/AudienceNetworkForAndroid;FBSN/Android]");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.connect();
                        String string = UUID.randomUUID().toString();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("attempt", "0");
                        DexLoadErrorReporter.a(context, jSONObject, string);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("subtype", "generic");
                        jSONObject2.put("subtype_code", "1320");
                        jSONObject2.put("caught_exception", "1");
                        jSONObject2.put("stacktrace", (String) obj2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("id", UUID.randomUUID().toString());
                        jSONObject3.put("type", "debug");
                        StringBuilder sb = new StringBuilder("");
                        try {
                            sb.append(System.currentTimeMillis() / 1000);
                            jSONObject3.put("session_time", sb.toString());
                            jSONObject3.put("time", "" + (System.currentTimeMillis() / 1000));
                            jSONObject3.put("session_id", string);
                            jSONObject3.put("data", jSONObject2);
                            jSONObject3.put("attempt", "0");
                            DexLoadErrorReporter.a(context, jSONObject2, string);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(jSONObject3);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("data", jSONObject);
                            jSONObject4.put("events", jSONArray);
                            String string2 = jSONObject4.toString();
                            dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                            try {
                                dataOutputStream2.writeBytes("payload=" + URLEncoder.encode(string2, Constants.ENCODING));
                                dataOutputStream2.flush();
                                bArr = new byte[16384];
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                inputStream2 = httpURLConnection.getInputStream();
                            } catch (Throwable th) {
                                th = th;
                                str = "Can't close connection.";
                                str2 = AudienceNetworkAds.TAG;
                                dataOutputStream = dataOutputStream2;
                                inputStream = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            str = "Can't close connection.";
                            str2 = AudienceNetworkAds.TAG;
                            inputStream = null;
                            dataOutputStream = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str = "Can't close connection.";
                        str2 = AudienceNetworkAds.TAG;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = "Can't close connection.";
                    str2 = AudienceNetworkAds.TAG;
                    inputStream = null;
                    dataOutputStream = null;
                    httpURLConnection = null;
                }
                while (true) {
                    try {
                        i = inputStream2.read(bArr);
                    } catch (Throwable th5) {
                        th = th5;
                        str = "Can't close connection.";
                        str2 = AudienceNetworkAds.TAG;
                        dataOutputStream = dataOutputStream2;
                        inputStream = inputStream2;
                    }
                    try {
                        if (i == -1) {
                            byteArrayOutputStream.flush();
                            try {
                                dataOutputStream2.close();
                                str3 = "Can't close connection.";
                                str4 = AudienceNetworkAds.TAG;
                            } catch (Exception e) {
                                str3 = "Can't close connection.";
                                str4 = AudienceNetworkAds.TAG;
                                Log.e(str4, str3, e);
                            }
                            try {
                                inputStream2.close();
                                break;
                            } catch (Exception e2) {
                                Log.e(str4, str3, e2);
                            }
                            httpURLConnection.disconnect();
                            return;
                        }
                        try {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } catch (Throwable th6) {
                            th = th6;
                            dataOutputStream = dataOutputStream2;
                            inputStream = inputStream2;
                            str = "Can't close connection.";
                            str2 = AudienceNetworkAds.TAG;
                        }
                        Log.e(str2, "Can't send error.", th);
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (Exception e3) {
                                Log.e(str2, str, e3);
                            }
                            break;
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e4) {
                                Log.e(str2, str, e4);
                            }
                            break;
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                        httpURLConnection.disconnect();
                        return;
                    } finally {
                        if (dataOutputStream != null) {
                            try {
                                break;
                            } catch (Exception e5) {
                            }
                        }
                        if (inputStream != null) {
                            try {
                                break;
                            } catch (Exception e6) {
                            }
                        }
                    }
                }
                break;
            default:
                ConditionVariable conditionVariable = ((v) obj2).h;
                AudioTrack audioTrack = (AudioTrack) obj;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    return;
                } finally {
                    conditionVariable.open();
                }
        }
    }

    public a(Context context, String str) {
        this.b = context;
        this.c = str;
    }
}
