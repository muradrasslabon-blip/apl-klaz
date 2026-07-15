package io.ktor.client.plugins;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class ResponseException extends IllegalStateException {
    public final transient io.ktor.client.statement.b a;

    public ResponseException(io.ktor.client.statement.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(bVar);
        sb.append(". Text: \"");
        super(androidx.appcompat.app.s.v(sb, str, '\"'));
        this.a = bVar;
    }
}
