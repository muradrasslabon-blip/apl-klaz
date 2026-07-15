package com.zeotap.collect.persistenceDB.entity;

import androidx.camera.camera2.adapter.b0;
import com.google.gson.annotations.b;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class Events {

    @b("event")
    private Map<String, ?> event;

    @b("eventUUID")
    private String eventUUID;

    @b("page")
    private Map<String, ?> page;

    @b("user")
    private Map<String, ?> user;

    @b("version")
    private String version;

    public Events(String str, Map<String, ?> map, Map<String, ?> map2, Map<String, ?> map3, String str2) {
        this.eventUUID = str;
        this.event = map;
        this.page = map2;
        this.user = map3;
        this.version = str2;
    }

    public Map<String, ?> getEvent() {
        return this.event;
    }

    public String getEventUUID() {
        return this.eventUUID;
    }

    public Map<String, ?> getPage() {
        return this.page;
    }

    public Map<String, ?> getUser() {
        return this.user;
    }

    public String getVersion() {
        return this.version;
    }

    public void setEvent(Map<String, ?> map) {
        this.event = map;
    }

    public void setEventUUID(String str) {
        this.eventUUID = str;
    }

    public void setPage(Map<String, Object> map) {
        this.page = map;
    }

    public void setUser(Map<String, ?> map) {
        this.user = map;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Events{eventUUID='");
        sb.append(this.eventUUID);
        sb.append("', event=");
        sb.append(this.event);
        sb.append(", page=");
        sb.append(this.page);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(", version='");
        return b0.d(this.version, "'}", sb);
    }
}
