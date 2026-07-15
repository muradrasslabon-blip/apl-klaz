package com.google.android.gms.wallet.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import com.braze.models.r;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetClientTokenRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetClientTokenRequest> CREATOR = new zzf();
    WalletCustomTheme zza;
    boolean zzb;
    int zzc;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public final class Builder {
        final /* synthetic */ GetClientTokenRequest zza;

        public /* synthetic */ Builder(GetClientTokenRequest getClientTokenRequest, byte[] bArr) {
            Objects.requireNonNull(getClientTokenRequest);
            this.zza = getClientTokenRequest;
        }

        public GetClientTokenRequest build() {
            GetClientTokenRequest getClientTokenRequest = this.zza;
            if (getClientTokenRequest.zza != null) {
                return getClientTokenRequest;
            }
            r.c("WalletCustomTheme is required");
            return null;
        }

        public Builder enableFacilitatedPayments(boolean z) {
            this.zza.zzb = z;
            return this;
        }

        public Builder setDarkLightMode(int i) {
            this.zza.zzc = i;
            return this;
        }

        public Builder setWalletCustomTheme(WalletCustomTheme walletCustomTheme) {
            this.zza.zza = walletCustomTheme;
            return this;
        }
    }

    public GetClientTokenRequest(WalletCustomTheme walletCustomTheme, boolean z, int i) {
        this.zza = walletCustomTheme;
        this.zzb = z;
        this.zzc = i;
        if (walletCustomTheme != null) {
            return;
        }
        r.c("WalletCustomTheme is required");
        throw null;
    }

    public static Builder newBuilder() {
        return new Builder(new GetClientTokenRequest(), null);
    }

    public int getDarkLightMode() {
        return this.zzc;
    }

    public boolean getEnableFacilitatedPayments() {
        return this.zzb;
    }

    public WalletCustomTheme getWalletCustomTheme() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zza, i, false);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzb);
        SafeParcelWriter.writeInt(parcel, 4, this.zzc);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public GetClientTokenRequest(WalletCustomTheme walletCustomTheme) {
        this(walletCustomTheme, false, 1);
    }

    public GetClientTokenRequest() {
        this.zzc = 1;
    }
}
