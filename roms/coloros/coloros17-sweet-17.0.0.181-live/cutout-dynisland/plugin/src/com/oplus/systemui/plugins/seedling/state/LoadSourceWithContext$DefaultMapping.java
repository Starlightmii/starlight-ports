package com.oplus.systemui.plugins.seedling.state;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class LoadSourceWithContext$DefaultMapping {
    private final String defaultId;
    private final List<String> serviceIds;

    public LoadSourceWithContext$DefaultMapping(String defaultId, List<String> serviceIds) {
        Intrinsics.checkNotNullParameter(defaultId, "defaultId");
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        this.defaultId = defaultId;
        this.serviceIds = serviceIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadSourceWithContext$DefaultMapping copy$default(LoadSourceWithContext$DefaultMapping loadSourceWithContext$DefaultMapping, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loadSourceWithContext$DefaultMapping.defaultId;
        }
        if ((i & 2) != 0) {
            list = loadSourceWithContext$DefaultMapping.serviceIds;
        }
        return loadSourceWithContext$DefaultMapping.copy(str, list);
    }

    public final String component1() {
        return this.defaultId;
    }

    public final List<String> component2() {
        return this.serviceIds;
    }

    public final LoadSourceWithContext$DefaultMapping copy(String defaultId, List<String> serviceIds) {
        Intrinsics.checkNotNullParameter(defaultId, "defaultId");
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        return new LoadSourceWithContext$DefaultMapping(defaultId, serviceIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadSourceWithContext$DefaultMapping)) {
            return false;
        }
        LoadSourceWithContext$DefaultMapping loadSourceWithContext$DefaultMapping = (LoadSourceWithContext$DefaultMapping) obj;
        return Intrinsics.areEqual(this.defaultId, loadSourceWithContext$DefaultMapping.defaultId) && Intrinsics.areEqual(this.serviceIds, loadSourceWithContext$DefaultMapping.serviceIds);
    }

    public final String getDefaultId() {
        return this.defaultId;
    }

    public final List<String> getServiceIds() {
        return this.serviceIds;
    }

    public int hashCode() {
        return this.serviceIds.hashCode() + (this.defaultId.hashCode() * 31);
    }

    public String toString() {
        return "DefaultMapping(defaultId=" + this.defaultId + ", serviceIds=" + this.serviceIds + ")";
    }
}
