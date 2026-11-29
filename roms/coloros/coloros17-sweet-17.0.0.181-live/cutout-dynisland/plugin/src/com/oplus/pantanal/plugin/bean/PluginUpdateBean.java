package com.oplus.pantanal.plugin.bean;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PluginUpdateBean {
    private final ConfigBean builtInConfig;
    private boolean checkForceCopySwitch;
    private final String child;
    private final HashEntity hashEntity;
    private final ConfigBean localConfig;
    private final String parent;
    private final ConfigBean remoteConfig;
    private final String soFile;

    public PluginUpdateBean(HashEntity hashEntity, ConfigBean configBean, ConfigBean configBean2, String parent, String child, String soFile, boolean z, ConfigBean configBean3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(soFile, "soFile");
        this.hashEntity = hashEntity;
        this.remoteConfig = configBean;
        this.localConfig = configBean2;
        this.parent = parent;
        this.child = child;
        this.soFile = soFile;
        this.checkForceCopySwitch = z;
        this.builtInConfig = configBean3;
    }

    public static /* synthetic */ PluginUpdateBean copy$default(PluginUpdateBean pluginUpdateBean, HashEntity hashEntity, ConfigBean configBean, ConfigBean configBean2, String str, String str2, String str3, boolean z, ConfigBean configBean3, int i, Object obj) {
        if ((i & 1) != 0) {
            hashEntity = pluginUpdateBean.hashEntity;
        }
        if ((i & 2) != 0) {
            configBean = pluginUpdateBean.remoteConfig;
        }
        if ((i & 4) != 0) {
            configBean2 = pluginUpdateBean.localConfig;
        }
        if ((i & 8) != 0) {
            str = pluginUpdateBean.parent;
        }
        if ((i & 16) != 0) {
            str2 = pluginUpdateBean.child;
        }
        if ((i & 32) != 0) {
            str3 = pluginUpdateBean.soFile;
        }
        if ((i & 64) != 0) {
            z = pluginUpdateBean.checkForceCopySwitch;
        }
        if ((i & 128) != 0) {
            configBean3 = pluginUpdateBean.builtInConfig;
        }
        boolean z2 = z;
        ConfigBean configBean4 = configBean3;
        String str4 = str2;
        String str5 = str3;
        return pluginUpdateBean.copy(hashEntity, configBean, configBean2, str, str4, str5, z2, configBean4);
    }

    public final HashEntity component1() {
        return this.hashEntity;
    }

    public final ConfigBean component2() {
        return this.remoteConfig;
    }

    public final ConfigBean component3() {
        return this.localConfig;
    }

    public final String component4() {
        return this.parent;
    }

    public final String component5() {
        return this.child;
    }

    public final String component6() {
        return this.soFile;
    }

    public final boolean component7() {
        return this.checkForceCopySwitch;
    }

    public final ConfigBean component8() {
        return this.builtInConfig;
    }

    public final PluginUpdateBean copy(HashEntity hashEntity, ConfigBean configBean, ConfigBean configBean2, String parent, String child, String soFile, boolean z, ConfigBean configBean3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(soFile, "soFile");
        return new PluginUpdateBean(hashEntity, configBean, configBean2, parent, child, soFile, z, configBean3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginUpdateBean)) {
            return false;
        }
        PluginUpdateBean pluginUpdateBean = (PluginUpdateBean) obj;
        return Intrinsics.areEqual(this.hashEntity, pluginUpdateBean.hashEntity) && Intrinsics.areEqual(this.remoteConfig, pluginUpdateBean.remoteConfig) && Intrinsics.areEqual(this.localConfig, pluginUpdateBean.localConfig) && Intrinsics.areEqual(this.parent, pluginUpdateBean.parent) && Intrinsics.areEqual(this.child, pluginUpdateBean.child) && Intrinsics.areEqual(this.soFile, pluginUpdateBean.soFile) && this.checkForceCopySwitch == pluginUpdateBean.checkForceCopySwitch && Intrinsics.areEqual(this.builtInConfig, pluginUpdateBean.builtInConfig);
    }

    public final ConfigBean getBuiltInConfig() {
        return this.builtInConfig;
    }

    public final boolean getCheckForceCopySwitch() {
        return this.checkForceCopySwitch;
    }

    public final String getChild() {
        return this.child;
    }

    public final HashEntity getHashEntity() {
        return this.hashEntity;
    }

    public final ConfigBean getLocalConfig() {
        return this.localConfig;
    }

    public final String getParent() {
        return this.parent;
    }

    public final ConfigBean getRemoteConfig() {
        return this.remoteConfig;
    }

    public final String getSoFile() {
        return this.soFile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    public int hashCode() {
        HashEntity hashEntity = this.hashEntity;
        int iHashCode = (hashEntity == null ? 0 : hashEntity.hashCode()) * 31;
        ConfigBean configBean = this.remoteConfig;
        int iHashCode2 = (iHashCode + (configBean == null ? 0 : configBean.hashCode())) * 31;
        ConfigBean configBean2 = this.localConfig;
        int iB = AbstractC0517rj.b(AbstractC0517rj.b(AbstractC0517rj.b((iHashCode2 + (configBean2 == null ? 0 : configBean2.hashCode())) * 31, 31, this.parent), 31, this.child), 31, this.soFile);
        boolean z = this.checkForceCopySwitch;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iB + r3) * 31;
        ConfigBean configBean3 = this.builtInConfig;
        return i + (configBean3 != null ? configBean3.hashCode() : 0);
    }

    public final void setCheckForceCopySwitch(boolean z) {
        this.checkForceCopySwitch = z;
    }

    public String toString() {
        HashEntity hashEntity = this.hashEntity;
        ConfigBean configBean = this.remoteConfig;
        ConfigBean configBean2 = this.localConfig;
        String str = this.parent;
        String str2 = this.child;
        String str3 = this.soFile;
        boolean z = this.checkForceCopySwitch;
        ConfigBean configBean3 = this.builtInConfig;
        StringBuilder sb = new StringBuilder("PluginUpdateBean(hashEntity=");
        sb.append(hashEntity);
        sb.append(", remoteConfig=");
        sb.append(configBean);
        sb.append(", localConfig=");
        sb.append(configBean2);
        sb.append(", parent=");
        sb.append(str);
        sb.append(", child=");
        a.z(sb, str2, ", soFile=", str3, ", checkForceCopySwitch=");
        sb.append(z);
        sb.append(", builtInConfig=");
        sb.append(configBean3);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ PluginUpdateBean(HashEntity hashEntity, ConfigBean configBean, ConfigBean configBean2, String str, String str2, String str3, boolean z, ConfigBean configBean3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hashEntity, configBean, configBean2, str, str2, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : configBean3);
    }
}
