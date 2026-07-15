package com.cyberfend.cyfsecurity;

import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class SensorDataBuilder {
    public static final SensorDataBuilder a = new SensorDataBuilder();
    public static volatile boolean b = false;

    public native synchronized String buildN(ArrayList<Pair<String, String>> arrayList);

    public native synchronized void decryptN();

    public native synchronized void encryptKeyN();

    public native synchronized void initializeKeyN();
}
