package com.cyberfend.cyfsecurity;

import tSRLqt.j1;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {
    public static String a = j1.a("bD^BTl@DO[");
    public static String b = j1.a("doj`G\"EVX@F@\u000eIIHqI^|i_\\");

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (SensorDataBuilder.b) {
                return;
            }
            SensorDataBuilder.a.decryptN();
        } catch (Exception e) {
            IeltIF.a.c(a, b, e);
        }
    }
}
