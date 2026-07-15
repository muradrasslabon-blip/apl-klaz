package com.kameleoon.configuration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public String a;
    public Integer b;
    public double c;

    public final String toString() {
        StringBuilder sb = new StringBuilder("VariationByExposition{exposition:");
        sb.append(this.c);
        sb.append(",variationKey:");
        sb.append(this.a);
        sb.append(",variationId:");
        return com.adyen.checkout.components.core.internal.data.model.i.i(sb, this.b, "}");
    }
}
