package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.core.internal.c;
import com.braze.l1;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfxv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfxv> CREATOR = new zzfxw();
    public final int zza;
    private zzayf zzb = null;
    private byte[] zzc;

    public zzfxv(int i, byte[] bArr) {
        this.zza = i;
        this.zzc = bArr;
        zzb();
    }

    private final void zzb() {
        zzayf zzayfVar = this.zzb;
        if (zzayfVar != null || this.zzc == null) {
            if (zzayfVar == null || this.zzc != null) {
                if (zzayfVar != null && this.zzc != null) {
                    l1.a("Invalid internal representation - full");
                } else if (zzayfVar == null && this.zzc == null) {
                    l1.a("Invalid internal representation - empty");
                } else {
                    l1.a("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        byte[] bArrZzaN = this.zzc;
        if (bArrZzaN == null) {
            bArrZzaN = this.zzb.zzaN();
        }
        SafeParcelWriter.writeByteArray(parcel, 2, bArrZzaN, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final zzayf zza() {
        if (this.zzb == null) {
            try {
                this.zzb = zzayf.zzi(this.zzc, zzidb.zza());
                this.zzc = null;
            } catch (zzieg | NullPointerException e) {
                c.j(e);
                return null;
            }
        }
        zzb();
        return this.zzb;
    }
}
