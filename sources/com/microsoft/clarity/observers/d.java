package com.microsoft.clarity.observers;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ f c;
    public final /* synthetic */ Activity d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(f fVar, Activity activity, int i) {
        super(0);
        this.b = i;
        this.c = fVar;
        this.d = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.b;
        c0 c0Var = c0.a;
        f fVar = this.c;
        Activity activity = this.d;
        switch (i) {
            case 0:
                fVar.c.remove(Integer.valueOf(activity.hashCode()));
                if (fVar.g) {
                    com.microsoft.clarity.models.j jVar = com.microsoft.clarity.utils.g.a;
                    com.microsoft.clarity.utils.g.d(activity + " is destroyed.");
                    Iterator it = fVar.b.iterator();
                    while (it.hasNext()) {
                        ((com.microsoft.clarity.observers.callbacks.b) it.next()).onActivityDestroyed(activity);
                    }
                }
                break;
            case 1:
                fVar.c.put(Integer.valueOf(activity.hashCode()), c.ON_PAUSE);
                if (fVar.g) {
                    com.microsoft.clarity.models.j jVar2 = com.microsoft.clarity.utils.g.a;
                    com.microsoft.clarity.utils.g.d(activity + " is paused.");
                    Iterator it2 = fVar.b.iterator();
                    while (it2.hasNext()) {
                        ((com.microsoft.clarity.observers.callbacks.b) it2.next()).onActivityPaused(activity);
                    }
                }
                break;
            default:
                LinkedHashMap linkedHashMap = fVar.c;
                WeakReference weakReference = fVar.e;
                boolean z = kotlin.jvm.internal.n.d(weakReference != null ? (Activity) weakReference.get() : null, activity) && linkedHashMap.get(Integer.valueOf(activity.hashCode())) == c.ON_RESUME;
                if (!z) {
                    linkedHashMap.put(Integer.valueOf(activity.hashCode()), c.ON_RESUME);
                    fVar.d = new WeakReference(activity);
                }
                if (fVar.g && !z) {
                    com.microsoft.clarity.models.j jVar3 = com.microsoft.clarity.utils.g.a;
                    com.microsoft.clarity.utils.g.d(activity + " is resumed.");
                    Iterator it3 = fVar.b.iterator();
                    while (it3.hasNext()) {
                        ((com.microsoft.clarity.observers.callbacks.b) it3.next()).onActivityResumed(activity);
                    }
                    fVar.e = new WeakReference(activity);
                }
                break;
        }
        return c0Var;
    }
}
