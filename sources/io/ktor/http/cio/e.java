package io.ktor.http.cio;

import com.amazon.aps.shared.analytics.APSEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends io.ktor.utils.io.pool.b {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i, int i2) {
        super(i);
        this.f = i2;
    }

    @Override // io.ktor.utils.io.pool.b
    public Object a(Object obj) {
        switch (this.f) {
            case 0:
                c cVar = (c) obj;
                ArrayList arrayList = cVar.a;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f.a.K0((int[]) it.next());
                }
                arrayList.clear();
                return cVar;
            case 1:
                int[] iArr = (int[]) obj;
                Arrays.fill(iArr, 0, iArr.length, -1);
                return iArr;
            default:
                return obj;
        }
    }

    @Override // io.ktor.utils.io.pool.b
    public final Object d() {
        switch (this.f) {
            case 0:
                c cVar = new c();
                cVar.a = new ArrayList();
                return cVar;
            case 1:
                int[] iArr = new int[768];
                for (int i = 0; i < 768; i++) {
                    iArr[i] = -1;
                }
                return iArr;
            case 2:
                return new char[APSEvent.EXCEPTION_LOG_SIZE];
            default:
                return new byte[4096];
        }
    }
}
