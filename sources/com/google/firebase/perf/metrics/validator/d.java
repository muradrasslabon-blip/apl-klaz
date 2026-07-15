package com.google.firebase.perf.metrics.validator;

import com.google.firebase.perf.v1.n0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {
    public static final com.google.firebase.perf.logging.a c = com.google.firebase.perf.logging.a.d();
    public final n0 b;

    public d(n0 n0Var) {
        this.b = n0Var;
    }

    public static boolean d(n0 n0Var, int i) {
        if (n0Var != null) {
            com.google.firebase.perf.logging.a aVar = c;
            if (i > 1) {
                aVar.f("Exceed MAX_SUBTRACE_DEEP:1");
                return false;
            }
            for (Map.Entry entry : n0Var.H().entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    String strTrim = str.trim();
                    if (strTrim.isEmpty()) {
                        aVar.f("counterId is empty");
                    } else if (strTrim.length() > 100) {
                        aVar.f("counterId exceeded max length 100");
                    } else if (((Long) entry.getValue()) == null) {
                        aVar.f("invalid CounterValue:" + entry.getValue());
                        return false;
                    }
                }
                aVar.f("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            Iterator it = n0Var.N().iterator();
            while (it.hasNext()) {
                if (!d((n0) it.next(), i + 1)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e(n0 n0Var, int i) {
        Long l;
        com.google.firebase.perf.logging.a aVar = c;
        if (n0Var == null) {
            aVar.f("TraceMetric is null");
            return false;
        }
        if (i > 1) {
            aVar.f("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        String strL = n0Var.L();
        if (strL != null) {
            String strTrim = strL.trim();
            if (!strTrim.isEmpty() && strTrim.length() <= 100) {
                if (n0Var.K() <= 0) {
                    aVar.f("invalid TraceDuration:" + n0Var.K());
                    return false;
                }
                if (!n0Var.O()) {
                    aVar.f("clientStartTimeUs is null.");
                    return false;
                }
                if (n0Var.L().startsWith("_st_") && ((l = (Long) n0Var.H().get(com.google.firebase.perf.util.a.FRAMES_TOTAL.toString())) == null || l.compareTo((Long) 0L) <= 0)) {
                    aVar.f("non-positive totalFrames in screen trace " + n0Var.L());
                    return false;
                }
                Iterator it = n0Var.N().iterator();
                while (it.hasNext()) {
                    if (!e((n0) it.next(), i + 1)) {
                        return false;
                    }
                }
                for (Map.Entry entry : n0Var.I().entrySet()) {
                    try {
                        e.b((String) entry.getKey(), (String) entry.getValue());
                    } catch (IllegalArgumentException e) {
                        aVar.f(e.getLocalizedMessage());
                        return false;
                    }
                }
                return true;
            }
        }
        aVar.f("invalid TraceId:" + n0Var.L());
        return false;
    }

    @Override // com.google.firebase.perf.metrics.validator.e
    public final boolean a() {
        n0 n0Var = this.b;
        boolean zE = e(n0Var, 0);
        com.google.firebase.perf.logging.a aVar = c;
        if (!zE) {
            aVar.f("Invalid Trace:" + n0Var.L());
            return false;
        }
        if (n0Var.G() <= 0) {
            Iterator it = n0Var.N().iterator();
            while (it.hasNext()) {
                if (((n0) it.next()).G() > 0) {
                }
            }
            return true;
        }
        if (d(n0Var, 0)) {
            return true;
        }
        aVar.f("Invalid Counters for Trace:" + n0Var.L());
        return false;
    }
}
