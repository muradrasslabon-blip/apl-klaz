package tSRLqt;

import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements Runnable {
    public static String c = j1.a("fXL");
    public static String d = j1.a("bD^APvVLXB{B\\[EHfdO{k");
    public static String e = j1.a("tn}}\u0018CFFD]");
    public static String f = j1.a("kNWApzBFZ]AH@\u0017");
    public static String g = j1.a("de{jEvHLD\u0013");
    public final /* synthetic */ URL a;
    public final /* synthetic */ d0 b;

    public b0(d0 d0Var, URL url) {
        this.b = d0Var;
        this.a = url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098 A[PHI: r7
      0x0098: PHI (r7v6 java.net.HttpURLConnection) = (r7v5 java.net.HttpURLConnection), (r7v7 java.net.HttpURLConnection) binds: [B:29:0x0096, B:33:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.net.HttpURLConnection] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r7 = this;
            tSRLqt.d0 r0 = r7.b
            r1 = 0
            r2 = 0
            java.net.URL r7 = r7.a     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71 org.json.JSONException -> L74
            java.net.URLConnection r7 = r7.openConnection()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71 org.json.JSONException -> L74
            java.lang.Object r7 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r7)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71 org.json.JSONException -> L74
            java.net.URLConnection r7 = (java.net.URLConnection) r7     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71 org.json.JSONException -> L74
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71 org.json.JSONException -> L74
            r3 = 10000(0x2710, float:1.4013E-41)
            r7.setReadTimeout(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r3 = 15000(0x3a98, float:2.102E-41)
            r7.setConnectTimeout(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.lang.String r3 = tSRLqt.b0.c     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r7.setRequestMethod(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r7.setUseCaches(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.lang.String r3 = tSRLqt.b0.e     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.lang.String r4 = tSRLqt.b.f()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r7.setRequestProperty(r3, r4)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            int r3 = r7.getResponseCode()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 == r4) goto L36
            goto L67
        L36:
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.io.InputStream r5 = r7.getInputStream()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r4.<init>()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
        L49:
            java.lang.String r5 = r3.readLine()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            if (r5 == 0) goto L5a
            r4.append(r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            goto L49
        L53:
            r1 = move-exception
            goto Lbf
        L56:
            r3 = move-exception
            goto L77
        L58:
            r3 = move-exception
            goto L9f
        L5a:
            r3.close()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L56 org.json.JSONException -> L58
            r2 = r3
        L67:
            r7.disconnect()
            r0.a(r2)
            return
        L6e:
            r1 = move-exception
            r7 = r2
            goto Lbf
        L71:
            r3 = move-exception
            r7 = r2
            goto L77
        L74:
            r3 = move-exception
            r7 = r2
            goto L9f
        L77:
            java.lang.String r4 = tSRLqt.b0.d     // Catch: java.lang.Throwable -> L53
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53
            r5.<init>()     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = tSRLqt.b0.g     // Catch: java.lang.Throwable -> L53
            r5.append(r6)     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L53
            r5.append(r6)     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L53
            java.lang.Throwable[] r1 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> L53
            IeltIF.a.c(r4, r5, r1)     // Catch: java.lang.Throwable -> L53
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L53
            if (r7 == 0) goto L9b
        L98:
            r7.disconnect()
        L9b:
            r0.a(r2)
            goto Lbe
        L9f:
            java.lang.String r4 = tSRLqt.b0.d     // Catch: java.lang.Throwable -> L53
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53
            r5.<init>()     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = tSRLqt.b0.f     // Catch: java.lang.Throwable -> L53
            r5.append(r6)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L53
            r5.append(r3)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L53
            java.lang.Throwable[] r1 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> L53
            IeltIF.a.c(r4, r3, r1)     // Catch: java.lang.Throwable -> L53
            if (r7 == 0) goto L9b
            goto L98
        Lbe:
            return
        Lbf:
            if (r7 == 0) goto Lc4
            r7.disconnect()
        Lc4:
            r0.a(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tSRLqt.b0.run():void");
    }
}
