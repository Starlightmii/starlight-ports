package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;
import pantanal.app.seedling.SeedingEngineType;

/* JADX INFO: loaded from: classes.dex */
public final class Vk {
    public final SeedingEngineType a;

    public Vk(SeedingEngineType engineType) {
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        this.a = engineType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Vk) && this.a == ((Vk) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SeedlingConfiguration(engineType=" + this.a + ")";
    }
}
