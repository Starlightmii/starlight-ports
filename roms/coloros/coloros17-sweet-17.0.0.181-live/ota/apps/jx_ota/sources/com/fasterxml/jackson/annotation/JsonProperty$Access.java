package com.fasterxml.jackson.annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class JsonProperty$Access {
    public static final JsonProperty$Access AUTO;
    public static final JsonProperty$Access READ_ONLY;
    public static final JsonProperty$Access READ_WRITE;
    public static final JsonProperty$Access WRITE_ONLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ JsonProperty$Access[] f4926a;

    static {
        JsonProperty$Access jsonProperty$Access = new JsonProperty$Access("AUTO", 0);
        AUTO = jsonProperty$Access;
        JsonProperty$Access jsonProperty$Access2 = new JsonProperty$Access("READ_ONLY", 1);
        READ_ONLY = jsonProperty$Access2;
        JsonProperty$Access jsonProperty$Access3 = new JsonProperty$Access("WRITE_ONLY", 2);
        WRITE_ONLY = jsonProperty$Access3;
        JsonProperty$Access jsonProperty$Access4 = new JsonProperty$Access("READ_WRITE", 3);
        READ_WRITE = jsonProperty$Access4;
        f4926a = new JsonProperty$Access[]{jsonProperty$Access, jsonProperty$Access2, jsonProperty$Access3, jsonProperty$Access4};
    }

    public static JsonProperty$Access valueOf(String str) {
        return (JsonProperty$Access) Enum.valueOf(JsonProperty$Access.class, str);
    }

    public static JsonProperty$Access[] values() {
        return (JsonProperty$Access[]) f4926a.clone();
    }
}
