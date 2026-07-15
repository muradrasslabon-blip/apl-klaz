package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DispatchException extends Exception {
    public final Throwable a;

    public DispatchException(Throwable th, w wVar, kotlin.coroutines.f fVar) {
        super("Coroutine dispatcher " + wVar + " threw an exception, context = " + fVar, th);
        this.a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
