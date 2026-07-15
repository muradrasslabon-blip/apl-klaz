package ebk.data.remote.exception;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class OfflineException extends IOException {
    public final Throwable a;

    public OfflineException(Throwable th, int i) {
        super(th != null ? th.toString() : null, th);
        this.a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        String message = super.getMessage();
        return message == null ? "" : message;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        return message == null ? "" : message;
    }

    public /* synthetic */ OfflineException() {
        this(null, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfflineException(Throwable th) {
        this(th, 0);
        th.getClass();
    }
}
