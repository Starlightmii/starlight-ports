package pantanal.app.instant;

import android.net.Uri;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class InstantCardEngineInfo {
    private final String description;
    private final Uri icon;
    private final Integer minPlatformVersion;
    private final String title;
    private int versionCode;
    private String versionName;

    public InstantCardEngineInfo(String str, String str2, Integer num, Uri uri, int i, String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.title = str;
        this.description = str2;
        this.minPlatformVersion = num;
        this.icon = uri;
        this.versionCode = i;
        this.versionName = versionName;
    }

    public static /* synthetic */ InstantCardEngineInfo copy$default(InstantCardEngineInfo instantCardEngineInfo, String str, String str2, Integer num, Uri uri, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instantCardEngineInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = instantCardEngineInfo.description;
        }
        if ((i2 & 4) != 0) {
            num = instantCardEngineInfo.minPlatformVersion;
        }
        if ((i2 & 8) != 0) {
            uri = instantCardEngineInfo.icon;
        }
        if ((i2 & 16) != 0) {
            i = instantCardEngineInfo.versionCode;
        }
        if ((i2 & 32) != 0) {
            str3 = instantCardEngineInfo.versionName;
        }
        int i3 = i;
        String str4 = str3;
        return instantCardEngineInfo.copy(str, str2, num, uri, i3, str4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.description;
    }

    public final Integer component3() {
        return this.minPlatformVersion;
    }

    public final Uri component4() {
        return this.icon;
    }

    public final int component5() {
        return this.versionCode;
    }

    public final String component6() {
        return this.versionName;
    }

    public final InstantCardEngineInfo copy(String str, String str2, Integer num, Uri uri, int i, String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return new InstantCardEngineInfo(str, str2, num, uri, i, versionName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantCardEngineInfo)) {
            return false;
        }
        InstantCardEngineInfo instantCardEngineInfo = (InstantCardEngineInfo) obj;
        return Intrinsics.areEqual(this.title, instantCardEngineInfo.title) && Intrinsics.areEqual(this.description, instantCardEngineInfo.description) && Intrinsics.areEqual(this.minPlatformVersion, instantCardEngineInfo.minPlatformVersion) && Intrinsics.areEqual(this.icon, instantCardEngineInfo.icon) && this.versionCode == instantCardEngineInfo.versionCode && Intrinsics.areEqual(this.versionName, instantCardEngineInfo.versionName);
    }

    public final String getDescription() {
        return this.description;
    }

    public final Uri getIcon() {
        return this.icon;
    }

    public final Integer getMinPlatformVersion() {
        return this.minPlatformVersion;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.minPlatformVersion;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Uri uri = this.icon;
        return this.versionName.hashCode() + a.c(this.versionCode, (iHashCode3 + (uri != null ? uri.hashCode() : 0)) * 31, 31);
    }

    public final void setVersionCode(int i) {
        this.versionCode = i;
    }

    public final void setVersionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.versionName = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.description;
        Integer num = this.minPlatformVersion;
        Uri uri = this.icon;
        int i = this.versionCode;
        String str3 = this.versionName;
        StringBuilder sbM = AbstractC0517rj.m("InstantCardEngineInfo(title=", str, ", description=", str2, ", minPlatformVersion=");
        sbM.append(num);
        sbM.append(", icon=");
        sbM.append(uri);
        sbM.append(", versionCode=");
        sbM.append(i);
        sbM.append(", versionName=");
        sbM.append(str3);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ InstantCardEngineInfo(String str, String str2, Integer num, Uri uri, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num, uri, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? "" : str3);
    }
}
