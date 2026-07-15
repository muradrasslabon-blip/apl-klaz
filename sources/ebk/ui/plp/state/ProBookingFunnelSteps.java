package ebk.ui.plp.state;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ProBookingFunnelSteps implements Parcelable {
    public final ebk.core.tracking.meridian.constants.f a;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Finished extends ProBookingFunnelSteps {
        public static final Finished b = new Finished(ebk.core.tracking.meridian.constants.f.PROBookingFormSuccess);
        public static final Parcelable.Creator<Finished> CREATOR = new q();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Finished);
        }

        public final int hashCode() {
            return 980846668;
        }

        public final String toString() {
            return "Finished";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PLP extends ProBookingFunnelSteps {
        public static final PLP b = new PLP(ebk.core.tracking.meridian.constants.f.PROProductLandingPage);
        public static final Parcelable.Creator<PLP> CREATOR = new r();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLP);
        }

        public final int hashCode() {
            return -456596006;
        }

        public final String toString() {
            return "PLP";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ProBookingNewFlow extends ProBookingFunnelSteps implements c {
        public static final Parcelable.Creator<ProBookingNewFlow> CREATOR = new s();
        public final boolean b;
        public final boolean c;
        public final ProBookingFunnelSteps d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProBookingNewFlow(boolean z, boolean z2, ProBookingFunnelSteps proBookingFunnelSteps) {
            super(ebk.core.tracking.meridian.constants.f.PROProductLandingPage);
            proBookingFunnelSteps.getClass();
            this.b = z;
            this.c = z2;
            this.d = proBookingFunnelSteps;
        }

        @Override // ebk.ui.plp.state.c
        public final ProBookingFunnelSteps a() {
            return this.d;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProBookingNewFlow)) {
                return false;
            }
            ProBookingNewFlow proBookingNewFlow = (ProBookingNewFlow) obj;
            return this.b == proBookingNewFlow.b && this.c == proBookingNewFlow.c && kotlin.jvm.internal.n.d(this.d, proBookingNewFlow.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + androidx.appcompat.app.s.e(Boolean.hashCode(this.b) * 31, 31, this.c);
        }

        public final String toString() {
            StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("ProBookingNewFlow(showBookingForm=", ", isTrialBooking=", ", previousStep=", this.b, this.c);
            sbM.append(this.d);
            sbM.append(")");
            return sbM.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b ? 1 : 0);
            parcel.writeInt(this.c ? 1 : 0);
            parcel.writeParcelable(this.d, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ProTrial extends ProBookingFunnelSteps implements c {
        public static final ProTrial b = new ProTrial(ebk.core.tracking.meridian.constants.f.PROBookingTrial);
        public static final Parcelable.Creator<ProTrial> CREATOR = new t();

        @Override // ebk.ui.plp.state.c
        public final ProBookingFunnelSteps a() {
            return PLP.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProTrial);
        }

        public final int hashCode() {
            return 635885635;
        }

        public final String toString() {
            return "ProTrial";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Step1 extends ProBookingFunnelSteps implements c {
        public static final Step1 b = new Step1(ebk.core.tracking.meridian.constants.f.PROBookingFormStep1);
        public static final Parcelable.Creator<Step1> CREATOR = new u();

        @Override // ebk.ui.plp.state.c
        public final ProBookingFunnelSteps a() {
            return PLP.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Step1);
        }

        public final int hashCode() {
            return -698111669;
        }

        public final String toString() {
            return "Step1";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Step1Upgrade extends ProBookingFunnelSteps implements c {
        public static final Step1Upgrade b = new Step1Upgrade(ebk.core.tracking.meridian.constants.f.PROUpgradeStep1);
        public static final Parcelable.Creator<Step1Upgrade> CREATOR = new v();

        @Override // ebk.ui.plp.state.c
        public final ProBookingFunnelSteps a() {
            return PLP.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Step1Upgrade);
        }

        public final int hashCode() {
            return 793087569;
        }

        public final String toString() {
            return "Step1Upgrade";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Step2 extends ProBookingFunnelSteps implements c {
        public static final Step2 b = new Step2(ebk.core.tracking.meridian.constants.f.PROBookingFormStep2);
        public static final Parcelable.Creator<Step2> CREATOR = new w();

        @Override // ebk.ui.plp.state.c
        public final ProBookingFunnelSteps a() {
            return Step1.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Step2);
        }

        public final int hashCode() {
            return -698111668;
        }

        public final String toString() {
            return "Step2";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Step3 extends ProBookingFunnelSteps implements c {
        public static final Step3 b = new Step3(ebk.core.tracking.meridian.constants.f.PROBookingFormStep3);
        public static final Parcelable.Creator<Step3> CREATOR = new x();

        @Override // ebk.ui.plp.state.c
        public final ProBookingFunnelSteps a() {
            return Step2.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Step3);
        }

        public final int hashCode() {
            return -698111667;
        }

        public final String toString() {
            return "Step3";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UpgradeFinished extends ProBookingFunnelSteps {
        public static final UpgradeFinished b = new UpgradeFinished(ebk.core.tracking.meridian.constants.f.PROUpgradeSuccess);
        public static final Parcelable.Creator<UpgradeFinished> CREATOR = new y();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof UpgradeFinished);
        }

        public final int hashCode() {
            return -627936876;
        }

        public final String toString() {
            return "UpgradeFinished";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    public ProBookingFunnelSteps(ebk.core.tracking.meridian.constants.f fVar) {
        this.a = fVar;
    }
}
