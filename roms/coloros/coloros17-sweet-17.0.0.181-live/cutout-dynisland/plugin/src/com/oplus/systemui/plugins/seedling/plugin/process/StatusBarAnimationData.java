package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class StatusBarAnimationData {
    private long[] durations;
    private final long id;
    private final boolean isLockscreen;
    private final StatusBarAnimationType type;

    public StatusBarAnimationData(long j, boolean z, StatusBarAnimationType type, long[] durations) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(durations, "durations");
        this.id = j;
        this.isLockscreen = z;
        this.type = type;
        this.durations = durations;
    }

    public static /* synthetic */ StatusBarAnimationData copy$default(StatusBarAnimationData statusBarAnimationData, long j, boolean z, StatusBarAnimationType statusBarAnimationType, long[] jArr, int i, Object obj) {
        if ((i & 1) != 0) {
            j = statusBarAnimationData.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            z = statusBarAnimationData.isLockscreen;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            statusBarAnimationType = statusBarAnimationData.type;
        }
        StatusBarAnimationType statusBarAnimationType2 = statusBarAnimationType;
        if ((i & 8) != 0) {
            jArr = statusBarAnimationData.durations;
        }
        return statusBarAnimationData.copy(j2, z2, statusBarAnimationType2, jArr);
    }

    public final long component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.isLockscreen;
    }

    public final StatusBarAnimationType component3() {
        return this.type;
    }

    public final long[] component4() {
        return this.durations;
    }

    public final StatusBarAnimationData copy(long j, boolean z, StatusBarAnimationType type, long[] durations) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(durations, "durations");
        return new StatusBarAnimationData(j, z, type, durations);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(StatusBarAnimationData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData");
        StatusBarAnimationData statusBarAnimationData = (StatusBarAnimationData) obj;
        return this.id == statusBarAnimationData.id && this.isLockscreen == statusBarAnimationData.isLockscreen && this.type == statusBarAnimationData.type && Arrays.equals(this.durations, statusBarAnimationData.durations);
    }

    public final long[] getDurations() {
        return this.durations;
    }

    public final long getId() {
        return this.id;
    }

    public final StatusBarAnimationType getType() {
        return this.type;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isLockscreen) + ((Arrays.hashCode(this.durations) + ((this.type.hashCode() + (Long.hashCode(this.id) * 31)) * 31)) * 31);
    }

    public final boolean isLockscreen() {
        return this.isLockscreen;
    }

    public final void setDurations(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<set-?>");
        this.durations = jArr;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putLong("animationId", this.id);
        bundle.putBoolean("isLockscreen", this.isLockscreen);
        bundle.putString("animationType", this.type.name());
        bundle.putLongArray("animationDurations", this.durations);
        return bundle;
    }

    public String toString() {
        return "StatusBarAnimationData(id=" + this.id + ", isLockscreen=" + this.isLockscreen + ", type=" + this.type + ", durations=" + Arrays.toString(this.durations) + ")";
    }
}
