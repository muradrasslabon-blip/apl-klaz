package com.google.firebase.perf.v1;

import com.google.protobuf.b1;
import com.google.protobuf.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.protobuf.x {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final f DEFAULT_INSTANCE;
    private static volatile b1 PARSER = null;
    public static final int USED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private int usedAppJavaHeapMemoryKb_;

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        com.google.protobuf.x.u(f.class, fVar);
    }

    public static void w(f fVar, long j) {
        fVar.bitField0_ |= 1;
        fVar.clientTimeUs_ = j;
    }

    public static void x(f fVar, int i) {
        fVar.bitField0_ |= 2;
        fVar.usedAppJavaHeapMemoryKb_ = i;
    }

    public static e y() {
        return (e) DEFAULT_INSTANCE.k();
    }

    @Override // com.google.protobuf.x
    public final Object l(com.google.protobuf.w wVar) {
        b1 vVar;
        switch (d.a[wVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new e(DEFAULT_INSTANCE);
            case 3:
                return new g1(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001", new Object[]{"bitField0_", "clientTimeUs_", "usedAppJavaHeapMemoryKb_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                b1 b1Var = PARSER;
                if (b1Var != null) {
                    return b1Var;
                }
                synchronized (f.class) {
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
