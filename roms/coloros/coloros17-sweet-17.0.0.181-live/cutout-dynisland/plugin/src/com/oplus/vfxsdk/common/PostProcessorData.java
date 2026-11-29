package com.oplus.vfxsdk.common;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class PostProcessorData {
    private final String id;
    private final HashMap<String, Uniform> properties;

    public PostProcessorData(String id, HashMap<String, Uniform> properties) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.id = id;
        this.properties = properties;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostProcessorData copy$default(PostProcessorData postProcessorData, String str, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postProcessorData.id;
        }
        if ((i & 2) != 0) {
            map = postProcessorData.properties;
        }
        return postProcessorData.copy(str, map);
    }

    public final String component1() {
        return this.id;
    }

    public final HashMap<String, Uniform> component2() {
        return this.properties;
    }

    public final PostProcessorData copy(String id, HashMap<String, Uniform> properties) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(properties, "properties");
        return new PostProcessorData(id, properties);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostProcessorData)) {
            return false;
        }
        PostProcessorData postProcessorData = (PostProcessorData) obj;
        return Intrinsics.areEqual(this.id, postProcessorData.id) && Intrinsics.areEqual(this.properties, postProcessorData.properties);
    }

    public final String getId() {
        return this.id;
    }

    public final HashMap<String, Uniform> getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return this.properties.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "PostProcessorData(id=" + this.id + ", properties=" + this.properties + ")";
    }
}
