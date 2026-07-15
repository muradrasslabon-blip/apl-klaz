package org.bouncycastle.pqc.crypto.util;

import android.util.Log;
import com.braze.models.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.bouncycastle.asn1.n;
import org.prebid.mobile.LogUtil;
import tSRLqt.f;
import tnFwLsIKi.IuCfVI;
import tnFwLsIKi.MkRZuc;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ String a(String str, ArrayList arrayList) {
        if (str == null) {
            r.c("delimiter");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) str);
            }
        }
        return sb.toString();
    }

    public static void b(int i, int i2, n nVar, HashMap map, Integer num) {
        map.put(num, new org.bouncycastle.pqc.crypto.xmss.n(i, i2, nVar));
    }

    public static void c(int i, String str, String str2, HashMap map) {
        map.put(str2, new org.bouncycastle.pqc.crypto.xmss.d(i, str));
    }

    public static void d(Exception exc, String str, Exception exc2) {
        IuCfVI.DKQBqR(str, exc.toString());
        MkRZuc.tSidvx().RkvKkW(exc2);
    }

    public static void e(String str, String str2, StringBuilder sb) {
        sb.append(f.a(str));
        sb.append(str2);
    }

    public static void f(String str, String str2, Throwable th, Throwable th2) {
        IuCfVI.DpdORI(str2, str.intern(), th);
        MkRZuc.tSidvx().RkvKkW(th2);
    }

    public static void g(String str, StringBuilder sb, Exception exc) {
        sb.append(Log.getStackTraceString(exc));
        LogUtil.c(str, sb.toString());
    }

    public static void h(HashMap map, n nVar) {
        map.put(nVar, new b(21));
    }

    public static void i(HashMap map, n nVar) {
        map.put(nVar, new b(22));
    }
}
