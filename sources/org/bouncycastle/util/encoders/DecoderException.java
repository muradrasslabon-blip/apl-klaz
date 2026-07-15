package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes5.dex */
public class DecoderException extends IllegalStateException {
    public Exception a;

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
