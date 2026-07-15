package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zzdmt extends zzdbm {
    @Override // com.google.android.gms.internal.ads.zzdbm
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    zzdmu zzh();

    zzdmt zzb(zzfgs zzfgsVar);

    zzdmt zzc(zzfho zzfhoVar);

    zzdmt zzd(zzeqw zzeqwVar);

    zzdmt zze(zzdbp zzdbpVar);

    zzdmt zzf(zzdif zzdifVar);

    @Override // com.google.android.gms.internal.ads.zzdbm
    /* bridge */ /* synthetic */ default zzdbm zzi(zzfgs zzfgsVar) {
        zzb(zzfgsVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdbm
    /* bridge */ /* synthetic */ default zzdbm zzj(zzfho zzfhoVar) {
        zzc(zzfhoVar);
        return this;
    }
}
