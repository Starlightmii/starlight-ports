package com.oplus.systemui.plugins.seedling.state;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class LoadSourceWithContext$ChipsMapping {
    private final String chipsId;
    private final List<String> serviceIds;

    public LoadSourceWithContext$ChipsMapping(String chipsId, List<String> serviceIds) {
        Intrinsics.checkNotNullParameter(chipsId, "chipsId");
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        this.chipsId = chipsId;
        this.serviceIds = serviceIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadSourceWithContext$ChipsMapping copy$default(LoadSourceWithContext$ChipsMapping loadSourceWithContext$ChipsMapping, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loadSourceWithContext$ChipsMapping.chipsId;
        }
        if ((i & 2) != 0) {
            list = loadSourceWithContext$ChipsMapping.serviceIds;
        }
        return loadSourceWithContext$ChipsMapping.copy(str, list);
    }

    public final String component1() {
        return this.chipsId;
    }

    public final List<String> component2() {
        return this.serviceIds;
    }

    public final LoadSourceWithContext$ChipsMapping copy(String chipsId, List<String> serviceIds) {
        Intrinsics.checkNotNullParameter(chipsId, "chipsId");
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        return new LoadSourceWithContext$ChipsMapping(chipsId, serviceIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadSourceWithContext$ChipsMapping)) {
            return false;
        }
        LoadSourceWithContext$ChipsMapping loadSourceWithContext$ChipsMapping = (LoadSourceWithContext$ChipsMapping) obj;
        return Intrinsics.areEqual(this.chipsId, loadSourceWithContext$ChipsMapping.chipsId) && Intrinsics.areEqual(this.serviceIds, loadSourceWithContext$ChipsMapping.serviceIds);
    }

    public final String getChipsId() {
        return this.chipsId;
    }

    public final List<String> getServiceIds() {
        return this.serviceIds;
    }

    public int hashCode() {
        return this.serviceIds.hashCode() + (this.chipsId.hashCode() * 31);
    }

    public String toString() {
        return "ChipsMapping(chipsId=" + this.chipsId + ", serviceIds=" + this.serviceIds + ")";
    }
}
