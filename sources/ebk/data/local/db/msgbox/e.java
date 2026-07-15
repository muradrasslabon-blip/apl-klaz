package ebk.data.local.db.msgbox;

import java.util.Iterator;
import java.util.List;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List c;

    public /* synthetic */ e(String str, int i, List list) {
        this.a = i;
        this.b = str;
        this.c = list;
    }

    /* JADX WARN: Finally extract failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i = this.a;
        c0 c0Var = c0.a;
        int i2 = 1;
        List list = this.c;
        String str = this.b;
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        switch (i) {
            case 0:
                aVar.getClass();
                androidx.sqlite.c cVarS0 = aVar.S0(str);
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        cVarS0.t(i2, (String) it.next());
                        i2++;
                    }
                    cVarS0.R0();
                    cVarS0.close();
                    return c0Var;
                } catch (Throwable th) {
                    cVarS0.close();
                    throw th;
                }
            case 1:
                aVar.getClass();
                androidx.sqlite.c cVarS02 = aVar.S0(str);
                try {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        cVarS02.t(i2, (String) it2.next());
                        i2++;
                    }
                    cVarS02.R0();
                    cVarS02.close();
                    return c0Var;
                } catch (Throwable th2) {
                    cVarS02.close();
                    throw th2;
                }
            default:
                aVar.getClass();
                androidx.sqlite.c cVarS03 = aVar.S0(str);
                try {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        cVarS03.t(i2, (String) it3.next());
                        i2++;
                    }
                    cVarS03.R0();
                    cVarS03.close();
                    return c0Var;
                } catch (Throwable th3) {
                    cVarS03.close();
                    throw th3;
                }
        }
    }
}
