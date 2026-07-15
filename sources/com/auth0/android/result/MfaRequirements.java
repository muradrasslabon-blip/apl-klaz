package com.auth0.android.result;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class MfaRequirements {

    @com.google.gson.annotations.b(ClientData.KEY_CHALLENGE)
    private final List<MfaFactor> challenge;

    @com.google.gson.annotations.b("enroll")
    private final List<MfaFactor> enroll;

    public MfaRequirements(List<MfaFactor> list, List<MfaFactor> list2) {
        this.enroll = list;
        this.challenge = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MfaRequirements)) {
            return false;
        }
        MfaRequirements mfaRequirements = (MfaRequirements) obj;
        return n.d(this.enroll, mfaRequirements.enroll) && n.d(this.challenge, mfaRequirements.challenge);
    }

    public final int hashCode() {
        List<MfaFactor> list = this.enroll;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<MfaFactor> list2 = this.challenge;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "MfaRequirements(enroll=" + this.enroll + ", challenge=" + this.challenge + ")";
    }
}
