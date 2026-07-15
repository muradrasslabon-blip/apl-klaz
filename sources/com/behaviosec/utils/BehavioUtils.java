package com.behaviosec.utils;

import HIeZrCKd.BPPEmW;
import android.util.Base64;
import com.behaviosec.android.LogBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.DeflaterOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class BehavioUtils {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DLxwOd = null;
    public static int Vzb = 7799;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cPMtSP;
    private static String mhfEnr;

    static {
        mCB(false);
        mhfEnr = DLxwOd;
    }

    private BehavioUtils() {
    }

    public static String compress(String str) {
        cPMtSP.intern();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
            deflaterOutputStream.write(str.getBytes());
            deflaterOutputStream.close();
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            byteArrayOutputStream.close();
            return strEncodeToString;
        } catch (IOException e) {
            LogBridge.e(DLxwOd.intern(), cPMtSP.intern(), e);
            return str;
        }
    }

    public static /* synthetic */ void mCB(boolean z) {
        DLxwOd = axnvOx.IaFEBU("\u0004Çð\u001fÊ)|]Z\u0083ÜÕ", 198);
        cPMtSP = axnvOx.IaFEBU("K\u0004-F\u0080ÍÝß\u0018J", (BPPEmW.rCOeqb & 65535) ^ 32929);
    }

    public static String merge(List<String> list, String str) {
        return "".intern();
    }

    public static String merge(List<String> list, String str, boolean z) {
        return "".intern();
    }
}
