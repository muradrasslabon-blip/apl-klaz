package com.kameleoon.types;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final String a;
    public final String b;
    public final Object c;

    public d(Object obj, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        Object obj2 = dVar.c;
        if (Objects.equals(this.a, dVar.a) && Objects.equals(this.b, dVar.b)) {
            Object obj3 = this.c;
            if (obj3 == obj2) {
                return true;
            }
            if (obj3 != null && obj2 != null && obj3.getClass() == obj2.getClass() && obj3.toString().equals(obj2.toString())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.b;
        if (str2 != null) {
            iHashCode ^= str2.hashCode();
        }
        Object obj = this.c;
        if (obj != null) {
            return (obj.toString().hashCode() ^ obj.getClass().hashCode()) ^ iHashCode;
        }
        return iHashCode;
    }

    public final String toString() {
        return "Variable{key:" + this.a + ",type:" + this.b + ",value:" + this.c + '}';
    }
}
