package com.caverock.androidsvg;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 extends o1 implements m1 {
    public List h = new ArrayList();
    public Boolean i;
    public Matrix j;
    public g0 k;
    public String l;

    @Override // com.caverock.androidsvg.m1
    public final List e() {
        return this.h;
    }

    @Override // com.caverock.androidsvg.m1
    public final void g(q1 q1Var) throws SVGParseException {
        if (q1Var instanceof y0) {
            this.h.add(q1Var);
            return;
        }
        throw new SVGParseException("Gradient elements cannot contain " + q1Var + " elements.");
    }
}
