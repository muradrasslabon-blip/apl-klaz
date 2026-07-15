package com.google.android.exoplayer2.extractor.mp3;

import android.content.pm.ApkChecksum;
import android.media.AudioDescriptor;
import android.media.AudioProfile;
import android.os.RemoteException;
import com.google.android.exoplayer2.source.f0;
import com.google.android.gms.internal.ads.zzfkt;
import com.google.android.gms.internal.ads.zzief;
import com.google.android.gms.internal.ads.zzieg;
import com.google.android.gms.internal.measurement.zzaeg;
import com.google.android.gms.internal.measurement.zzaeh;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.shape.q;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements q {
    public final /* synthetic */ int a;

    public static /* bridge */ /* synthetic */ ApkChecksum c(Object obj) {
        return (ApkChecksum) obj;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor d(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* bridge */ /* synthetic */ AudioProfile e(Object obj) {
        return (AudioProfile) obj;
    }

    public static /* synthetic */ void g() throws RemoteException {
        throw new RemoteException();
    }

    public static /* synthetic */ void h(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static /* synthetic */ void i(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "Source subfield ");
        sb.append(i2);
        sb.append((Object) " is present but null: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void j(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj.toString()));
    }

    public static /* synthetic */ void k(int i, Object obj, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void l(RemoteException remoteException) {
        throw new RuntimeRemoteException(remoteException);
    }

    public static /* synthetic */ void m(String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str);
    }

    public static /* synthetic */ void n(Throwable th) throws zzfkt {
        throw new zzfkt(th);
    }

    public static /* synthetic */ void o() throws zzief {
        throw new zzief("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void p(String str) throws zzieg {
        throw new zzieg(str);
    }

    public static /* synthetic */ void q() throws zzaeg {
        throw new zzaeg("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void r(String str) throws zzaeh {
        throw new zzaeh(str);
    }

    @Override // com.google.android.material.shape.q
    public com.google.android.material.shape.d a(com.google.android.material.shape.d dVar) {
        int i = MaskableFrameLayout.i;
        return dVar instanceof com.google.android.material.shape.a ? new com.google.android.material.shape.c(((com.google.android.material.shape.a) dVar).a) : dVar;
    }

    public void b(Object obj) {
        ((f0) obj).b.getClass();
    }
}
