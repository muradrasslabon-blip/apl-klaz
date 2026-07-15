package com.google.firebase.perf.v1;

import com.google.protobuf.b1;
import com.google.protobuf.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.protobuf.x {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final o DEFAULT_INSTANCE;
    private static volatile b1 PARSER = null;
    public static final int SYSTEM_TIME_US_FIELD_NUMBER = 3;
    public static final int USER_TIME_US_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private long systemTimeUs_;
    private long userTimeUs_;

    static {
        o oVar = new o();
        DEFAULT_INSTANCE = oVar;
        com.google.protobuf.x.u(o.class, oVar);
    }

    public static void w(o oVar, long j) {
        oVar.bitField0_ |= 1;
        oVar.clientTimeUs_ = j;
    }

    public static void x(o oVar, long j) {
        oVar.bitField0_ |= 2;
        oVar.userTimeUs_ = j;
    }

    public static void y(o oVar, long j) {
        oVar.bitField0_ |= 4;
        oVar.systemTimeUs_ = j;
    }

    public static n z() {
        return (n) DEFAULT_INSTANCE.k();
    }

    @Override // com.google.protobuf.x
    public final Object l(com.google.protobuf.w wVar) {
        b1 vVar;
        switch (m.a[wVar.ordinal()]) {
            case 1:
                return new o();
            case 2:
                return new n(DEFAULT_INSTANCE);
            case 3:
                return new g1(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "clientTimeUs_", "userTimeUs_", "systemTimeUs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                b1 b1Var = PARSER;
                if (b1Var != null) {
                    return b1Var;
                }
                synchronized (o.class) {
                    try {
                        vVar = PARSER;
                        if (vVar == null) {
                            vVar = new com.google.protobuf.v();
                            PARSER = vVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return vVar;
            case 6:
                return (byte) 1;
            default:
                com.google.gson.internal.b.d();
            case 7:
                return null;
        }
    }
}
