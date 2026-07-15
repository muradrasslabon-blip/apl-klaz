package com.google.android.gms.internal.ads;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzuy {
    public final zzve zza;
    public final MediaFormat zzb;
    public final zzv zzc;
    public final Surface zzd;
    public final MediaCrypto zze = null;
    public final zzux zzf;

    private zzuy(zzve zzveVar, MediaFormat mediaFormat, zzv zzvVar, Surface surface, MediaCrypto mediaCrypto, zzux zzuxVar) {
        this.zza = zzveVar;
        this.zzb = mediaFormat;
        this.zzc = zzvVar;
        this.zzd = surface;
        this.zzf = zzuxVar;
    }

    public static zzuy zza(zzve zzveVar, MediaFormat mediaFormat, zzv zzvVar, MediaCrypto mediaCrypto, zzux zzuxVar) {
        return new zzuy(zzveVar, mediaFormat, zzvVar, null, null, zzuxVar);
    }

    public static zzuy zzb(zzve zzveVar, MediaFormat mediaFormat, zzv zzvVar, Surface surface, MediaCrypto mediaCrypto) {
        return new zzuy(zzveVar, mediaFormat, zzvVar, surface, null, null);
    }
}
