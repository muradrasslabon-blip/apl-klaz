package com.cyberfend.cyfsecurity;

import android.util.Log;
import tSRLqt.j1;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements Runnable {
    public static String b = j1.a("rxv|ZpeB^HjRGAHNq");
    public static String c = j1.a("Hsq{\\cMJPLcBWc\fMbYBmd\n\u0012");
    public final /* synthetic */ SensorDataBuilder a;

    public u(SensorDataBuilder sensorDataBuilder) {
        this.a = sensorDataBuilder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.initializeKeyN();
        } catch (Exception e) {
            Log.e(b, c + e.getMessage(), e);
        }
    }
}
