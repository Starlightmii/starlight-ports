package com.oplus.seedling.sdk.seedling;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteViewText {
    private final String color;
    private final Float fontSize;
    private final String text;

    public RemoteViewText() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RemoteViewText copy$default(RemoteViewText remoteViewText, String str, String str2, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteViewText.text;
        }
        if ((i & 2) != 0) {
            str2 = remoteViewText.color;
        }
        if ((i & 4) != 0) {
            f = remoteViewText.fontSize;
        }
        return remoteViewText.copy(str, str2, f);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.color;
    }

    public final Float component3() {
        return this.fontSize;
    }

    public final RemoteViewText copy(String str, String str2, Float f) {
        return new RemoteViewText(str, str2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteViewText)) {
            return false;
        }
        RemoteViewText remoteViewText = (RemoteViewText) obj;
        return Intrinsics.areEqual(this.text, remoteViewText.text) && Intrinsics.areEqual(this.color, remoteViewText.color) && Intrinsics.areEqual((Object) this.fontSize, (Object) remoteViewText.fontSize);
    }

    public final String getColor() {
        return this.color;
    }

    public final Float getFontSize() {
        return this.fontSize;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.fontSize;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        String str = this.text;
        String str2 = this.color;
        Float f = this.fontSize;
        StringBuilder sbM = AbstractC0517rj.m("RemoteViewText(text=", str, ", color=", str2, ", fontSize=");
        sbM.append(f);
        sbM.append(")");
        return sbM.toString();
    }

    public RemoteViewText(String str, String str2, Float f) {
        this.text = str;
        this.color = str2;
        this.fontSize = f;
    }

    public /* synthetic */ RemoteViewText(String str, String str2, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : f);
    }
}
