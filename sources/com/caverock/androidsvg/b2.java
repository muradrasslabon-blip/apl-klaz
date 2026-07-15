package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b2 extends l1 {
    @Override // com.caverock.androidsvg.l1, com.caverock.androidsvg.m1
    public final void g(q1 q1Var) throws SVGParseException {
        if (q1Var instanceof a2) {
            this.i.add(q1Var);
            return;
        }
        throw new SVGParseException("Text content elements cannot contain " + q1Var + " elements.");
    }
}
