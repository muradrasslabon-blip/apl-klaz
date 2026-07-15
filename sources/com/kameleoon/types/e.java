package com.kameleoon.types;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final String a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final HashMap e;

    public e(String str, String str2, Integer num, Integer num2, HashMap map) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = num2;
        this.e = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        Integer num = eVar.c;
        Integer num2 = this.c;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        Integer num3 = eVar.d;
        Integer num4 = this.d;
        if (num4 == null) {
            if (num3 != null) {
                return false;
            }
        } else if (!num4.equals(num3)) {
            return false;
        }
        String str = eVar.a;
        String str2 = this.a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = eVar.b;
        String str4 = this.b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        return this.e.equals(eVar.e);
    }

    public final int hashCode() {
        Integer num = this.c;
        int iHashCode = ((num == null ? 43 : num.hashCode()) + 59) * 59;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 43 : num2.hashCode())) * 59;
        String str = this.a;
        int iHashCode3 = (iHashCode2 + (str == null ? 43 : str.hashCode())) * 59;
        String str2 = this.b;
        return this.e.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 43)) * 59);
    }

    public final String toString() {
        return "Variation{name:" + this.a + ",key:" + this.b + ",id:" + this.c + ",experimentId:" + this.d + ",variables:" + this.e + '}';
    }
}
