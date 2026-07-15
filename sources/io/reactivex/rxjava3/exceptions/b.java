package io.reactivex.rxjava3.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // io.reactivex.rxjava3.exceptions.a
    public final a F(Serializable serializable) {
        switch (this.a) {
            case 0:
                ((PrintStream) this.b).print(serializable);
                break;
            default:
                ((PrintWriter) this.b).print(serializable);
                break;
        }
        return this;
    }
}
