package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes5.dex */
public class ASN1ParsingException extends IllegalStateException {
    public final Exception a;

    public ASN1ParsingException(String str, Exception exc) {
        super(str);
        this.a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
