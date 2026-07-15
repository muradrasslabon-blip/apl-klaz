package com.google.android.gms.auth.api.phone;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "IncomingCallRetrieverRequestCreator")
public final class IncomingCallRetrieverRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getCountryCode", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getPrefix", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getStartRange", id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getEndRange", id = 4)
    private final String zzd;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<IncomingCallRetrieverRequest> CREATOR = new zza();

    @SafeParcelable.Constructor
    public IncomingCallRetrieverRequest(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) String str3, @SafeParcelable.Param(id = 4) String str4) {
        i.t(str, str2, str3, str4);
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
    }

    public final String getCountryCode() {
        return this.zza;
    }

    public final String getEndRange() {
        return this.zzd;
    }

    public final String getPrefix() {
        return this.zzb;
    }

    public final String getStartRange() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getCountryCode(), false);
        SafeParcelWriter.writeString(parcel, 2, getPrefix(), false);
        SafeParcelWriter.writeString(parcel, 3, getStartRange(), false);
        SafeParcelWriter.writeString(parcel, 4, getEndRange(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private Companion() {
            throw null;
        }
    }
}
