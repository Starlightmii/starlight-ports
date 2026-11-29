package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class StatusBarPlaceHolderData {
    private final int placeHolderLocation;
    private final int placeHolderWidth;

    public StatusBarPlaceHolderData(int i, int i2) {
        this.placeHolderWidth = i;
        this.placeHolderLocation = i2;
    }

    public static /* synthetic */ StatusBarPlaceHolderData copy$default(StatusBarPlaceHolderData statusBarPlaceHolderData, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = statusBarPlaceHolderData.placeHolderWidth;
        }
        if ((i3 & 2) != 0) {
            i2 = statusBarPlaceHolderData.placeHolderLocation;
        }
        return statusBarPlaceHolderData.copy(i, i2);
    }

    public final int component1() {
        return this.placeHolderWidth;
    }

    public final int component2() {
        return this.placeHolderLocation;
    }

    public final StatusBarPlaceHolderData copy(int i, int i2) {
        return new StatusBarPlaceHolderData(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusBarPlaceHolderData)) {
            return false;
        }
        StatusBarPlaceHolderData statusBarPlaceHolderData = (StatusBarPlaceHolderData) obj;
        return this.placeHolderWidth == statusBarPlaceHolderData.placeHolderWidth && this.placeHolderLocation == statusBarPlaceHolderData.placeHolderLocation;
    }

    public final int getPlaceHolderLocation() {
        return this.placeHolderLocation;
    }

    public final int getPlaceHolderWidth() {
        return this.placeHolderWidth;
    }

    public int hashCode() {
        return Integer.hashCode(this.placeHolderLocation) + (Integer.hashCode(this.placeHolderWidth) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("placeholder_width", this.placeHolderWidth);
        bundle.putInt("placeholder_location", this.placeHolderLocation);
        return bundle;
    }

    public String toString() {
        return "StatusBarPlaceHolderData(placeHolderWidth=" + this.placeHolderWidth + ", placeHolderLocation=" + this.placeHolderLocation + ")";
    }
}
