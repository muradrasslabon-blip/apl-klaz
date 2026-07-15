package kotlinx.datetime.internal.format;

import java.util.List;
import retrofit2.l0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements kotlinx.datetime.internal.format.parser.a, org.bouncycastle.crypto.b, retrofit2.f {
    public final Object a;

    public /* synthetic */ l(Object obj) {
        this.a = obj;
    }

    @Override // org.bouncycastle.crypto.b
    public String a() {
        return (String) this.a;
    }

    @Override // kotlinx.datetime.internal.format.parser.a
    public Object b(Object obj, Object obj2) {
        String str = (String) obj2;
        str.getClass();
        m mVar = (m) this.a;
        u uVar = mVar.a;
        r rVar = uVar.a;
        List list = mVar.b;
        Integer num = (Integer) rVar.b(obj, Integer.valueOf(list.indexOf(str) + uVar.b));
        if (num != null) {
            return (String) list.get(num.intValue() - uVar.b);
        }
        return null;
    }

    @Override // retrofit2.f
    public void c(retrofit2.c cVar, Throwable th) {
        ((retrofit2.g) this.a).completeExceptionally(th);
    }

    @Override // retrofit2.f
    public void j(retrofit2.c cVar, l0 l0Var) {
        ((retrofit2.g) this.a).complete(l0Var);
    }
}
