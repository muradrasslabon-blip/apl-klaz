package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements m1 {
    public final /* synthetic */ int a;

    @Override // kotlinx.coroutines.flow.m1
    public final h a(kotlinx.coroutines.flow.internal.w wVar) {
        switch (this.a) {
            case 0:
                return new androidx.datastore.core.n(k1.START, 20);
            default:
                return new androidx.datastore.core.n(new ebk.ui.vip.send_message.n(wVar, (Continuation) null, 26), 21);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
