package com.kameleoon.targeting.condition;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final com.kameleoon.utils.f a;

    public j(com.kameleoon.utils.f fVar) {
        this.a = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        com.kameleoon.utils.f fVar = ((j) obj).a;
        com.kameleoon.utils.f fVar2 = this.a;
        return fVar2 == null ? fVar == null : fVar2.equals(fVar);
    }

    public final int hashCode() {
        int i = ((-143408561) + 59) * 59;
        com.kameleoon.utils.f fVar = this.a;
        return i + (fVar == null ? 43 : fVar.hashCode());
    }

    public final String toString() {
        return "SdkInfo{sdkLanguage:ANDROID,version:'" + this.a + "'}";
    }
}
