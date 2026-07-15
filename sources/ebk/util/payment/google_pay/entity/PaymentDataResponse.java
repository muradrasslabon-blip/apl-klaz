package ebk.util.payment.google_pay.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class PaymentDataResponse implements Parcelable {
    public final int a;
    public final int b;
    public final PaymentMethodData c;
    public static final a0 Companion = new a0();
    public static final Parcelable.Creator<PaymentDataResponse> CREATOR = new b0();

    public /* synthetic */ PaymentDataResponse(int i, int i2, int i3, PaymentMethodData paymentMethodData) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = new PaymentMethodData();
        } else {
            this.c = paymentMethodData;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentDataResponse)) {
            return false;
        }
        PaymentDataResponse paymentDataResponse = (PaymentDataResponse) obj;
        return this.a == paymentDataResponse.a && this.b == paymentDataResponse.b && kotlin.jvm.internal.n.d(this.c, paymentDataResponse.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.appcompat.app.s.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = androidx.camera.camera2.pipe.g1.u("PaymentDataResponse(apiVersion=", this.a, ", apiVersionMinor=", this.b, ", paymentMethodData=");
        sbU.append(this.c);
        sbU.append(")");
        return sbU.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        this.c.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    @kotlinx.serialization.g
    public static final class PaymentMethodData implements Parcelable {
        public final String a;
        public final Info b;
        public final TokenizationData c;
        public final String d;
        public static final g0 Companion = new g0();
        public static final Parcelable.Creator<PaymentMethodData> CREATOR = new h0();

        public /* synthetic */ PaymentMethodData(int i, String str, Info info, TokenizationData tokenizationData, String str2) {
            if ((i & 1) == 0) {
                this.a = "";
            } else {
                this.a = str;
            }
            if ((i & 2) == 0) {
                this.b = new Info();
            } else {
                this.b = info;
            }
            if ((i & 4) == 0) {
                this.c = new TokenizationData();
            } else {
                this.c = tokenizationData;
            }
            if ((i & 8) == 0) {
                this.d = "";
            } else {
                this.d = str2;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PaymentMethodData)) {
                return false;
            }
            PaymentMethodData paymentMethodData = (PaymentMethodData) obj;
            return kotlin.jvm.internal.n.d(this.a, paymentMethodData.a) && kotlin.jvm.internal.n.d(this.b, paymentMethodData.b) && kotlin.jvm.internal.n.d(this.c, paymentMethodData.c) && kotlin.jvm.internal.n.d(this.d, paymentMethodData.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "PaymentMethodData(description=" + this.a + ", info=" + this.b + ", tokenizationData=" + this.c + ", type=" + this.d + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            this.b.writeToParcel(parcel, i);
            this.c.writeToParcel(parcel, i);
            parcel.writeString(this.d);
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        @kotlinx.serialization.g
        public static final class AssuranceDetails implements Parcelable {
            public final boolean a;
            public final boolean b;
            public static final e0 Companion = new e0();
            public static final Parcelable.Creator<AssuranceDetails> CREATOR = new f0();

            public /* synthetic */ AssuranceDetails(int i, boolean z, boolean z2) {
                if ((i & 1) == 0) {
                    this.a = false;
                } else {
                    this.a = z;
                }
                if ((i & 2) == 0) {
                    this.b = false;
                } else {
                    this.b = z2;
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AssuranceDetails)) {
                    return false;
                }
                AssuranceDetails assuranceDetails = (AssuranceDetails) obj;
                return this.a == assuranceDetails.a && this.b == assuranceDetails.b;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
            }

            public final String toString() {
                return "AssuranceDetails(accountVerified=" + this.a + ", cardHolderAuthenticated=" + this.b + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeInt(this.a ? 1 : 0);
                parcel.writeInt(this.b ? 1 : 0);
            }

            public AssuranceDetails(boolean z, boolean z2) {
                this.a = z;
                this.b = z2;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        @kotlinx.serialization.g
        public static final class TokenizationData implements Parcelable {
            public final String a;
            public final String b;
            public static final m0 Companion = new m0();
            public static final Parcelable.Creator<TokenizationData> CREATOR = new n0();

            public /* synthetic */ TokenizationData(int i, String str, String str2) {
                if ((i & 1) == 0) {
                    this.a = "";
                } else {
                    this.a = str;
                }
                if ((i & 2) == 0) {
                    this.b = "";
                } else {
                    this.b = str2;
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TokenizationData)) {
                    return false;
                }
                TokenizationData tokenizationData = (TokenizationData) obj;
                return kotlin.jvm.internal.n.d(this.a, tokenizationData.a) && kotlin.jvm.internal.n.d(this.b, tokenizationData.b);
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.a.hashCode() * 31);
            }

            public final String toString() {
                return androidx.compose.material.c.i("TokenizationData(token=", this.a, ", type=", this.b, ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.a);
                parcel.writeString(this.b);
            }

            public TokenizationData(String str, String str2) {
                str.getClass();
                str2.getClass();
                this.a = str;
                this.b = str2;
            }

            public /* synthetic */ TokenizationData() {
                this("", "");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        @kotlinx.serialization.g
        public static final class Info implements Parcelable {
            public final String a;
            public final AssuranceDetails b;
            public final String c;
            public static final j0 Companion = new j0();
            public static final Parcelable.Creator<Info> CREATOR = new k0();

            public /* synthetic */ Info(int i, String str, AssuranceDetails assuranceDetails, String str2) {
                if ((i & 1) == 0) {
                    this.a = "";
                } else {
                    this.a = str;
                }
                if ((i & 2) == 0) {
                    this.b = new AssuranceDetails(false, false);
                } else {
                    this.b = assuranceDetails;
                }
                if ((i & 4) == 0) {
                    this.c = "";
                } else {
                    this.c = str2;
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Info)) {
                    return false;
                }
                Info info = (Info) obj;
                return kotlin.jvm.internal.n.d(this.a, info.a) && kotlin.jvm.internal.n.d(this.b, info.b) && kotlin.jvm.internal.n.d(this.c, info.c);
            }

            public final int hashCode() {
                return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Info(cardDetails=");
                sb.append(this.a);
                sb.append(", assuranceDetails=");
                sb.append(this.b);
                sb.append(", cardNetwork=");
                return androidx.camera.camera2.adapter.b0.d(this.c, ")", sb);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeString(this.a);
                this.b.writeToParcel(parcel, i);
                parcel.writeString(this.c);
            }

            public Info(String str, AssuranceDetails assuranceDetails, String str2) {
                str.getClass();
                assuranceDetails.getClass();
                str2.getClass();
                this.a = str;
                this.b = assuranceDetails;
                this.c = str2;
            }

            public /* synthetic */ Info() {
                this("", new AssuranceDetails(false, false), "");
            }
        }

        public PaymentMethodData(String str, Info info, TokenizationData tokenizationData, String str2) {
            str.getClass();
            info.getClass();
            tokenizationData.getClass();
            str2.getClass();
            this.a = str;
            this.b = info;
            this.c = tokenizationData;
            this.d = str2;
        }

        public /* synthetic */ PaymentMethodData() {
            this("", new Info(), new TokenizationData(), "");
        }
    }

    public PaymentDataResponse(int i, int i2, PaymentMethodData paymentMethodData) {
        paymentMethodData.getClass();
        this.a = i;
        this.b = i2;
        this.c = paymentMethodData;
    }
}
