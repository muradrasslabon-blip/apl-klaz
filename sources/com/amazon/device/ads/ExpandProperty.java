package com.amazon.device.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
class ExpandProperty extends MraidProperty {
    int height;
    int width;

    public ExpandProperty(JSONObject jSONObject) {
        super("expandProperty");
        this.width = jSONObject.getInt(DtbConstants.AMZN_CREATIVE_WIDTH_KEY);
        this.height = jSONObject.getInt(DtbConstants.AMZN_CREATIVE_HEIGHT_KEY);
    }

    @Override // com.amazon.device.ads.MraidProperty
    public void formJSON(JSONObject jSONObject) {
    }
}
