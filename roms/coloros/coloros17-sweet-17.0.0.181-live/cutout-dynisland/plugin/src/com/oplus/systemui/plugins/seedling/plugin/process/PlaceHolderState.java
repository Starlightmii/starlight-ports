package com.oplus.systemui.plugins.seedling.plugin.process;

import com.heytap.log.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class PlaceHolderState {
    private final int location;
    private int notifyWidth;
    private String reason;

    public PlaceHolderState(int i, String str, int i2) {
        this.location = i;
        this.reason = str;
        this.notifyWidth = i2;
    }

    public static /* synthetic */ PlaceHolderState copy$default(PlaceHolderState placeHolderState, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = placeHolderState.location;
        }
        if ((i3 & 2) != 0) {
            str = placeHolderState.reason;
        }
        if ((i3 & 4) != 0) {
            i2 = placeHolderState.notifyWidth;
        }
        return placeHolderState.copy(i, str, i2);
    }

    public final int component1() {
        return this.location;
    }

    public final String component2() {
        return this.reason;
    }

    public final int component3() {
        return this.notifyWidth;
    }

    public final PlaceHolderState copy(int i, String str, int i2) {
        return new PlaceHolderState(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceHolderState)) {
            return false;
        }
        PlaceHolderState placeHolderState = (PlaceHolderState) obj;
        return this.location == placeHolderState.location && Intrinsics.areEqual(this.reason, placeHolderState.reason) && this.notifyWidth == placeHolderState.notifyWidth;
    }

    public final int getLocation() {
        return this.location;
    }

    public final int getNotifyWidth() {
        return this.notifyWidth;
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.location) * 31;
        String str = this.reason;
        return Integer.hashCode(this.notifyWidth) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final void setNotifyWidth(int i) {
        this.notifyWidth = i;
    }

    public final void setReason(String str) {
        this.reason = str;
    }

    public String toString() {
        int i = this.location;
        String str = this.reason;
        int i2 = this.notifyWidth;
        StringBuilder sb = new StringBuilder("PlaceHolderState(location=");
        sb.append(i);
        sb.append(", reason=");
        sb.append(str);
        sb.append(", notifyWidth=");
        return a.i(sb, i2, ")");
    }

    public /* synthetic */ PlaceHolderState(int i, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? 0 : i2);
    }
}
