package com.google.android.gms.wallet.button;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ButtonOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ButtonOptions> CREATOR = new zza();
    int zza;
    int zzb;
    int zzc;
    String zzd;
    boolean zze = false;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public final class Builder {
        final /* synthetic */ ButtonOptions zza;

        public /* synthetic */ Builder(ButtonOptions buttonOptions, byte[] bArr) {
            Objects.requireNonNull(buttonOptions);
            this.zza = buttonOptions;
        }

        public ButtonOptions build() {
            return this.zza;
        }

        public Builder setAllowedPaymentMethods(String str) {
            this.zza.zzd = str;
            return this;
        }

        public Builder setButtonTheme(int i) {
            this.zza.zzb = i;
            return this;
        }

        public Builder setButtonType(int i) {
            this.zza.zza = i;
            return this;
        }

        public Builder setCornerRadius(int i) {
            ButtonOptions buttonOptions = this.zza;
            buttonOptions.zzc = i;
            buttonOptions.zze = true;
            return this;
        }
    }

    public ButtonOptions(int i, int i2, int i3, String str) {
        this.zza = ((Integer) Preconditions.checkNotNull(Integer.valueOf(i))).intValue();
        this.zzb = ((Integer) Preconditions.checkNotNull(Integer.valueOf(i2))).intValue();
        this.zzc = ((Integer) Preconditions.checkNotNull(Integer.valueOf(i3))).intValue();
        this.zzd = (String) Preconditions.checkNotNull(str);
    }

    public static Builder newBuilder() {
        return new Builder(new ButtonOptions(), null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ButtonOptions) {
            ButtonOptions buttonOptions = (ButtonOptions) obj;
            if (com.google.android.gms.common.internal.Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(buttonOptions.zza)) && com.google.android.gms.common.internal.Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(buttonOptions.zzb)) && com.google.android.gms.common.internal.Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(buttonOptions.zzc)) && com.google.android.gms.common.internal.Objects.equal(this.zzd, buttonOptions.zzd)) {
                return true;
            }
        }
        return false;
    }

    public String getAllowedPaymentMethods() {
        return this.zzd;
    }

    public int getButtonTheme() {
        return this.zzb;
    }

    public int getButtonType() {
        return this.zza;
    }

    public int getCornerRadius() {
        return this.zzc;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.Objects.hashCode(Integer.valueOf(this.zza));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getButtonType());
        SafeParcelWriter.writeInt(parcel, 2, getButtonTheme());
        SafeParcelWriter.writeInt(parcel, 3, getCornerRadius());
        SafeParcelWriter.writeString(parcel, 4, getAllowedPaymentMethods(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    private ButtonOptions() {
    }
}
