package ebk.core.tracing.firebase;

import com.google.firebase.perf.metrics.Trace;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(ebk.core.tracing.a aVar) {
        aVar.getClass();
        com.google.firebase.perf.b bVarA = com.google.firebase.perf.b.a();
        String strName = aVar.name();
        bVarA.getClass();
        Trace traceB = com.google.firebase.perf.b.b(strName);
        this.a.put(aVar, traceB);
        traceB.start();
    }

    public final void b(ebk.core.tracing.a aVar) {
        aVar.getClass();
        Trace trace = (Trace) this.a.get(aVar);
        if (trace != null) {
            trace.stop();
        }
    }
}
