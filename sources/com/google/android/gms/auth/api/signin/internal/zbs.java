package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zbs extends com.google.android.gms.internal.p000authapi.zba implements IInterface {
    public zbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void zbc(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(parcelZba, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelZba, googleSignInOptions);
        zbb(FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT, parcelZba);
    }

    public final void zbd(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(parcelZba, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelZba, googleSignInOptions);
        zbb(102, parcelZba);
    }

    public final void zbe(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelZba = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(parcelZba, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelZba, googleSignInOptions);
        zbb(FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, parcelZba);
    }
}
