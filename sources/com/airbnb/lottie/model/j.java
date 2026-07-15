package com.airbnb.lottie.model;

import kotlin.time.k;
import kotlin.time.l;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements l {
    public final /* synthetic */ int a;
    public String b;
    public String c;

    public j(String str, String str2, int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = str;
                this.c = str2;
                break;
            default:
                str.getClass();
                this.b = str;
                this.c = str2;
                break;
        }
    }

    public boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (!(obj instanceof androidx.core.util.a)) {
                    return false;
                }
                androidx.core.util.a aVar = (androidx.core.util.a) obj;
                Object obj2 = aVar.a;
                String str = this.b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                Object obj3 = aVar.b;
                String str2 = this.c;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.a) {
            case 0:
                String str = this.b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // kotlin.time.l
    public kotlin.time.g toInstant() {
        throw new kotlin.time.h(this.b + " when parsing an Instant from \"" + k.n(64, this.c) + '\"');
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "Pair{" + ((Object) this.b) + " " + ((Object) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j() {
        this.a = 0;
    }
}
