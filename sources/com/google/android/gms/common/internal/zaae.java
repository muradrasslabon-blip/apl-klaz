package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.exoplayer2.metadata.icy.b;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zaae extends RemoteCreator {
    private static final zaae zaa = new zaae();

    private zaae() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View zaa(Context context, int i, int i2) throws RemoteCreator.RemoteCreatorException {
        zaae zaaeVar = zaa;
        try {
            zaac zaacVar = new zaac(1, i, i2, null);
            return (View) ObjectWrapper.unwrap(((zar) zaaeVar.getRemoteCreatorInstance(context)).zae(ObjectWrapper.wrap(context), zaacVar));
        } catch (Exception e) {
            throw new RemoteCreator.RemoteCreatorException(b.n(new StringBuilder(String.valueOf(i).length() + 42 + String.valueOf(i2).length()), i, "Could not get button with size ", i2, " and color "), e);
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof zar ? (zar) iInterfaceQueryLocalInterface : new zar(iBinder);
    }
}
