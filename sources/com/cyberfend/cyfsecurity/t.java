package com.cyberfend.cyfsecurity;

import tSRLqt.j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class t {
    public static final t COMMON_ADDITIONAL_DEVICE_INFO_FAILURE;
    public static final t MOTION_SENSOR_FAILURE;

    /* JADX INFO: Incorrect field signature: LEKb/SYB/KtX; */
    private static final /* synthetic */ t[] NTHfZX;
    public static final t ORIENTATION_SENSOR_FAILURE;
    public static final t SYSTEM_INFO_FAILURE;
    public static int UnB = 9884;

    static {
        t tVar = new t(j1.a("lRLFzL~pog{h|rjjJ|{ZE"), 0);
        MOTION_SENSOR_FAILURE = tVar;
        t tVar2 = new t(j1.a("nOQJ{V`wcffx}hbxLbqNAy~fh|"), 1);
        ORIENTATION_SENSOR_FAILURE = tVar2;
        t tVar3 = new t(j1.a("bRUBzL~bnmasgbbjOojMVyqvepvqqbzz{mUlq"), 2);
        COMMON_ADDITIONAL_DEVICE_INFO_FAILURE = tVar3;
        t tVar4 = new t(j1.a("rDK[pO~jdogxhlegVbk"), 3);
        SYSTEM_INFO_FAILURE = tVar4;
        NTHfZX = new t[]{tVar, tVar2, tVar3, tVar4};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) NTHfZX.clone();
    }
}
