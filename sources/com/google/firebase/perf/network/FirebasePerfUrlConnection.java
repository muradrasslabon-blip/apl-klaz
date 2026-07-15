package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class FirebasePerfUrlConnection {
    public static Object getContent(URL url) throws IOException {
        com.google.firebase.perf.transport.f fVar = com.google.firebase.perf.transport.f.s;
        Timer timer = new Timer();
        timer.c();
        long j = timer.a;
        com.google.firebase.perf.metrics.e eVar = new com.google.firebase.perf.metrics.e(fVar);
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            return uRLConnectionOpenConnection instanceof HttpsURLConnection ? new d((HttpsURLConnection) uRLConnectionOpenConnection, timer, eVar).a.b() : uRLConnectionOpenConnection instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionOpenConnection, timer, eVar).a.b() : uRLConnectionOpenConnection.getContent();
        } catch (IOException e) {
            eVar.h(j);
            eVar.k(timer.a());
            eVar.l(url.toString());
            g.c(eVar);
            throw e;
        }
    }

    public static Object instrument(Object obj) {
        return obj instanceof HttpsURLConnection ? new d((HttpsURLConnection) obj, new Timer(), new com.google.firebase.perf.metrics.e(com.google.firebase.perf.transport.f.s)) : obj instanceof HttpURLConnection ? new c((HttpURLConnection) obj, new Timer(), new com.google.firebase.perf.metrics.e(com.google.firebase.perf.transport.f.s)) : obj;
    }

    public static InputStream openStream(URL url) throws IOException {
        com.google.firebase.perf.transport.f fVar = com.google.firebase.perf.transport.f.s;
        Timer timer = new Timer();
        if (!fVar.c.get()) {
            return url.openConnection().getInputStream();
        }
        timer.c();
        long j = timer.a;
        com.google.firebase.perf.metrics.e eVar = new com.google.firebase.perf.metrics.e(fVar);
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            return uRLConnectionOpenConnection instanceof HttpsURLConnection ? new d((HttpsURLConnection) uRLConnectionOpenConnection, timer, eVar).a.e() : uRLConnectionOpenConnection instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionOpenConnection, timer, eVar).a.e() : uRLConnectionOpenConnection.getInputStream();
        } catch (IOException e) {
            eVar.h(j);
            eVar.k(timer.a());
            eVar.l(url.toString());
            g.c(eVar);
            throw e;
        }
    }

    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        com.google.firebase.perf.transport.f fVar = com.google.firebase.perf.transport.f.s;
        Timer timer = new Timer();
        timer.c();
        long j = timer.a;
        com.google.firebase.perf.metrics.e eVar = new com.google.firebase.perf.metrics.e(fVar);
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionOpenConnection, timer, eVar).a.c(clsArr);
            }
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                return new c((HttpURLConnection) uRLConnectionOpenConnection, timer, eVar).a.c(clsArr);
            }
            return uRLConnectionOpenConnection.getContent(clsArr);
        } catch (IOException e) {
            eVar.h(j);
            eVar.k(timer.a());
            eVar.l(url.toString());
            g.c(eVar);
            throw e;
        }
    }
}
