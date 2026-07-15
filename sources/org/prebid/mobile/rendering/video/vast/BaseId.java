package org.prebid.mobile.rendering.video.vast;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseId extends VASTParserBase {
    public final String a;

    public BaseId(XmlPullParser xmlPullParser) {
        xmlPullParser.getAttributeValue(null, "id");
        this.a = VASTParserBase.a(xmlPullParser);
    }
}
