package com.google.android.gms.auth.api.phone;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.gson.internal.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "IncomingCallRetrieverResponseCreator")
public final class IncomingCallRetrieverResponse extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getPhoneNumber", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getIncomingCallVerificationStatusCode", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getErrorDetails", id = 3)
    private final String zzc;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<IncomingCallRetrieverResponse> CREATOR = new zzb();

    @SafeParcelable.Constructor
    public IncomingCallRetrieverResponse(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) String str3) {
        str2.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        if (str != null && !n.d(str2, IncomingCallRetrieverStatusCodes.INSTANCE.getVerificationStatusCodeString(0))) {
            b.n("incomingCallVerificationStatusCode should be SUCCESS when phone number is set.");
            throw null;
        }
        if (str == null && n.d(str2, IncomingCallRetrieverStatusCodes.INSTANCE.getVerificationStatusCodeString(0))) {
            b.n("Phone number must not be null when verificationStatus is SUCCESS.");
            throw null;
        }
    }

    public final String getErrorDetails() {
        return this.zzc;
    }

    public final String getIncomingCallVerificationStatusCode() {
        return this.zzb;
    }

    public final String getPhoneNumber() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getPhoneNumber(), false);
        SafeParcelWriter.writeString(parcel, 2, getIncomingCallVerificationStatusCode(), false);
        SafeParcelWriter.writeString(parcel, 3, getErrorDetails(), false);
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
