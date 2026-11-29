package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0142e6;
import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import com.oplus.systemui.plugins.r8.InterfaceC0427oc;
import com.oplus.systemui.plugins.r8.InterfaceC0622vc;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class AnimLine {
    private final InterfaceC0232hc[] animKeys;
    private C0142e6 channelData;
    private final int index;
    private final String key;
    private final float lastTime;
    private final String name;
    private final String nodeId;
    private InterfaceC0427oc pop;
    private final UniformType type;
    private InterfaceC0622vc update;

    public AnimLine(String nodeId, String key, String name, UniformType type, int i, float f, InterfaceC0232hc[] animKeys, C0142e6 c0142e6) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(animKeys, "animKeys");
        this.nodeId = nodeId;
        this.key = key;
        this.name = name;
        this.type = type;
        this.index = i;
        this.lastTime = f;
        this.animKeys = animKeys;
        this.channelData = c0142e6;
    }

    public static /* synthetic */ AnimLine copy$default(AnimLine animLine, String str, String str2, String str3, UniformType uniformType, int i, float f, InterfaceC0232hc[] interfaceC0232hcArr, C0142e6 c0142e6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = animLine.nodeId;
        }
        if ((i2 & 2) != 0) {
            str2 = animLine.key;
        }
        if ((i2 & 4) != 0) {
            str3 = animLine.name;
        }
        if ((i2 & 8) != 0) {
            uniformType = animLine.type;
        }
        if ((i2 & 16) != 0) {
            i = animLine.index;
        }
        if ((i2 & 32) != 0) {
            f = animLine.lastTime;
        }
        if ((i2 & 64) != 0) {
            interfaceC0232hcArr = animLine.animKeys;
        }
        if ((i2 & 128) != 0) {
            c0142e6 = animLine.channelData;
        }
        InterfaceC0232hc[] interfaceC0232hcArr2 = interfaceC0232hcArr;
        C0142e6 c0142e7 = c0142e6;
        int i3 = i;
        float f2 = f;
        return animLine.copy(str, str2, str3, uniformType, i3, f2, interfaceC0232hcArr2, c0142e7);
    }

    public final String component1() {
        return this.nodeId;
    }

    public final String component2() {
        return this.key;
    }

    public final String component3() {
        return this.name;
    }

    public final UniformType component4() {
        return this.type;
    }

    public final int component5() {
        return this.index;
    }

    public final float component6() {
        return this.lastTime;
    }

    public final InterfaceC0232hc[] component7() {
        return this.animKeys;
    }

    public final C0142e6 component8() {
        return this.channelData;
    }

    public final AnimLine copy(String nodeId, String key, String name, UniformType type, int i, float f, InterfaceC0232hc[] animKeys, C0142e6 c0142e6) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(animKeys, "animKeys");
        return new AnimLine(nodeId, key, name, type, i, f, animKeys, c0142e6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimLine)) {
            return false;
        }
        AnimLine animLine = (AnimLine) obj;
        return Intrinsics.areEqual(this.nodeId, animLine.nodeId) && Intrinsics.areEqual(this.key, animLine.key) && Intrinsics.areEqual(this.name, animLine.name) && this.type == animLine.type && this.index == animLine.index && Float.compare(this.lastTime, animLine.lastTime) == 0 && Intrinsics.areEqual(this.animKeys, animLine.animKeys) && Intrinsics.areEqual(this.channelData, animLine.channelData);
    }

    public final InterfaceC0232hc[] getAnimKeys() {
        return this.animKeys;
    }

    public final C0142e6 getChannelData() {
        return this.channelData;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getKey() {
        return this.key;
    }

    public final float getLastTime() {
        return this.lastTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final InterfaceC0427oc getPop() {
        return this.pop;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final InterfaceC0622vc getUpdate() {
        return this.update;
    }

    public int hashCode() {
        int iB = (com.heytap.log.a.b(this.lastTime, com.heytap.log.a.c(this.index, (this.type.hashCode() + AbstractC0517rj.b(AbstractC0517rj.b(this.nodeId.hashCode() * 31, 31, this.key), 31, this.name)) * 31, 31), 31) + Arrays.hashCode(this.animKeys)) * 31;
        C0142e6 c0142e6 = this.channelData;
        return iB + (c0142e6 == null ? 0 : c0142e6.hashCode());
    }

    public final void setChannelData(C0142e6 c0142e6) {
        this.channelData = c0142e6;
    }

    public final void setPop(InterfaceC0427oc interfaceC0427oc) {
        this.pop = interfaceC0427oc;
    }

    public final void setUpdate(InterfaceC0622vc interfaceC0622vc) {
        this.update = interfaceC0622vc;
    }

    public String toString() {
        String str = this.nodeId;
        String str2 = this.key;
        String str3 = this.name;
        UniformType uniformType = this.type;
        int i = this.index;
        float f = this.lastTime;
        String string = Arrays.toString(this.animKeys);
        C0142e6 c0142e6 = this.channelData;
        StringBuilder sbM = AbstractC0517rj.m("AnimLine(nodeId=", str, ", key=", str2, ", name=");
        sbM.append(str3);
        sbM.append(", type=");
        sbM.append(uniformType);
        sbM.append(", index=");
        sbM.append(i);
        sbM.append(", lastTime=");
        sbM.append(f);
        sbM.append(", animKeys=");
        sbM.append(string);
        sbM.append(", channelData=");
        sbM.append(c0142e6);
        sbM.append(")");
        return sbM.toString();
    }
}
