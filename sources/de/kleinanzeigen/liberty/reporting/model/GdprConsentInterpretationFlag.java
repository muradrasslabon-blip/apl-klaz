package de.kleinanzeigen.liberty.reporting.model;

import androidx.room.coroutines.f;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GdprConsentInterpretationFlag {
    public static final int $stable = 0;
    private final String consentInterpretationKey;
    private final boolean value;

    public GdprConsentInterpretationFlag(String str, boolean z) {
        str.getClass();
        this.consentInterpretationKey = str;
        this.value = z;
    }

    public static /* synthetic */ GdprConsentInterpretationFlag copy$default(GdprConsentInterpretationFlag gdprConsentInterpretationFlag, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gdprConsentInterpretationFlag.consentInterpretationKey;
        }
        if ((i & 2) != 0) {
            z = gdprConsentInterpretationFlag.value;
        }
        return gdprConsentInterpretationFlag.copy(str, z);
    }

    public final String component1() {
        return this.consentInterpretationKey;
    }

    public final boolean component2() {
        return this.value;
    }

    public final GdprConsentInterpretationFlag copy(String str, boolean z) {
        str.getClass();
        return new GdprConsentInterpretationFlag(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GdprConsentInterpretationFlag)) {
            return false;
        }
        GdprConsentInterpretationFlag gdprConsentInterpretationFlag = (GdprConsentInterpretationFlag) obj;
        return n.d(this.consentInterpretationKey, gdprConsentInterpretationFlag.consentInterpretationKey) && this.value == gdprConsentInterpretationFlag.value;
    }

    public final String getConsentInterpretationKey() {
        return this.consentInterpretationKey;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return Boolean.hashCode(this.value) + (this.consentInterpretationKey.hashCode() * 31);
    }

    public String toString() {
        return f.n("GdprConsentInterpretationFlag(consentInterpretationKey=", this.consentInterpretationKey, ", value=", this.value, ")");
    }
}
