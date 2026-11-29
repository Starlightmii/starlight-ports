package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class AnimatorValue {
    private final AnimLine[] animLines;
    private final float currentTime;
    private final AnimLine eventLine;
    private final int id;
    private final String name;

    public AnimatorValue(int i, String name, float f, AnimLine[] animLines, AnimLine animLine) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(animLines, "animLines");
        this.id = i;
        this.name = name;
        this.currentTime = f;
        this.animLines = animLines;
        this.eventLine = animLine;
    }

    public static /* synthetic */ AnimatorValue copy$default(AnimatorValue animatorValue, int i, String str, float f, AnimLine[] animLineArr, AnimLine animLine, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = animatorValue.id;
        }
        if ((i2 & 2) != 0) {
            str = animatorValue.name;
        }
        if ((i2 & 4) != 0) {
            f = animatorValue.currentTime;
        }
        if ((i2 & 8) != 0) {
            animLineArr = animatorValue.animLines;
        }
        if ((i2 & 16) != 0) {
            animLine = animatorValue.eventLine;
        }
        AnimLine animLine2 = animLine;
        float f2 = f;
        return animatorValue.copy(i, str, f2, animLineArr, animLine2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final float component3() {
        return this.currentTime;
    }

    public final AnimLine[] component4() {
        return this.animLines;
    }

    public final AnimLine component5() {
        return this.eventLine;
    }

    public final AnimatorValue copy(int i, String name, float f, AnimLine[] animLines, AnimLine animLine) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(animLines, "animLines");
        return new AnimatorValue(i, name, f, animLines, animLine);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatorValue)) {
            return false;
        }
        AnimatorValue animatorValue = (AnimatorValue) obj;
        return this.id == animatorValue.id && Intrinsics.areEqual(this.name, animatorValue.name) && Float.compare(this.currentTime, animatorValue.currentTime) == 0 && Intrinsics.areEqual(this.animLines, animatorValue.animLines) && Intrinsics.areEqual(this.eventLine, animatorValue.eventLine);
    }

    public final AnimLine[] getAnimLines() {
        return this.animLines;
    }

    public final float getCurrentTime() {
        return this.currentTime;
    }

    public final AnimLine getEventLine() {
        return this.eventLine;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = (Arrays.hashCode(this.animLines) + com.heytap.log.a.b(this.currentTime, AbstractC0517rj.b(Integer.hashCode(this.id) * 31, 31, this.name), 31)) * 31;
        AnimLine animLine = this.eventLine;
        return iHashCode + (animLine == null ? 0 : animLine.hashCode());
    }

    public String toString() {
        return "AnimatorValue(id=" + this.id + ", name=" + this.name + ", currentTime=" + this.currentTime + ", animLines=" + Arrays.toString(this.animLines) + ", eventLine=" + this.eventLine + ")";
    }

    public /* synthetic */ AnimatorValue(int i, String str, float f, AnimLine[] animLineArr, AnimLine animLine, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, f, animLineArr, (i2 & 16) != 0 ? null : animLine);
    }
}
