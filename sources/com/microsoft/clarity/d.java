package com.microsoft.clarity;

import com.microsoft.clarity.helpers.v;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p implements Function2 {
    public static final d c;
    public static final d d;
    public final /* synthetic */ int b;

    static {
        int i = 2;
        c = new d(i, 0);
        d = new d(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return Integer.valueOf(((Number) obj2).intValue());
            default:
                v vVar = (v) obj;
                v vVar2 = (v) obj2;
                vVar2.getClass();
                v vVar3 = v.FORCE_MASK;
                return (vVar == vVar3 || vVar2 == vVar3) ? vVar3 : vVar2;
        }
    }
}
