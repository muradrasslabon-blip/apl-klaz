package ebk.util.payment.google_pay;

import androidx.appcompat.app.s;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Function1 {
    public static final f a = new f();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        timber.log.a aVar = timber.log.c.a;
        String message = th != null ? th.getMessage() : null;
        if (message == null) {
            message = "";
        }
        aVar.l(s.s("Google Pay: IsReadyToPayRequest cancelled. Reason: [", message, "]"), new Object[0]);
        return c0.a;
    }
}
