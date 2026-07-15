package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import androidx.appcompat.widget.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Binder implements android.support.customtabs.a {
    public final Handler a;
    public final /* synthetic */ CustomTabsCallback b;

    public g(CustomTabsCallback customTabsCallback) {
        this.b = customTabsCallback;
        attachInterface(this, android.support.customtabs.a.M);
        this.a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = android.support.customtabs.a.M;
        int i3 = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i == 16777215) {
            parcel2.writeNoException();
            parcel2.writeInt(1);
            return true;
        }
        Handler handler = this.a;
        CustomTabsCallback customTabsCallback = this.b;
        switch (i) {
            case 2:
                int i4 = parcel.readInt();
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new q0(this, i4, bundle, i3));
                    return true;
                }
                return true;
            case 3:
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new b(this, string, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new c(this, bundle3, 0));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String string2 = parcel.readString();
                Bundle bundle4 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new b(this, string2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int i5 = parcel.readInt();
                Uri uri = (Uri) parcel.readTypedObject(Uri.CREATOR);
                boolean z = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new d(this, i5, uri, z, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle bundleExtraCallbackWithResult = customTabsCallback == null ? null : customTabsCallback.extraCallbackWithResult(parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedObject(bundleExtraCallbackWithResult, 1);
                return true;
            case 8:
                int i6 = parcel.readInt();
                int i7 = parcel.readInt();
                Bundle bundle6 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new e(this, i6, i7, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new a(this, bundle7, 1));
                    return true;
                }
                return true;
            case 10:
                int i8 = parcel.readInt();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                int i12 = parcel.readInt();
                Bundle bundle8 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new f(this, i8, i9, i10, i11, i12, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new c(this, bundle9, 1));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                if (customTabsCallback != null) {
                    handler.post(new a(this, bundle10, 0));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
