package ebk.data.entities.models.payment;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q6 implements kotlinx.serialization.b {
    public static final q6 b = new q6(0);
    public static final q6 c = new q6(1);
    public static final q6 d = new q6(2);
    public static final q6 e = new q6(3);
    public final /* synthetic */ int a;

    public /* synthetic */ q6(int i) {
        this.a = i;
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Object obj = null;
        switch (this.a) {
            case 0:
                try {
                    p6 p6Var = r6.Companion;
                    String strW = cVar.w();
                    p6Var.getClass();
                    Iterator<E> it = r6.getEntries().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (kotlin.jvm.internal.n.d(((r6) next).name(), strW)) {
                                obj = next;
                            }
                        }
                    }
                    r6 r6Var = (r6) obj;
                    return r6Var == null ? r6.GRAY : r6Var;
                } catch (IllegalArgumentException unused) {
                    return r6.GRAY;
                }
            case 1:
                try {
                    s6 s6Var = t6.Companion;
                    String strW2 = cVar.w();
                    s6Var.getClass();
                    Iterator<E> it2 = t6.getEntries().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (kotlin.jvm.internal.n.d(((t6) next2).name(), strW2)) {
                                obj = next2;
                            }
                        }
                    }
                    t6 t6Var = (t6) obj;
                    return t6Var == null ? t6.UNKNOWN : t6Var;
                } catch (IllegalArgumentException unused2) {
                    return t6.UNKNOWN;
                }
            case 2:
                try {
                    d7 d7Var = e7.Companion;
                    String strW3 = cVar.w();
                    d7Var.getClass();
                    Iterator<E> it3 = e7.getEntries().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next3 = it3.next();
                            if (kotlin.jvm.internal.n.d(((e7) next3).getRawValue(), strW3)) {
                                obj = next3;
                            }
                        }
                    }
                    e7 e7Var = (e7) obj;
                    return e7Var == null ? e7.UNKNOWN : e7Var;
                } catch (IllegalArgumentException unused3) {
                    return e7.UNKNOWN;
                }
            default:
                try {
                    n7 n7Var = o7.Companion;
                    String strW4 = cVar.w();
                    n7Var.getClass();
                    o7[] o7VarArrValues = o7.values();
                    int length = o7VarArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            o7 o7Var = o7VarArrValues[i];
                            if (kotlin.jvm.internal.n.d(o7Var.name(), strW4)) {
                                obj = o7Var;
                            } else {
                                i++;
                            }
                        }
                    }
                    return obj == null ? o7.MANUAL : obj;
                } catch (IllegalArgumentException unused4) {
                    return o7.MANUAL;
                }
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        switch (this.a) {
            case 0:
                return io.ktor.utils.io.core.b.a("iconColor");
            case 1:
                return io.ktor.utils.io.core.b.a("iconType");
            case 2:
                return io.ktor.utils.io.core.b.a("couponCodeState");
            default:
                return io.ktor.utils.io.core.b.a("shippingPaymentFlow");
        }
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        switch (this.a) {
            case 0:
                r6 r6Var = (r6) obj;
                r6Var.getClass();
                dVar.F(r6Var.toString());
                break;
            case 1:
                t6 t6Var = (t6) obj;
                t6Var.getClass();
                dVar.F(t6Var.toString());
                break;
            case 2:
                e7 e7Var = (e7) obj;
                e7Var.getClass();
                dVar.F(e7Var.getRawValue());
                break;
            default:
                o7 o7Var = (o7) obj;
                o7Var.getClass();
                dVar.F(o7Var.name());
                break;
        }
    }
}
