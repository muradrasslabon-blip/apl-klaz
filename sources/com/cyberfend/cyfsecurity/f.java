package com.cyberfend.cyfsecurity;

import tSRLqt.j1;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {
    public static String a = j1.a("doj`G\"EVX@F@\u000eHBHqI^|i_\\");
    public static String b = j1.a("bD^BTl@DO[");

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (SensorDataBuilder.b) {
                return;
            }
            SensorDataBuilder.a.encryptKeyN();
        } catch (Exception e) {
            IeltIF.a.c(b, a, e);
        }
    }
}
