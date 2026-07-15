package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class b1 implements kotlinx.serialization.descriptors.e, l {
    public final String a;
    public final b0 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final kotlin.h i;
    public final kotlin.h j;
    public final kotlin.h k;

    public b1(String str, b0 b0Var, int i) {
        this.a = str;
        this.b = b0Var;
        this.c = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i4 = this.c;
        this.f = new List[i4];
        this.g = new boolean[i4];
        this.h = kotlin.collections.h0.a;
        kotlin.k kVar = kotlin.k.PUBLICATION;
        this.i = kotlin.j.e(kVar, new Function0(this) { // from class: kotlinx.serialization.internal.a1
            public final /* synthetic */ b1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                kotlinx.serialization.b[] bVarArrChildSerializers;
                ArrayList arrayList;
                int i5 = i2;
                b1 b1Var = this.b;
                switch (i5) {
                    case 0:
                        b0 b0Var2 = b1Var.b;
                        return (b0Var2 == null || (bVarArrChildSerializers = b0Var2.childSerializers()) == null) ? z0.b : bVarArrChildSerializers;
                    case 1:
                        b0 b0Var3 = b1Var.b;
                        if (b0Var3 != null) {
                            kotlinx.serialization.b[] bVarArrA = b0Var3.a();
                            arrayList = new ArrayList(bVarArrA.length);
                            for (kotlinx.serialization.b bVar : bVarArrA) {
                                arrayList.add(bVar.getDescriptor());
                            }
                        } else {
                            arrayList = null;
                        }
                        return z0.c(arrayList);
                    default:
                        return Integer.valueOf(z0.f(b1Var, (kotlinx.serialization.descriptors.e[]) b1Var.j.getValue()));
                }
            }
        });
        final int i5 = 1;
        this.j = kotlin.j.e(kVar, new Function0(this) { // from class: kotlinx.serialization.internal.a1
            public final /* synthetic */ b1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                kotlinx.serialization.b[] bVarArrChildSerializers;
                ArrayList arrayList;
                int i52 = i5;
                b1 b1Var = this.b;
                switch (i52) {
                    case 0:
                        b0 b0Var2 = b1Var.b;
                        return (b0Var2 == null || (bVarArrChildSerializers = b0Var2.childSerializers()) == null) ? z0.b : bVarArrChildSerializers;
                    case 1:
                        b0 b0Var3 = b1Var.b;
                        if (b0Var3 != null) {
                            kotlinx.serialization.b[] bVarArrA = b0Var3.a();
                            arrayList = new ArrayList(bVarArrA.length);
                            for (kotlinx.serialization.b bVar : bVarArrA) {
                                arrayList.add(bVar.getDescriptor());
                            }
                        } else {
                            arrayList = null;
                        }
                        return z0.c(arrayList);
                    default:
                        return Integer.valueOf(z0.f(b1Var, (kotlinx.serialization.descriptors.e[]) b1Var.j.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.k = kotlin.j.e(kVar, new Function0(this) { // from class: kotlinx.serialization.internal.a1
            public final /* synthetic */ b1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                kotlinx.serialization.b[] bVarArrChildSerializers;
                ArrayList arrayList;
                int i52 = i6;
                b1 b1Var = this.b;
                switch (i52) {
                    case 0:
                        b0 b0Var2 = b1Var.b;
                        return (b0Var2 == null || (bVarArrChildSerializers = b0Var2.childSerializers()) == null) ? z0.b : bVarArrChildSerializers;
                    case 1:
                        b0 b0Var3 = b1Var.b;
                        if (b0Var3 != null) {
                            kotlinx.serialization.b[] bVarArrA = b0Var3.a();
                            arrayList = new ArrayList(bVarArrA.length);
                            for (kotlinx.serialization.b bVar : bVarArrA) {
                                arrayList.add(bVar.getDescriptor());
                            }
                        } else {
                            arrayList = null;
                        }
                        return z0.c(arrayList);
                    default:
                        return Integer.valueOf(z0.f(b1Var, (kotlinx.serialization.descriptors.e[]) b1Var.j.getValue()));
                }
            }
        });
    }

    @Override // kotlinx.serialization.internal.l
    public final Set a() {
        return this.h.keySet();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.e
    public io.ktor.websocket.a d() {
        return kotlinx.serialization.descriptors.j.b;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b1) {
            kotlinx.serialization.descriptors.e eVar = (kotlinx.serialization.descriptors.e) obj;
            if (this.a.equals(eVar.i()) && Arrays.equals((kotlinx.serialization.descriptors.e[]) this.j.getValue(), (kotlinx.serialization.descriptors.e[]) ((b1) obj).j.getValue())) {
                int iE = eVar.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (kotlin.jvm.internal.n.d(h(i2).i(), eVar.h(i2).i()) && kotlin.jvm.internal.n.d(h(i2).d(), eVar.h(i2).d())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String f(int i) {
        return this.e[i];
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List g(int i) {
        List list = this.f[i];
        return list == null ? kotlin.collections.g0.a : list;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List getAnnotations() {
        return kotlin.collections.g0.a;
    }

    @Override // kotlinx.serialization.descriptors.e
    public kotlinx.serialization.descriptors.e h(int i) {
        return ((kotlinx.serialization.b[]) this.i.getValue())[i].getDescriptor();
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String i() {
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean j(int i) {
        return this.g[i];
    }

    public final void k(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public final void l(Annotation annotation) {
        annotation.getClass();
        int i = this.d;
        List[] listArr = this.f;
        List arrayList = listArr[i];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            listArr[this.d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public String toString() {
        return z0.l(this);
    }
}
