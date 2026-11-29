package com.heytap.nearx.tangramconfig.device;

import android.os.Build;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.util.SystemProperty;
import dc.a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.x;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010%\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007¢\u0006\u0002\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003Jµ\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0007J\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030CJ\t\u0010D\u001a\u00020\u0003HÖ\u0001J/\u0010E\u001a\u0002HF\"\u0004\b\u0000\u0010F*\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u0002HF2\u0006\u0010I\u001a\u0002HFH\u0002¢\u0006\u0002\u0010JR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010&R\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017¨\u0006K"}, d2 = {"Lcom/heytap/nearx/tangramconfig/device/MatchConditions;", "", Fields.PROCESS_NAME_FIELD, "", Fields.REGION_CODE_FIELD, "package_name", Fields.VERSION_CODE_FIELD, "", Fields.BUILD_NUMBER_FIELD, Fields.CHANNEL_ID_FIELD, Fields.PLATFORM_BRAND_FIELD, Fields.PLATFORM_ANDROID_VERSION_FIELD, Fields.PLATFORM_OS_VERSION_FIELD, "model", Fields.ADG_FIELD, Fields.PREVIEW_FIELD, "map", "", Fields.VERSION_NAME_FIELD, "resolution_width", "resolution_height", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/util/Map;Ljava/lang/String;II)V", "getAdg", "()I", "getBuild_number", "()Ljava/lang/String;", "getChannel_id", "getMap", "()Ljava/util/Map;", "getModel", "getPackage_name", "getPlatform_android_version", "getPlatform_brand", "getPlatform_os_version", "getPreview", "getProcessName", "getRegionCode", "setRegionCode", "(Ljava/lang/String;)V", "getResolution_height", "getResolution_width", "getVersionName", "getVersion_code", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "requestConditions", "dimen", "toMap", "", "toString", "value", "T", "len", "curr", "default", "(IILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MatchConditions {
    private final int adg;
    private final String build_number;
    private final String channel_id;
    private final Map<String, String> map;
    private final String model;
    private final String package_name;
    private final int platform_android_version;
    private final String platform_brand;
    private final String platform_os_version;
    private final int preview;
    private final String processName;
    private String regionCode;
    private final int resolution_height;
    private final int resolution_width;
    private final String versionName;
    private final int version_code;

    public MatchConditions(String processName, String regionCode, String package_name, int i9, String build_number, String channel_id, String platform_brand, int i10, String platform_os_version, String model, int i11, int i12, Map<String, String> map, String versionName, int i13, int i14) {
        j.g(processName, "processName");
        j.g(regionCode, "regionCode");
        j.g(package_name, "package_name");
        j.g(build_number, "build_number");
        j.g(channel_id, "channel_id");
        j.g(platform_brand, "platform_brand");
        j.g(platform_os_version, "platform_os_version");
        j.g(model, "model");
        j.g(map, "map");
        j.g(versionName, "versionName");
        this.processName = processName;
        this.regionCode = regionCode;
        this.package_name = package_name;
        this.version_code = i9;
        this.build_number = build_number;
        this.channel_id = channel_id;
        this.platform_brand = platform_brand;
        this.platform_android_version = i10;
        this.platform_os_version = platform_os_version;
        this.model = model;
        this.adg = i11;
        this.preview = i12;
        this.map = map;
        this.versionName = versionName;
        this.resolution_width = i13;
        this.resolution_height = i14;
    }

    private final <T> T value(int i9, int i10, T t4, T t6) {
        return ((i9 >> i10) & 1) == 0 ? t4 : t6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProcessName() {
        return this.processName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAdg() {
        return this.adg;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getPreview() {
        return this.preview;
    }

    public final Map<String, String> component13() {
        return this.map;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getResolution_width() {
        return this.resolution_width;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getResolution_height() {
        return this.resolution_height;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegionCode() {
        return this.regionCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackage_name() {
        return this.package_name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVersion_code() {
        return this.version_code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBuild_number() {
        return this.build_number;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChannel_id() {
        return this.channel_id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPlatform_android_version() {
        return this.platform_android_version;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    public final MatchConditions copy(String processName, String regionCode, String package_name, int version_code, String build_number, String channel_id, String platform_brand, int platform_android_version, String platform_os_version, String model, int adg, int preview, Map<String, String> map, String versionName, int resolution_width, int resolution_height) {
        j.g(processName, "processName");
        j.g(regionCode, "regionCode");
        j.g(package_name, "package_name");
        j.g(build_number, "build_number");
        j.g(channel_id, "channel_id");
        j.g(platform_brand, "platform_brand");
        j.g(platform_os_version, "platform_os_version");
        j.g(model, "model");
        j.g(map, "map");
        j.g(versionName, "versionName");
        return new MatchConditions(processName, regionCode, package_name, version_code, build_number, channel_id, platform_brand, platform_android_version, platform_os_version, model, adg, preview, map, versionName, resolution_width, resolution_height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchConditions)) {
            return false;
        }
        MatchConditions matchConditions = (MatchConditions) other;
        return j.b(this.processName, matchConditions.processName) && j.b(this.regionCode, matchConditions.regionCode) && j.b(this.package_name, matchConditions.package_name) && this.version_code == matchConditions.version_code && j.b(this.build_number, matchConditions.build_number) && j.b(this.channel_id, matchConditions.channel_id) && j.b(this.platform_brand, matchConditions.platform_brand) && this.platform_android_version == matchConditions.platform_android_version && j.b(this.platform_os_version, matchConditions.platform_os_version) && j.b(this.model, matchConditions.model) && this.adg == matchConditions.adg && this.preview == matchConditions.preview && j.b(this.map, matchConditions.map) && j.b(this.versionName, matchConditions.versionName) && this.resolution_width == matchConditions.resolution_width && this.resolution_height == matchConditions.resolution_height;
    }

    public final int getAdg() {
        return this.adg;
    }

    public final String getBuild_number() {
        return this.build_number;
    }

    public final String getChannel_id() {
        return this.channel_id;
    }

    public final Map<String, String> getMap() {
        return this.map;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getPackage_name() {
        return this.package_name;
    }

    public final int getPlatform_android_version() {
        return this.platform_android_version;
    }

    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    public final int getPreview() {
        return this.preview;
    }

    public final String getProcessName() {
        return this.processName;
    }

    public final String getRegionCode() {
        return this.regionCode;
    }

    public final int getResolution_height() {
        return this.resolution_height;
    }

    public final int getResolution_width() {
        return this.resolution_width;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final int getVersion_code() {
        return this.version_code;
    }

    public int hashCode() {
        return Integer.hashCode(this.resolution_height) + a.a(this.resolution_width, a.b((this.map.hashCode() + a.a(this.preview, a.a(this.adg, a.b(a.b(a.a(this.platform_android_version, a.b(a.b(a.b(a.a(this.version_code, a.b(a.b(this.processName.hashCode() * 31, 31, this.regionCode), 31, this.package_name), 31), 31, this.build_number), 31, this.channel_id), 31, this.platform_brand), 31), 31, this.platform_os_version), 31, this.model), 31), 31)) * 31, 31, this.versionName), 31);
    }

    public final MatchConditions requestConditions(int dimen) {
        if (dimen <= 0) {
            return this;
        }
        return new MatchConditions(this.processName, (String) value(dimen, 9, this.regionCode, ""), (String) value(dimen, 0, this.package_name, ""), ((Number) value(dimen, 1, Integer.valueOf(this.version_code), 0)).intValue(), (String) value(dimen, 2, this.build_number, ""), (String) value(dimen, 3, this.channel_id, ""), (String) value(dimen, 4, this.platform_brand, ""), ((Number) value(dimen, 6, Integer.valueOf(this.platform_android_version), 0)).intValue(), (String) value(dimen, 5, this.platform_os_version, ""), (String) value(dimen, 7, this.model, ""), ((Number) value(dimen, 10, Integer.valueOf(this.adg), 0)).intValue(), this.preview, this.map, null, 0, 0, 57344, null);
    }

    public final void setRegionCode(String str) {
        j.g(str, "<set-?>");
        this.regionCode = str;
    }

    public final Map<String, String> toMap() {
        Map mapQ0 = x.q0(new Pair(Fields.PROCESS_NAME_FIELD, this.processName), new Pair(Fields.REGION_CODE_FIELD, this.regionCode), new Pair("package_name", this.package_name), new Pair(Fields.VERSION_CODE_FIELD, String.valueOf(this.version_code)), new Pair(Fields.BUILD_NUMBER_FIELD, this.build_number), new Pair(Fields.CHANNEL_ID_FIELD, this.channel_id), new Pair(Fields.PLATFORM_BRAND_FIELD, this.platform_brand), new Pair(Fields.PLATFORM_ANDROID_VERSION_FIELD, String.valueOf(this.platform_android_version)), new Pair(Fields.PLATFORM_OS_VERSION_FIELD, this.platform_os_version), new Pair("model", this.model), new Pair(Fields.PREVIEW_FIELD, String.valueOf(this.preview)), new Pair("adg_model", String.valueOf(this.adg)));
        Map<String, String> map = this.map;
        j.g(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapQ0);
        linkedHashMap.putAll(map);
        return linkedHashMap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MatchConditions(processName=");
        sb2.append(this.processName);
        sb2.append(", regionCode=");
        sb2.append(this.regionCode);
        sb2.append(", package_name=");
        sb2.append(this.package_name);
        sb2.append(", version_code=");
        sb2.append(this.version_code);
        sb2.append(", build_number=");
        sb2.append(this.build_number);
        sb2.append(", channel_id=");
        sb2.append(this.channel_id);
        sb2.append(", platform_brand=");
        sb2.append(this.platform_brand);
        sb2.append(", platform_android_version=");
        sb2.append(this.platform_android_version);
        sb2.append(", platform_os_version=");
        sb2.append(this.platform_os_version);
        sb2.append(", model=");
        sb2.append(this.model);
        sb2.append(", adg=");
        sb2.append(this.adg);
        sb2.append(", preview=");
        sb2.append(this.preview);
        sb2.append(", map=");
        sb2.append(this.map);
        sb2.append(", versionName=");
        sb2.append(this.versionName);
        sb2.append(", resolution_width=");
        sb2.append(this.resolution_width);
        sb2.append(", resolution_height=");
        return a.g(sb2, this.resolution_height, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    public /* synthetic */ MatchConditions(String str, String str2, String str3, int i9, String str4, String str5, String str6, int i10, String str7, String str8, int i11, int i12, Map map, String str9, int i13, int i14, int i15, f fVar) {
        String str10;
        String str11;
        String str12 = (i15 & 2) != 0 ? "CN" : str2;
        int i16 = (i15 & 8) != 0 ? 0 : i9;
        String str13 = (i15 & 16) != 0 ? "" : str4;
        String str14 = (i15 & 32) != 0 ? "" : str5;
        if ((i15 & 64) != 0) {
            String BRAND = Build.BRAND;
            j.f(BRAND, "BRAND");
            str10 = BRAND;
        } else {
            str10 = str6;
        }
        int i17 = (i15 & 128) != 0 ? Build.VERSION.SDK_INT : i10;
        if ((i15 & 512) != 0) {
            String MODEL = Build.MODEL;
            j.f(MODEL, "MODEL");
            str11 = MODEL;
        } else {
            str11 = str8;
        }
        this(str, str12, str3, i16, str13, str14, str10, i17, str7, str11, (i15 & Segment.SHARE_MINIMUM) != 0 ? 0 : i11, (i15 & 2048) != 0 ? SystemProperty.INSTANCE.getBoolean(Const.ENV_PREVIEW, false) : i12, (i15 & 4096) != 0 ? new ConcurrentHashMap() : map, (i15 & Segment.SIZE) != 0 ? "" : str9, (i15 & 16384) != 0 ? 0 : i13, (i15 & 32768) != 0 ? 0 : i14);
    }
}
