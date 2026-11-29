package com.oplus.seedling.sdk.seedling;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class EngineTreeNodeData {
    private final List<EngineTreeNodeData> children;
    private final String level;
    private final Map<String, String> props;
    private final String type;

    public EngineTreeNodeData(String str, String str2, Map<String, String> props, List<EngineTreeNodeData> children) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(children, "children");
        this.type = str;
        this.level = str2;
        this.props = props;
        this.children = children;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EngineTreeNodeData copy$default(EngineTreeNodeData engineTreeNodeData, String str, String str2, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = engineTreeNodeData.type;
        }
        if ((i & 2) != 0) {
            str2 = engineTreeNodeData.level;
        }
        if ((i & 4) != 0) {
            map = engineTreeNodeData.props;
        }
        if ((i & 8) != 0) {
            list = engineTreeNodeData.children;
        }
        return engineTreeNodeData.copy(str, str2, map, list);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.level;
    }

    public final Map<String, String> component3() {
        return this.props;
    }

    public final List<EngineTreeNodeData> component4() {
        return this.children;
    }

    public final EngineTreeNodeData copy(String str, String str2, Map<String, String> props, List<EngineTreeNodeData> children) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(children, "children");
        return new EngineTreeNodeData(str, str2, props, children);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EngineTreeNodeData)) {
            return false;
        }
        EngineTreeNodeData engineTreeNodeData = (EngineTreeNodeData) obj;
        return Intrinsics.areEqual(this.type, engineTreeNodeData.type) && Intrinsics.areEqual(this.level, engineTreeNodeData.level) && Intrinsics.areEqual(this.props, engineTreeNodeData.props) && Intrinsics.areEqual(this.children, engineTreeNodeData.children);
    }

    public final List<EngineTreeNodeData> getChildren() {
        return this.children;
    }

    public final String getLevel() {
        return this.level;
    }

    public final Map<String, String> getProps() {
        return this.props;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.level;
        return this.children.hashCode() + ((this.props.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public String toString() {
        String str = this.type;
        String str2 = this.level;
        Map<String, String> map = this.props;
        List<EngineTreeNodeData> list = this.children;
        StringBuilder sbM = AbstractC0517rj.m("EngineTreeNodeData(type=", str, ", level=", str2, ", props=");
        sbM.append(map);
        sbM.append(", children=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }
}
