package androidx.appcompat.app;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.preference.PreferenceScreen;
import com.confiant.android.sdk.h5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Handler {
    public final /* synthetic */ int a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Looper looper, int i) {
        super(looper);
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        h5[] h5VarArr;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                androidx.localbroadcastmanager.content.b bVar = (androidx.localbroadcastmanager.content.b) this.b;
                while (true) {
                    synchronized (bVar.b) {
                        try {
                            size = bVar.d.size();
                            if (size <= 0) {
                                return;
                            }
                            h5VarArr = new h5[size];
                            bVar.d.toArray(h5VarArr);
                            bVar.d.clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        h5 h5Var = h5VarArr[i2];
                        int size2 = ((ArrayList) h5Var.c).size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            androidx.localbroadcastmanager.content.a aVar = (androidx.localbroadcastmanager.content.a) ((ArrayList) h5Var.c).get(i3);
                            if (!aVar.d) {
                                aVar.b.onReceive(bVar.a, (Intent) h5Var.b);
                            }
                        }
                    }
                }
                break;
            default:
                if (message.what != 1) {
                    return;
                }
                androidx.preference.q qVar = (androidx.preference.q) this.b;
                PreferenceScreen preferenceScreen = (PreferenceScreen) qVar.b.g;
                if (preferenceScreen != null) {
                    qVar.c.setAdapter(new androidx.preference.t(preferenceScreen));
                    preferenceScreen.j();
                    return;
                }
                return;
        }
    }
}
