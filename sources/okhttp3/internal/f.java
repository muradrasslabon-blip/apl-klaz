package okhttp3.internal;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import org.bouncycastle.asn1.ASN1Exception;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.prebid.mobile.rendering.bidding.loader.BidLoader;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements BidLoader.BidRefreshListener {
    public static /* synthetic */ void b() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void c(int i, int i2) throws EOFException {
        throw new EOFException("DEF length " + i + ((Object) " object truncated by ") + i2);
    }

    public static /* synthetic */ void d(int i, String str) throws IOException {
        throw new IOException(str + i);
    }

    public static /* synthetic */ void e(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void f(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void g(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void h(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void i(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void j(String str, Object obj, Exception exc) {
        throw new ASN1ParsingException(str + obj, exc);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void l(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void m() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void n(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void o(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void q(String str, Object obj, Object obj2, Object obj3) throws IOException {
        throw new IOException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void r(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void s(Object obj) throws InvalidKeySpecException {
        throw new InvalidKeySpecException(obj.toString());
    }

    public static /* synthetic */ void t(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void u(Object obj, String str) throws ASN1Exception {
        throw new ASN1Exception(str + obj);
    }

    public static /* synthetic */ void v(Object obj, String str) throws InvalidKeySpecException {
        throw new InvalidKeySpecException(str + obj + ((Object) "."));
    }

    @Override // org.prebid.mobile.rendering.bidding.loader.BidLoader.BidRefreshListener
    public boolean a() {
        return true;
    }
}
