package org.prebid.mobile.rendering.video.vast;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class TrackingEvents extends VASTParserBase {
    public final ArrayList a = new ArrayList();

    public TrackingEvents(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "TrackingEvents");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals("Tracking")) {
                    VASTParserBase.b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "Tracking");
                    ArrayList arrayList = this.a;
                    Tracking tracking = new Tracking();
                    tracking.a = xmlPullParser.getAttributeValue(null, "event");
                    tracking.b = VASTParserBase.a(xmlPullParser);
                    arrayList.add(tracking);
                    xmlPullParser.require(3, null, "Tracking");
                }
            }
        }
    }
}
