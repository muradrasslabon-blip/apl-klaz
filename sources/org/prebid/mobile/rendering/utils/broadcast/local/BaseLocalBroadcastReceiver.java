package org.prebid.mobile.rendering.utils.broadcast.local;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.a;
import androidx.localbroadcastmanager.content.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseLocalBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int c = 0;
    public final long a;
    public Context b;

    public BaseLocalBroadcastReceiver(long j) {
        this.a = j;
    }

    public final void a(Context context, BroadcastReceiver broadcastReceiver) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        b bVarA = b.a(applicationContext);
        IntentFilter intentFilter = new IntentFilter("org.prebid.mobile.rendering.browser.close");
        synchronized (bVarA.b) {
            try {
                a aVar = new a(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) bVarA.b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    bVarA.b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(aVar);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList arrayList2 = (ArrayList) bVarA.c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        bVarA.c.put(action, arrayList2);
                    }
                    arrayList2.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(BroadcastReceiver broadcastReceiver) {
        Context context = this.b;
        if (context == null || broadcastReceiver == null) {
            return;
        }
        b bVarA = b.a(context);
        synchronized (bVarA.b) {
            try {
                ArrayList arrayList = (ArrayList) bVarA.b.remove(broadcastReceiver);
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        a aVar = (a) arrayList.get(size);
                        aVar.d = true;
                        for (int i = 0; i < aVar.a.countActions(); i++) {
                            String action = aVar.a.getAction(i);
                            ArrayList arrayList2 = (ArrayList) bVarA.c.get(action);
                            if (arrayList2 != null) {
                                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                    a aVar2 = (a) arrayList2.get(size2);
                                    if (aVar2.b == broadcastReceiver) {
                                        aVar2.d = true;
                                        arrayList2.remove(size2);
                                    }
                                }
                                if (arrayList2.size() <= 0) {
                                    bVarA.c.remove(action);
                                }
                            }
                        }
                    }
                }
            } finally {
            }
        }
        this.b = null;
    }
}
