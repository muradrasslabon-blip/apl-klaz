package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzqd extends AudioDeviceCallback {
    final /* synthetic */ zzqh zza;

    public /* synthetic */ zzqd(zzqh zzqhVar, byte[] bArr) {
        Objects.requireNonNull(zzqhVar);
        this.zza = zzqhVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.zza.zzi();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        String str = zzfk.zza;
        int length = audioDeviceInfoArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            zzqh zzqhVar = this.zza;
            if (Objects.equals(audioDeviceInfoArr[i], zzqhVar.zzj())) {
                zzqhVar.zzk(null);
                break;
            }
            i++;
        }
        this.zza.zzi();
    }
}
