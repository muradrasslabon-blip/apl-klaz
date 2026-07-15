package com.zeotap.collect.models;

import com.zeotap.collect.persistenceDB.entity.Events;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class EventsWrapper {
    private List<Events> events;

    public EventsWrapper(List<Events> list) {
        this.events = list;
    }

    public List<Events> getEvents() {
        return this.events;
    }

    public String toString() {
        return "EventsWrapper{, events=" + this.events + '}';
    }
}
