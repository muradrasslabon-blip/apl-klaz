package androidx.transition;

import android.graphics.ColorSpace;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.algolia.client.exception.AlgoliaClientException;
import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.UnknownFieldException;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 {
    public static final l0 b = new l0(0);
    public static final l0 c = new l0(1);
    public static final l0 d = new l0(2);
    public static final l0 e = new l0(3);
    public static final l0 f = new l0(4);
    public final /* synthetic */ int a;

    public /* synthetic */ l0(int i) {
        this.a = i;
    }

    public static /* bridge */ /* synthetic */ ColorSpace b(Object obj) {
        return (ColorSpace) obj;
    }

    public static /* synthetic */ void d() {
        throw new RuntimeException();
    }

    public static void e(int i) {
        throw new UnknownFieldException(androidx.appcompat.app.s.l(i, "An unknown field for index "));
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void g(Class cls, JSONException jSONException) {
        throw new ModelSerializationException(androidx.appcompat.app.s.s("Unexpected exception while serializing ", cls.getSimpleName(), "."), jSONException);
    }

    public static /* synthetic */ void h(Object obj) {
        throw new AlgoliaClientException("Failed to deserialize json element: " + obj, null);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(Object obj, String str, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void k(Object obj, StringBuilder sb) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void l(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void m(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void n(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void o() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void p(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void q(Object obj, StringBuilder sb) {
        sb.append(" at path ");
        sb.append(obj);
        throw new com.airbnb.lottie.parser.moshi.a(sb.toString(), 0);
    }

    public static /* synthetic */ void r() {
        throw new NoWhenBranchMatchedException();
    }
}
