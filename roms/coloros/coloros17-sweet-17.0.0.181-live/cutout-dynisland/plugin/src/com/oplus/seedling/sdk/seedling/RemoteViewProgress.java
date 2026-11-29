package com.oplus.seedling.sdk.seedling;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteViewProgress {
    private final String progressBackgroundColor;
    private final String progressColor;
    private final byte[] progressIcon;
    private final Integer progressPercent;

    public RemoteViewProgress() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RemoteViewProgress copy$default(RemoteViewProgress remoteViewProgress, byte[] bArr, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = remoteViewProgress.progressIcon;
        }
        if ((i & 2) != 0) {
            str = remoteViewProgress.progressBackgroundColor;
        }
        if ((i & 4) != 0) {
            str2 = remoteViewProgress.progressColor;
        }
        if ((i & 8) != 0) {
            num = remoteViewProgress.progressPercent;
        }
        return remoteViewProgress.copy(bArr, str, str2, num);
    }

    public final byte[] component1() {
        return this.progressIcon;
    }

    public final String component2() {
        return this.progressBackgroundColor;
    }

    public final String component3() {
        return this.progressColor;
    }

    public final Integer component4() {
        return this.progressPercent;
    }

    public final RemoteViewProgress copy(byte[] bArr, String str, String str2, Integer num) {
        return new RemoteViewProgress(bArr, str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(RemoteViewProgress.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.seedling.sdk.seedling.RemoteViewProgress");
        RemoteViewProgress remoteViewProgress = (RemoteViewProgress) obj;
        byte[] bArr = this.progressIcon;
        if (bArr != null) {
            byte[] bArr2 = remoteViewProgress.progressIcon;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (remoteViewProgress.progressIcon != null) {
            return false;
        }
        return Intrinsics.areEqual(this.progressBackgroundColor, remoteViewProgress.progressBackgroundColor) && Intrinsics.areEqual(this.progressColor, remoteViewProgress.progressColor) && Intrinsics.areEqual(this.progressPercent, remoteViewProgress.progressPercent);
    }

    public final String getProgressBackgroundColor() {
        return this.progressBackgroundColor;
    }

    public final String getProgressColor() {
        return this.progressColor;
    }

    public final byte[] getProgressIcon() {
        return this.progressIcon;
    }

    public final Integer getProgressPercent() {
        return this.progressPercent;
    }

    public int hashCode() {
        byte[] bArr = this.progressIcon;
        int iHashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        String str = this.progressBackgroundColor;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.progressColor;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.progressPercent;
        return iHashCode3 + (num != null ? num.intValue() : 0);
    }

    public String toString() {
        byte[] bArr = this.progressIcon;
        return "RemoteViewProgress(progressIconSize=" + (bArr != null ? Integer.valueOf(bArr.length) : null) + ", progressBackgroundColor=" + this.progressBackgroundColor + ", progressColor=" + this.progressColor + ", progressPercent=" + this.progressPercent + ")";
    }

    public RemoteViewProgress(byte[] bArr, String str, String str2, Integer num) {
        this.progressIcon = bArr;
        this.progressBackgroundColor = str;
        this.progressColor = str2;
        this.progressPercent = num;
    }

    public /* synthetic */ RemoteViewProgress(byte[] bArr, String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bArr, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num);
    }
}
