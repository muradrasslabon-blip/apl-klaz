package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhmk {
    public static final zziam zza = zziam.zza(new byte[0]);

    public static final zziam zza(int i) {
        return zziam.zza(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final zziam zzb(int i) {
        return zziam.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
