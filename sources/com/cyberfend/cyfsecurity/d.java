package com.cyberfend.cyfsecurity;

import tSRLqt.j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final d CCA_FAILED;
    public static final d CONFIG_FAILED;
    public static final d CONFIG_VALIDATED;
    public static final d CPR_CONFIG_FAILED;
    public static final d CPR_CONFIG_VALIDATED;
    public static final d CPR_JS_FETCH_FAILED;
    public static final d CPR_JS_FETCH_SUCCESS;
    public static final d DEVICE_MOTION_FAILED;
    public static final d DEVICE_MOTION_VALIDATED;
    public static final d DEVICE_ORIENTATION_FAILED;
    public static final d DEVICE_ORIENTATION_VALIDATED;
    public static final d EVENT_LISTENER_FAILED;
    public static final d EVENT_LISTENER_VALIDATED;
    public static final d INITIALIZATION_BACKGROUND_THREAD;
    public static final d INITIALIZATION_FAILED;
    public static final d INITIALIZATION_INVALID_URL;
    public static final d INITIALIZATION_NO_NETWORK;
    public static final d INITIALIZATION_VALIDATED;
    public static final d JS_FETCH_FAILED;
    public static final d JS_FETCH_SUCCESS;
    private static final /* synthetic */ d[] NTHfZX;
    public static final d SENSOR_DATA_FAILED;
    public static final d SENSOR_DATA_VALIDATED;

    static {
        d dVar = new d(j1.a("hSQ[|Cmjph|nacsiBseOR\u007fg}~fl\u007flx}\u007f"), 0);
        INITIALIZATION_BACKGROUND_THREAD = dVar;
        d dVar2 = new d(j1.a("hSQ[|Cmjph|nacsbMfoDItmfhu"), 1);
        INITIALIZATION_INVALID_URL = dVar2;
        d dVar3 = new d(j1.a("hSQ[|Cmjph|nacsmBybMD"), 2);
        INITIALIZATION_FAILED = dVar3;
        d dVar4 = new d(j1.a("hSQ[|Cmjph|nacseLo`MTg}aq"), 3);
        INITIALIZATION_NO_NETWORK = dVar4;
        d dVar5 = new d(j1.a("hSQ[|Cmjph|nacs}B|gLAdww"), 4);
        INITIALIZATION_VALIDATED = dVar5;
        d dVar6 = new d(j1.a("bRVI|E~ek`dbj"), 5);
        CONFIG_FAILED = dVar6;
        d dVar7 = new d(j1.a("bRVI|E~ukeacoyio"), 6);
        CONFIG_VALIDATED = dVar7;
        d dVar8 = new d(j1.a("dK]Aa]mjy}mik\u007fs}B|gLAdww"), 7);
        EVENT_LISTENER_VALIDATED = dVar8;
        d dVar9 = new d(j1.a("eXNFvG~ne}ah`rzjOyjITuv"), 8);
        DEVICE_MOTION_VALIDATED = dVar9;
        d dVar10 = new d(j1.a("eXNFvG~lx`mizlxbL~q^A|{w{m}s"), 9);
        DEVICE_ORIENTATION_VALIDATED = dVar10;
        d dVar11 = new d(j1.a("rXV\\zP~gk}ixxl`bGqzMD"), 10);
        SENSOR_DATA_VALIDATED = dVar11;
        d dVar12 = new d(j1.a("dK]Aa]mjy}mik\u007fsmBybMD"), 11);
        EVENT_LISTENER_FAILED = dVar12;
        d dVar13 = new d(j1.a("eXNFvG~ne}ah`rjjJ|kL"), 12);
        DEVICE_MOTION_FAILED = dVar13;
        d dVar14 = new d(j1.a("b^YPsChoom"), 13);
        CCA_FAILED = dVar14;
        d dVar15 = new d(j1.a("eXNFvG~lx`mizlxbL~qNAy~v~"), 14);
        DEVICE_ORIENTATION_FAILED = dVar15;
        d dVar16 = new d(j1.a("rXV\\zP~gk}ixhlegFt"), 15);
        SENSOR_DATA_FAILED = dVar16;
        d dVar17 = new d(j1.a("kNGIpVbkuoinbhh"), 16);
        JS_FETCH_FAILED = dVar17;
        d dVar18 = new d(j1.a("kNGIpVbkuz}dmh\u007fx"), 17);
        JS_FETCH_SUCCESS = dVar18;
        d dVar19 = new d(j1.a("bMJP\u007fQ~eo}koqkmbOuj"), 18);
        CPR_JS_FETCH_FAILED = dVar19;
        d dVar20 = new d(j1.a("bMJP\u007fQ~eo}koq~yh@u}["), 19);
        CPR_JS_FETCH_SUCCESS = dVar20;
        d dVar21 = new d(j1.a("bMJPvMoecnwaod`nG"), 20);
        CPR_CONFIG_FAILED = dVar21;
        d dVar22 = new d(j1.a("bMJPvMoecnwqoaeoBdkL"), 21);
        CPR_CONFIG_VALIDATED = dVar22;
        NTHfZX = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, dVar20, dVar21, dVar22};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) NTHfZX.clone();
    }
}
