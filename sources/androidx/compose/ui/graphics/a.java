package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements androidx.compose.ui.graphics.colorspace.i {
    public final /* synthetic */ int a;

    @Override // androidx.compose.ui.graphics.colorspace.i
    public double c(double d) {
        switch (this.a) {
            case 25:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 26:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 27:
                float[] fArr = androidx.compose.ui.graphics.colorspace.d.a;
                return androidx.compose.ui.graphics.colorspace.d.b(androidx.compose.ui.graphics.colorspace.d.c, d);
            case 28:
                float[] fArr2 = androidx.compose.ui.graphics.colorspace.d.a;
                return androidx.compose.ui.graphics.colorspace.d.a(androidx.compose.ui.graphics.colorspace.d.c, d);
            default:
                float[] fArr3 = androidx.compose.ui.graphics.colorspace.d.a;
                return androidx.compose.ui.graphics.colorspace.d.d(androidx.compose.ui.graphics.colorspace.d.d, d);
        }
    }
}
