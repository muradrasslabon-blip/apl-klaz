package com.google.firebase.perf.v1;

import com.google.protobuf.b1;
import com.google.protobuf.f1;
import com.google.protobuf.g1;
import com.google.protobuf.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends com.google.protobuf.x {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final n0 DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile b1 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private s0 counters_;
    private s0 customAttributes_;
    private long durationUs_;
    private boolean isAuto_;
    private String name_;
    private com.google.protobuf.f0 perfSessions_;
    private com.google.protobuf.f0 subtraces_;

    static {
        n0 n0Var = new n0();
        DEFAULT_INSTANCE = n0Var;
        com.google.protobuf.x.u(n0.class, n0Var);
    }

    public n0() {
        s0 s0Var = s0.b;
        this.counters_ = s0Var;
        this.customAttributes_ = s0Var;
        this.name_ = "";
        f1 f1Var = f1.d;
        this.subtraces_ = f1Var;
        this.perfSessions_ = f1Var;
    }

    public static s0 A(n0 n0Var) {
        s0 s0Var = n0Var.customAttributes_;
        if (!s0Var.a) {
            n0Var.customAttributes_ = s0Var.c();
        }
        return n0Var.customAttributes_;
    }

    public static void B(n0 n0Var, h0 h0Var) {
        n0Var.getClass();
        com.google.protobuf.f0 f0Var = n0Var.perfSessions_;
        if (!((com.google.protobuf.b) f0Var).a) {
            n0Var.perfSessions_ = com.google.protobuf.x.t(f0Var);
        }
        n0Var.perfSessions_.add(h0Var);
    }

    public static void C(n0 n0Var, List list) {
        com.google.protobuf.f0 f0Var = n0Var.perfSessions_;
        if (!((com.google.protobuf.b) f0Var).a) {
            n0Var.perfSessions_ = com.google.protobuf.x.t(f0Var);
        }
        com.google.protobuf.a.g(list, n0Var.perfSessions_);
    }

    public static void D(n0 n0Var, long j) {
        n0Var.bitField0_ |= 4;
        n0Var.clientStartTimeUs_ = j;
    }

    public static void E(n0 n0Var, long j) {
        n0Var.bitField0_ |= 8;
        n0Var.durationUs_ = j;
    }

    public static n0 J() {
        return DEFAULT_INSTANCE;
    }

    public static k0 P() {
        return (k0) DEFAULT_INSTANCE.k();
    }

    public static void w(n0 n0Var, String str) {
        n0Var.getClass();
        str.getClass();
        n0Var.bitField0_ |= 1;
        n0Var.name_ = str;
    }

    public static s0 x(n0 n0Var) {
        s0 s0Var = n0Var.counters_;
        if (!s0Var.a) {
            n0Var.counters_ = s0Var.c();
        }
        return n0Var.counters_;
    }

    public static void y(n0 n0Var, n0 n0Var2) {
        n0Var.getClass();
        n0Var2.getClass();
        com.google.protobuf.f0 f0Var = n0Var.subtraces_;
        if (!((com.google.protobuf.b) f0Var).a) {
            n0Var.subtraces_ = com.google.protobuf.x.t(f0Var);
        }
        n0Var.subtraces_.add(n0Var2);
    }

    public static void z(n0 n0Var, ArrayList arrayList) {
        com.google.protobuf.f0 f0Var = n0Var.subtraces_;
        if (!((com.google.protobuf.b) f0Var).a) {
            n0Var.subtraces_ = com.google.protobuf.x.t(f0Var);
        }
        com.google.protobuf.a.g(arrayList, n0Var.subtraces_);
    }

    public final boolean F() {
        return this.customAttributes_.containsKey("Hosting_activity");
    }

    public final int G() {
        return this.counters_.size();
    }

    public final Map H() {
        return Collections.unmodifiableMap(this.counters_);
    }

    public final Map I() {
        return Collections.unmodifiableMap(this.customAttributes_);
    }

    public final long K() {
        return this.durationUs_;
    }

    public final String L() {
        return this.name_;
    }

    public final com.google.protobuf.f0 M() {
        return this.perfSessions_;
    }

    public final com.google.protobuf.f0 N() {
        return this.subtraces_;
    }

    public final boolean O() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.x
    public final Object l(com.google.protobuf.w wVar) {
        b1 vVar;
        switch (j0.a[wVar.ordinal()]) {
            case 1:
                return new n0();
            case 2:
                return new k0(DEFAULT_INSTANCE);
            case 3:
                return new g1(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", l0.a, "subtraces_", n0.class, "customAttributes_", m0.a, "perfSessions_", h0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                b1 b1Var = PARSER;
                if (b1Var != null) {
                    return b1Var;
                }
                synchronized (n0.class) {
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
