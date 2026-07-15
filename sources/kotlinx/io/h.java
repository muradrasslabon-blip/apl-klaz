package kotlinx.io;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.n;
import kotlin.text.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    public static final g a = new g(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", n.d(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer numJ = v.j(10, property);
        if (numJ != null && (iIntValue = numJ.intValue()) >= 0) {
            i = iIntValue;
        }
        d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        e = i4;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i3);
    }

    public static final void a(g gVar) {
        g gVar2 = a;
        gVar.getClass();
        if (gVar.f != null || gVar.g != null) {
            com.google.gson.internal.b.n("Failed requirement.");
            return;
        }
        f fVar = gVar.d;
        if (fVar != null && fVar.a != 0) {
            int iDecrementAndGet = f.b.decrementAndGet(fVar);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                com.google.gson.internal.b.g(iDecrementAndGet + 1, "Shared copies count is negative: ");
                return;
            }
            fVar.a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        gVar.b = 0;
        gVar.e = true;
        while (true) {
            g gVar3 = (g) atomicReferenceArray.get(id);
            if (gVar3 != gVar2) {
                int i = gVar3 != null ? gVar3.c : 0;
                if (i < 65536) {
                    gVar.f = gVar3;
                    gVar.c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, gVar3, gVar)) {
                        if (atomicReferenceArray.get(id) != gVar3) {
                            break;
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                gVar.b = 0;
                gVar.e = true;
                int id2 = (int) ((((long) c) - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = g;
                int i2 = 0;
                while (true) {
                    g gVar4 = (g) atomicReferenceArray2.get(id2);
                    if (gVar4 != gVar2) {
                        int i3 = (gVar4 != null ? gVar4.c : 0) + 8192;
                        if (i3 <= e) {
                            gVar.f = gVar4;
                            gVar.c = i3;
                            while (!atomicReferenceArray2.compareAndSet(id2, gVar4, gVar)) {
                                if (atomicReferenceArray2.get(id2) != gVar4) {
                                    break;
                                }
                            }
                            return;
                        }
                        int i4 = c;
                        if (i2 >= i4) {
                            return;
                        }
                        i2++;
                        id2 = (id2 + 1) & (i4 - 1);
                    }
                }
            }
        }
    }

    public static final g b() {
        AtomicReferenceArray atomicReferenceArray;
        g gVar;
        g gVar2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f;
            gVar = a;
            gVar2 = (g) atomicReferenceArray.getAndSet(id, gVar);
        } while (n.d(gVar2, gVar));
        if (gVar2 != null) {
            atomicReferenceArray.set(id, gVar2.f);
            gVar2.f = null;
            gVar2.c = 0;
            return gVar2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new g();
        }
        int i = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            g gVar3 = (g) atomicReferenceArray2.getAndSet(id2, gVar);
            if (!n.d(gVar3, gVar)) {
                if (gVar3 != null) {
                    atomicReferenceArray2.set(id2, gVar3.f);
                    gVar3.f = null;
                    gVar3.c = 0;
                    return gVar3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new g();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
