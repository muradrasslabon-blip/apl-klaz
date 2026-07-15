package ebk.core.threatmetrix;

import com.lexisnexisrisk.threatmetrix.TMXEndNotifier;
import com.lexisnexisrisk.threatmetrix.TMXProfilingHandle;
import com.lexisnexisrisk.threatmetrix.TMXStatusCode;
import kotlin.c0;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements TMXEndNotifier {
    public final /* synthetic */ h a;

    public a(h hVar) {
        this.a = hVar;
    }

    @Override // com.lexisnexisrisk.threatmetrix.TMXEndNotifier
    public final void complete(TMXProfilingHandle.Result result) {
        TMXStatusCode status = result.getStatus();
        TMXStatusCode tMXStatusCode = TMXStatusCode.TMX_OK;
        c0 c0Var = c0.a;
        h hVar = this.a;
        if (status == tMXStatusCode) {
            hVar.resumeWith(c0Var);
        } else {
            timber.log.c.a.p(new IllegalStateException(result.getStatus().getDesc()));
            hVar.resumeWith(c0Var);
        }
    }
}
