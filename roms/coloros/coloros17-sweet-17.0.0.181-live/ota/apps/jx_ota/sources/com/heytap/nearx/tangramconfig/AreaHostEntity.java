package com.heytap.nearx.tangramconfig;

import com.heytap.nearx.tangramconfig.anotation.FieldIndex;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/AreaHostEntity;", "", AreaHostServiceKt.COUNTRY_CODE, "", "host", "area", "state", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getArea", "()Ljava/lang/String;", "getCountryCode", "getHost", "getState", "()I", "setState", "(I)V", "getTag", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AreaHostEntity {

    @FieldIndex(index = 3)
    private final String area;

    @FieldIndex(index = 2)
    private final String countryCode;

    @FieldIndex(index = 1)
    private final String host;
    private int state;

    @FieldIndex(index = 4)
    private final String tag;

    public AreaHostEntity() {
        this(null, null, null, null, 0, 31, null);
    }

    public static /* synthetic */ AreaHostEntity copy$default(AreaHostEntity areaHostEntity, String str, String str2, String str3, String str4, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = areaHostEntity.countryCode;
        }
        if ((i10 & 2) != 0) {
            str2 = areaHostEntity.host;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = areaHostEntity.area;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = areaHostEntity.tag;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            i9 = areaHostEntity.state;
        }
        return areaHostEntity.copy(str, str5, str6, str7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final AreaHostEntity copy(String countryCode, String host, String area, String tag, int state) {
        j.g(host, "host");
        j.g(area, "area");
        j.g(tag, "tag");
        return new AreaHostEntity(countryCode, host, area, tag, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AreaHostEntity)) {
            return false;
        }
        AreaHostEntity areaHostEntity = (AreaHostEntity) other;
        return j.b(this.countryCode, areaHostEntity.countryCode) && j.b(this.host, areaHostEntity.host) && j.b(this.area, areaHostEntity.area) && j.b(this.tag, areaHostEntity.tag) && this.state == areaHostEntity.state;
    }

    public final String getArea() {
        return this.area;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getState() {
        return this.state;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.countryCode;
        return Integer.hashCode(this.state) + a.b(a.b(a.b((str == null ? 0 : str.hashCode()) * 31, 31, this.host), 31, this.area), 31, this.tag);
    }

    public final void setState(int i9) {
        this.state = i9;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AreaHostEntity(countryCode=");
        sb2.append(this.countryCode);
        sb2.append(", host=");
        sb2.append(this.host);
        sb2.append(", area=");
        sb2.append(this.area);
        sb2.append(", tag=");
        sb2.append(this.tag);
        sb2.append(", state=");
        return a.g(sb2, this.state, ')');
    }

    public AreaHostEntity(String str, String host, String area, String tag, int i9) {
        j.g(host, "host");
        j.g(area, "area");
        j.g(tag, "tag");
        this.countryCode = str;
        this.host = host;
        this.area = area;
        this.tag = tag;
        this.state = i9;
    }

    public /* synthetic */ AreaHostEntity(String str, String str2, String str3, String str4, int i9, int i10, f fVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? 0 : i9);
    }

    public /* synthetic */ AreaHostEntity(String str, String str2, String str3, int i9, int i10, f fVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AreaHostEntity(String str, String host, String area, int i9) {
        this(str, host, area, "", i9);
        j.g(host, "host");
        j.g(area, "area");
    }
}
