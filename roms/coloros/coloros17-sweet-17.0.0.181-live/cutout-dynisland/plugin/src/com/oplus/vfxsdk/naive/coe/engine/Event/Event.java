package com.oplus.vfxsdk.naive.coe.engine.Event;

/* JADX INFO: loaded from: classes2.dex */
public class Event {
    protected String m_name;
    protected EventType m_type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final EventType b;
        public static final /* synthetic */ EventType[] c;

        static {
            EventType eventType = new EventType("NONE", 0);
            b = eventType;
            c = new EventType[]{eventType, new EventType("TOUCH", 1), new EventType("UNIFORM", 2), new EventType("UPDATE_MESH", 3), new EventType("MESSAGE", 4), new EventType("SET_SURFACE", 5), new EventType("SET_VIEWPORT", 6), new EventType("SET_SCREEN_SIZE", 7)};
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public static EventType[] values() {
            return (EventType[]) c.clone();
        }
    }

    public Event(String str, int i) {
        this.m_type = EventType.b;
        this.m_type = fromOrdinal(i);
        this.m_name = str;
    }

    public static EventType fromOrdinal(int i) {
        EventType[] eventTypeArrValues = EventType.values();
        return (i < 0 || i >= eventTypeArrValues.length) ? EventType.b : eventTypeArrValues[i];
    }

    public String getName() {
        return this.m_name;
    }

    public EventType getType() {
        return this.m_type;
    }

    public void setName(String str) {
        this.m_name = str;
    }

    public void setType(EventType eventType) {
        this.m_type = eventType;
    }

    public Event() {
        this.m_type = EventType.b;
    }
}
