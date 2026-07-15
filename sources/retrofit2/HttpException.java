package retrofit2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class HttpException extends RuntimeException {
    public final int a;
    public final String b;
    public final transient l0 c;

    public HttpException(l0 l0Var) {
        Objects.requireNonNull(l0Var, "response == null");
        StringBuilder sb = new StringBuilder("HTTP ");
        okhttp3.j0 j0Var = l0Var.a;
        int i = j0Var.d;
        sb.append(i);
        sb.append(" ");
        String str = j0Var.c;
        sb.append(str);
        super(sb.toString());
        this.a = i;
        this.b = str;
        this.c = l0Var;
    }
}
