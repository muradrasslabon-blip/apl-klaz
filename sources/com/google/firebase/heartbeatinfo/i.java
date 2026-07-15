package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.os.Build;
import androidx.camera.core.impl.utils.r;
import androidx.compose.ui.input.pointer.l0;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static final androidx.datastore.preferences.core.d b = new androidx.datastore.preferences.core.d("fire-global");
    public static final androidx.datastore.preferences.core.d c = new androidx.datastore.preferences.core.d("fire-count");
    public static final androidx.datastore.preferences.core.d d = new androidx.datastore.preferences.core.d("last-used-date");
    public final com.google.firebase.datastorage.b a;

    public i(Context context, String str) {
        this.a = new com.google.firebase.datastorage.b(context, "FirebaseHeartBeat".concat(str));
    }

    public final synchronized ArrayList a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strB = b(System.currentTimeMillis());
            com.google.firebase.datastorage.b bVar = this.a;
            bVar.getClass();
            for (Map.Entry entry : ((Map) b0.y(kotlin.coroutines.g.a, new l0(bVar, (Continuation) null, 7))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strB);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new a(((androidx.datastore.preferences.core.d) entry.getKey()).a, new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.a.a(new androidx.compose.foundation.text.c(jCurrentTimeMillis, 6));
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized String b(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public final synchronized androidx.datastore.preferences.core.d c(androidx.datastore.preferences.core.a aVar, String str) {
        for (Map.Entry entry : aVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((androidx.datastore.preferences.core.d) entry.getKey()).a;
                        str2.getClass();
                        return new androidx.datastore.preferences.core.d(str2);
                    }
                }
            }
        }
        return null;
    }

    public final synchronized void d(androidx.datastore.preferences.core.a aVar, String str) {
        try {
            androidx.datastore.preferences.core.d dVarC = c(aVar, str);
            if (dVarC == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) r.U(aVar, dVarC, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                aVar.e(dVarC);
            } else {
                aVar.g(dVarC, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean e(androidx.datastore.preferences.core.d dVar, long j) {
        Continuation continuation;
        kotlin.coroutines.g gVar;
        long jLongValue;
        com.google.firebase.datastorage.b bVar = this.a;
        bVar.getClass();
        dVar.getClass();
        continuation = null;
        androidx.room.util.e eVar = new androidx.room.util.e(bVar, dVar, continuation, 13);
        gVar = kotlin.coroutines.g.a;
        jLongValue = ((Long) b0.y(gVar, eVar)).longValue();
        synchronized (this) {
        }
        if (b(jLongValue).equals(b(j))) {
            return false;
        }
        com.google.firebase.datastorage.b bVar2 = this.a;
        Long lValueOf = Long.valueOf(j);
        bVar2.getClass();
        return true;
    }
}
