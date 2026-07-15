package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfwe extends AsyncTask {
    private zzfwf zza;
    protected final zzfvw zzd;

    public zzfwe(zzfvw zzfvwVar) {
        this.zzd = zzfvwVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        zzfwf zzfwfVar = this.zza;
        if (zzfwfVar != null) {
            zzfwfVar.zzb(this);
        }
    }

    public final void zzb(zzfwf zzfwfVar) {
        this.zza = zzfwfVar;
    }
}
