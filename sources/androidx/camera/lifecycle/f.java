package androidx.camera.lifecycle;

import androidx.camera.core.j1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final Object a = new Object();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayDeque d = new ArrayDeque();
    public androidx.camera.camera2.adapter.e e;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0003, B:6:0x001f, B:10:0x0024, B:12:0x0030, B:13:0x0032, B:15:0x0035, B:45:0x008d, B:46:0x0090, B:48:0x00a0, B:49:0x00a3, B:52:0x00a6, B:53:0x00ab, B:20:0x003b, B:21:0x003c, B:22:0x003d, B:23:0x0041, B:25:0x0047, B:27:0x005e, B:29:0x0068, B:30:0x006a, B:37:0x0078, B:39:0x007e, B:40:0x0082, B:41:0x0089, B:44:0x008c, B:31:0x006b, B:35:0x0075, B:34:0x0071, B:14:0x0033), top: B:56:0x0003, inners: #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(androidx.camera.lifecycle.b r6, com.iab.omid.library.amazon.walking.c r7, androidx.camera.camera2.adapter.e r8) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.a
            monitor-enter(r0)
            java.util.Collection r1 = r7.f     // Catch: java.lang.Throwable -> L21
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L21
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L21
            r1 = r1 ^ 1
            androidx.core.util.e.c(r1)     // Catch: java.lang.Throwable -> L21
            r5.e = r8     // Catch: java.lang.Throwable -> L21
            androidx.lifecycle.LifecycleOwner r8 = r6.s()     // Catch: java.lang.Throwable -> L21
            r5.e(r8)     // Catch: java.lang.Throwable -> L21
            androidx.camera.lifecycle.e r1 = r5.c(r8)     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L24
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return
        L21:
            r5 = move-exception
            goto Lac
        L24:
            java.util.HashMap r2 = r5.c     // Catch: java.lang.Throwable -> L21
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L21
            java.util.Set r1 = (java.util.Set) r1     // Catch: java.lang.Throwable -> L21
            androidx.camera.camera2.adapter.e r2 = r5.e     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L3d
            java.lang.Object r3 = r2.b     // Catch: java.lang.Throwable -> L21
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L21
            int r2 = r2.e     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
            r3 = 2
            if (r2 == r3) goto L8d
            goto L3d
        L3a:
            r5 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
            throw r5     // Catch: java.lang.Throwable -> L21
        L3d:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L21
        L41:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L8d
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L21
            androidx.camera.lifecycle.a r2 = (androidx.camera.lifecycle.a) r2     // Catch: java.lang.Throwable -> L21
            java.util.HashMap r3 = r5.b     // Catch: java.lang.Throwable -> L21
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.Throwable -> L21
            androidx.camera.lifecycle.b r2 = (androidx.camera.lifecycle.b) r2     // Catch: java.lang.Throwable -> L21
            r2.getClass()     // Catch: java.lang.Throwable -> L21
            boolean r3 = r2.equals(r6)     // Catch: java.lang.Throwable -> L21
            if (r3 != 0) goto L41
            java.util.List r3 = r2.t()     // Catch: java.lang.Throwable -> L21
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L21
            if (r3 != 0) goto L41
            java.lang.Object r3 = r2.a     // Catch: java.lang.Throwable -> L21
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L21
            com.iab.omid.library.amazon.walking.c r4 = r2.f     // Catch: java.lang.Throwable -> L8a
            if (r4 != 0) goto L71
            r4 = 0
            goto L75
        L71:
            boolean r4 = r4.b()     // Catch: java.lang.Throwable -> L8a
        L75:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8a
            if (r4 != 0) goto L82
            boolean r3 = r7.b()     // Catch: java.lang.Throwable -> L21
            if (r3 != 0) goto L82
            r2.w()     // Catch: java.lang.Throwable -> L21
            goto L41
        L82:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L21
            java.lang.String r6 = "Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first."
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L21
            throw r5     // Catch: java.lang.Throwable -> L21
        L8a:
            r5 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8a
            throw r5     // Catch: java.lang.Throwable -> L21
        L8d:
            r6.l(r7)     // Catch: java.lang.Throwable -> L21 androidx.camera.core.internal.CameraUseCaseAdapter$CameraException -> La5
            androidx.lifecycle.Lifecycle r6 = r8.getLifecycle()     // Catch: java.lang.Throwable -> L21
            androidx.lifecycle.Lifecycle$State r6 = r6.b()     // Catch: java.lang.Throwable -> L21
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.STARTED     // Catch: java.lang.Throwable -> L21
            boolean r6 = r6.a(r7)     // Catch: java.lang.Throwable -> L21
            if (r6 == 0) goto La3
            r5.g(r8)     // Catch: java.lang.Throwable -> L21
        La3:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return
        La5:
            r5 = move-exception
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L21
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L21
            throw r6     // Catch: java.lang.Throwable -> L21
        Lac:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.lifecycle.f.a(androidx.camera.lifecycle.b, com.iab.omid.library.amazon.walking.c, androidx.camera.camera2.adapter.e):void");
    }

    public final b b(LifecycleOwner lifecycleOwner, androidx.camera.core.internal.f fVar, j1 j1Var) {
        synchronized (this.a) {
            try {
                androidx.core.util.e.b("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", this.b.get(new a(System.identityHashCode(lifecycleOwner), fVar.d)) == null);
                b bVar = new b(lifecycleOwner, fVar, j1Var);
                if (((ArrayList) fVar.y()).isEmpty()) {
                    bVar.u();
                }
                if (lifecycleOwner.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                    return bVar;
                }
                f(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final e c(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                for (e eVar : this.c.keySet()) {
                    if (lifecycleOwner.equals(eVar.b)) {
                        return eVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                e eVarC = c(lifecycleOwner);
                if (eVarC == null) {
                    return false;
                }
                Iterator it = ((Set) this.c.get(eVarC)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.t().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(LifecycleOwner lifecycleOwner) {
        HashMap map;
        androidx.camera.core.impl.d dVar;
        e eVarC = c(lifecycleOwner);
        if (eVarC == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Set set = (Set) this.c.get(eVarC);
        Objects.requireNonNull(set);
        Iterator it = set.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.b;
            if (!zHasNext) {
                break;
            }
            a aVar = (a) it.next();
            b bVar = (b) map.get(aVar);
            if (bVar != null) {
                androidx.camera.core.internal.f fVar = bVar.c;
                if (fVar.a.a.n() || ((dVar = fVar.b) != null && dVar.a.n())) {
                    hashSet.add(aVar);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        androidx.camera.core.c.W("LifecycleCameraRepository", "Removing " + hashSet.size() + " stale LifecycleCamera(s).");
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            b bVar2 = (b) map.get((a) it2.next());
            Objects.requireNonNull(bVar2);
            l(bVar2);
        }
    }

    public final void f(b bVar) {
        synchronized (this.a) {
            try {
                LifecycleOwner lifecycleOwnerS = bVar.s();
                a aVar = new a(System.identityHashCode(lifecycleOwnerS), bVar.c.d);
                e eVarC = c(lifecycleOwnerS);
                Set hashSet = eVarC != null ? (Set) this.c.get(eVarC) : new HashSet();
                hashSet.add(aVar);
                this.b.put(aVar, bVar);
                if (eVarC == null) {
                    e eVar = new e(lifecycleOwnerS, this);
                    this.c.put(eVar, hashSet);
                    lifecycleOwnerS.getLifecycle().a(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003a A[Catch: all -> 0x000b, TryCatch #1 {all -> 0x000b, blocks: (B:4:0x0003, B:6:0x0009, B:10:0x000d, B:12:0x0015, B:28:0x0047, B:29:0x004a, B:13:0x001b, B:15:0x001f, B:16:0x0021, B:18:0x0024, B:23:0x002a, B:24:0x002b, B:25:0x002c, B:27:0x003a, B:17:0x0022), top: B:35:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(androidx.lifecycle.LifecycleOwner r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.a
            monitor-enter(r0)
            boolean r1 = r3.d(r4)     // Catch: java.lang.Throwable -> Lb
            if (r1 != 0) goto Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r3 = move-exception
            goto L4c
        Ld:
            java.util.ArrayDeque r1 = r3.d     // Catch: java.lang.Throwable -> Lb
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L1b
            java.util.ArrayDeque r1 = r3.d     // Catch: java.lang.Throwable -> Lb
            r1.push(r4)     // Catch: java.lang.Throwable -> Lb
            goto L47
        L1b:
            androidx.camera.camera2.adapter.e r1 = r3.e     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L2c
            java.lang.Object r2 = r1.b     // Catch: java.lang.Throwable -> Lb
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Lb
            int r1 = r1.e     // Catch: java.lang.Throwable -> L29
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            r2 = 2
            if (r1 == r2) goto L47
            goto L2c
        L29:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r3     // Catch: java.lang.Throwable -> Lb
        L2c:
            java.util.ArrayDeque r1 = r3.d     // Catch: java.lang.Throwable -> Lb
            java.lang.Object r1 = r1.peek()     // Catch: java.lang.Throwable -> Lb
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1     // Catch: java.lang.Throwable -> Lb
            boolean r2 = r4.equals(r1)     // Catch: java.lang.Throwable -> Lb
            if (r2 != 0) goto L47
            r3.i(r1)     // Catch: java.lang.Throwable -> Lb
            java.util.ArrayDeque r1 = r3.d     // Catch: java.lang.Throwable -> Lb
            r1.remove(r4)     // Catch: java.lang.Throwable -> Lb
            java.util.ArrayDeque r1 = r3.d     // Catch: java.lang.Throwable -> Lb
            r1.push(r4)     // Catch: java.lang.Throwable -> Lb
        L47:
            r3.n(r4)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.lifecycle.f.g(androidx.lifecycle.LifecycleOwner):void");
    }

    public final void h(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                this.d.remove(lifecycleOwner);
                i(lifecycleOwner);
                if (!this.d.isEmpty()) {
                    n((LifecycleOwner) this.d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                e eVarC = c(lifecycleOwner);
                if (eVarC == null) {
                    return;
                }
                Iterator it = ((Set) this.c.get(eVarC)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    bVar.getClass();
                    bVar.u();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(com.iab.omid.library.amazon.walking.c cVar, HashSet hashSet) {
        Set<a> setKeySet = hashSet;
        synchronized (this.a) {
            if (hashSet == null) {
                try {
                    setKeySet = this.b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (a aVar : setKeySet) {
                if (this.b.containsKey(aVar)) {
                    b bVar = (b) this.b.get(aVar);
                    boolean zIsEmpty = bVar.t().isEmpty();
                    bVar.v(cVar);
                    if (!zIsEmpty && bVar.t().isEmpty()) {
                        h(bVar.s());
                    }
                }
            }
        }
    }

    public final void k(HashSet hashSet) {
        Set setKeySet = hashSet;
        synchronized (this.a) {
            if (hashSet == null) {
                try {
                    setKeySet = this.b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                b bVar = (b) this.b.get((a) it.next());
                if (bVar != null) {
                    bVar.w();
                    h(bVar.s());
                }
            }
        }
    }

    public final void l(b bVar) {
        synchronized (this.a) {
            try {
                LifecycleOwner lifecycleOwnerS = bVar.s();
                a aVar = new a(System.identityHashCode(lifecycleOwnerS), bVar.c.d);
                this.b.remove(aVar);
                HashSet hashSet = new HashSet();
                for (e eVar : this.c.keySet()) {
                    if (lifecycleOwnerS.equals(eVar.b)) {
                        Set set = (Set) this.c.get(eVar);
                        set.remove(aVar);
                        if (set.isEmpty()) {
                            hashSet.add(eVar.b);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m((LifecycleOwner) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                e eVarC = c(lifecycleOwner);
                if (eVarC == null) {
                    return;
                }
                h(lifecycleOwner);
                Iterator it = ((Set) this.c.get(eVarC)).iterator();
                while (it.hasNext()) {
                    this.b.remove((a) it.next());
                }
                this.c.remove(eVarC);
                eVarC.b.getLifecycle().c(eVarC);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(LifecycleOwner lifecycleOwner) {
        synchronized (this.a) {
            try {
                Iterator it = ((Set) this.c.get(c(lifecycleOwner))).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.t().isEmpty()) {
                        bVar.x();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
