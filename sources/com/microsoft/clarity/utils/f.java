package com.microsoft.clarity.utils;

import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static final String a;
    public static final int b;
    public static Boolean c;
    public static Integer d;
    public static Boolean e;

    static {
        String id = TimeZone.getDefault().getID();
        id.getClass();
        a = id;
        TimeZone timeZone = TimeZone.getDefault();
        b = (-(timeZone.getDSTSavings() + timeZone.getRawOffset())) / 60000;
    }
}
