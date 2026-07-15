package com.microsoft.clarity;

import androidx.work.impl.model.q;
import com.microsoft.clarity.helpers.f0;
import com.microsoft.clarity.managers.j;
import com.microsoft.clarity.models.l;
import com.microsoft.clarity.models.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static com.microsoft.clarity.managers.g a;
    public static boolean b;
    public static boolean g;
    public static q h;
    public static final ArrayList c = new ArrayList();
    public static final ArrayList d = new ArrayList();
    public static final LinkedHashMap e = new LinkedHashMap();
    public static final ArrayList f = new ArrayList();
    public static final Object i = new Object();

    public static final void a(Exception exc, com.microsoft.clarity.models.telemetry.d dVar) {
        com.microsoft.clarity.managers.g gVar = a;
        if (gVar != null) {
            exc.getClass();
            dVar.getClass();
            f0 f0Var = gVar.c;
            j jVar = gVar.b;
            n nVar = jVar.m;
            f0Var.b(exc, dVar, nVar != null ? new l(nVar, jVar.n) : null);
            return;
        }
        f0 f0Var2 = com.microsoft.clarity.di.a.d;
        if (f0Var2 != null) {
            f0Var2.b(exc, dVar, null);
        }
        if (f0Var2 == null) {
            com.microsoft.clarity.utils.g.c(exc.toString());
        }
    }
}
