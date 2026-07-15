package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Handler.Callback, ServiceConnection {
    public final Context a;
    public final Handler b;
    public final HashMap c = new HashMap();
    public Set d = new HashSet();

    public z0(Context context) {
        this.a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(y0 y0Var) {
        boolean z;
        ArrayDeque arrayDeque = y0Var.d;
        ComponentName componentName = y0Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (y0Var.b) {
            z = true;
        } else {
            Intent component = new Intent(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL).setComponent(componentName);
            Context context = this.a;
            boolean zBindService = context.bindService(component, this, 33);
            y0Var.b = zBindService;
            if (zBindService) {
                y0Var.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = y0Var.b;
        }
        if (!z || y0Var.c == null) {
            b(y0Var);
            return;
        }
        while (true) {
            a1 a1Var = (a1) arrayDeque.peek();
            if (a1Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    a1Var.toString();
                }
                ((w0) a1Var).a(y0Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(y0Var);
    }

    public final void b(y0 y0Var) {
        ComponentName componentName = y0Var.a;
        ArrayDeque arrayDeque = y0Var.d;
        Handler handler = this.b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = y0Var.e + 1;
        y0Var.e = i;
        if (i <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << r3) * 1000);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + y0Var.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        android.support.v4.app.c cVar = null;
        Context context = this.a;
        HashMap map = this.c;
        if (i == 0) {
            a1 a1Var = (a1) message.obj;
            Set<String> enabledListenerPackages = NotificationManagerCompat.getEnabledListenerPackages(context);
            if (!enabledListenerPackages.equals(this.d)) {
                this.d = enabledListenerPackages;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (enabledListenerPackages.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!map.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        map.put(componentName2, new y0(componentName2));
                    }
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        y0 y0Var = (y0) entry.getValue();
                        if (y0Var.b) {
                            context.unbindService(this);
                            y0Var.b = false;
                        }
                        y0Var.c = null;
                        it.remove();
                    }
                }
            }
            for (y0 y0Var2 : map.values()) {
                y0Var2.d.add(a1Var);
                a(y0Var2);
            }
        } else if (i == 1) {
            x0 x0Var = (x0) message.obj;
            ComponentName componentName3 = x0Var.a;
            IBinder iBinder = x0Var.b;
            y0 y0Var3 = (y0) map.get(componentName3);
            if (y0Var3 != null) {
                int i2 = android.support.v4.app.b.a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(android.support.v4.app.c.P);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof android.support.v4.app.c)) {
                        android.support.v4.app.a aVar = new android.support.v4.app.a();
                        aVar.a = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (android.support.v4.app.c) iInterfaceQueryLocalInterface;
                    }
                }
                y0Var3.c = cVar;
                y0Var3.e = 0;
                a(y0Var3);
                return true;
            }
        } else if (i == 2) {
            y0 y0Var4 = (y0) map.get((ComponentName) message.obj);
            if (y0Var4 != null) {
                if (y0Var4.b) {
                    context.unbindService(this);
                    y0Var4.b = false;
                }
                y0Var4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            y0 y0Var5 = (y0) map.get((ComponentName) message.obj);
            if (y0Var5 != null) {
                a(y0Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(1, new x0(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(2, componentName).sendToTarget();
    }
}
