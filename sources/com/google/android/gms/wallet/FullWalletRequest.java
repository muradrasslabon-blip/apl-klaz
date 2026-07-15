package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FullWalletRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWalletRequest> CREATOR = new zzk();
    String zza;
    String zzb;
    Cart zzc;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public final class Builder {
        final /* synthetic */ FullWalletRequest zza;

        public /* synthetic */ Builder(FullWalletRequest fullWalletRequest, byte[] bArr) {
            Objects.requireNonNull(fullWalletRequest);
            this.zza = fullWalletRequest;
        }

        public FullWalletRequest build() {
            return this.zza;
        }

        public Builder setCart(Cart cart) {
            this.zza.zzc = cart;
            return this;
        }

        public Builder setGoogleTransactionId(String str) {
            this.zza.zza = str;
            return this;
        }

        public Builder setMerchantTransactionId(String str) {
            this.zza.zzb = str;
            return this;
        }
    }

    public FullWalletRequest(String str, String str2, Cart cart) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = cart;
    }

    public static Builder newBuilder() {
        return new Builder(new FullWalletRequest(), null);
    }

    public Cart getCart() {
        return this.zzc;
    }

    public String getGoogleTransactionId() {
        return this.zza;
    }

    public String getMerchantTransactionId() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzc, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public FullWalletRequest() {
    }
}
