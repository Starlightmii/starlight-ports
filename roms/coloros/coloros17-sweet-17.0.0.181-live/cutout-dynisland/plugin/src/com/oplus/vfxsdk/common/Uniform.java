package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Uniform {
    private final Integer colorMode;
    private final Integer filterMode;
    private final boolean flip;
    private final int format;
    private final int height;
    private final int id;
    private final String mediaType;
    private final String name;
    private final UniformType type;
    private final Object value;
    private final float w;
    private final int width;
    private final Integer wrapMode;
    private final float x;
    private final float y;
    private final float z;

    public Uniform(int i, String name, UniformType type, Object obj, float f, float f2, float f3, float f4, int i2, int i3, int i4, boolean z, Integer num, String mediaType, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.id = i;
        this.name = name;
        this.type = type;
        this.value = obj;
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.w = f4;
        this.width = i2;
        this.height = i3;
        this.format = i4;
        this.flip = z;
        this.wrapMode = num;
        this.mediaType = mediaType;
        this.filterMode = num2;
        this.colorMode = num3;
    }

    public final int component1() {
        return this.id;
    }

    public final int component10() {
        return this.height;
    }

    public final int component11() {
        return this.format;
    }

    public final boolean component12() {
        return this.flip;
    }

    public final Integer component13() {
        return this.wrapMode;
    }

    public final String component14() {
        return this.mediaType;
    }

    public final Integer component15() {
        return this.filterMode;
    }

    public final Integer component16() {
        return this.colorMode;
    }

    public final String component2() {
        return this.name;
    }

    public final UniformType component3() {
        return this.type;
    }

    public final Object component4() {
        return this.value;
    }

    public final float component5() {
        return this.x;
    }

    public final float component6() {
        return this.y;
    }

    public final float component7() {
        return this.z;
    }

    public final float component8() {
        return this.w;
    }

    public final int component9() {
        return this.width;
    }

    public final Uniform copy(int i, String name, UniformType type, Object obj, float f, float f2, float f3, float f4, int i2, int i3, int i4, boolean z, Integer num, String mediaType, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        return new Uniform(i, name, type, obj, f, f2, f3, f4, i2, i3, i4, z, num, mediaType, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uniform)) {
            return false;
        }
        Uniform uniform = (Uniform) obj;
        return this.id == uniform.id && Intrinsics.areEqual(this.name, uniform.name) && this.type == uniform.type && Intrinsics.areEqual(this.value, uniform.value) && Float.compare(this.x, uniform.x) == 0 && Float.compare(this.y, uniform.y) == 0 && Float.compare(this.z, uniform.z) == 0 && Float.compare(this.w, uniform.w) == 0 && this.width == uniform.width && this.height == uniform.height && this.format == uniform.format && this.flip == uniform.flip && Intrinsics.areEqual(this.wrapMode, uniform.wrapMode) && Intrinsics.areEqual(this.mediaType, uniform.mediaType) && Intrinsics.areEqual(this.filterMode, uniform.filterMode) && Intrinsics.areEqual(this.colorMode, uniform.colorMode);
    }

    public final Integer getColorMode() {
        return this.colorMode;
    }

    public final Integer getFilterMode() {
        return this.filterMode;
    }

    public final boolean getFlip() {
        return this.flip;
    }

    public final int getFormat() {
        return this.format;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getName() {
        return this.name;
    }

    public final UniformType getType() {
        return this.type;
    }

    public final Object getValue() {
        return this.value;
    }

    public final float getW() {
        return this.w;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Integer getWrapMode() {
        return this.wrapMode;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    public int hashCode() {
        int iHashCode = (this.type.hashCode() + AbstractC0517rj.b(Integer.hashCode(this.id) * 31, 31, this.name)) * 31;
        Object obj = this.value;
        int iC = com.heytap.log.a.c(this.format, com.heytap.log.a.c(this.height, com.heytap.log.a.c(this.width, com.heytap.log.a.b(this.w, com.heytap.log.a.b(this.z, com.heytap.log.a.b(this.y, com.heytap.log.a.b(this.x, (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31);
        boolean z = this.flip;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iC + r2) * 31;
        Integer num = this.wrapMode;
        int iB = AbstractC0517rj.b((i + (num == null ? 0 : num.hashCode())) * 31, 31, this.mediaType);
        Integer num2 = this.filterMode;
        int iHashCode2 = (iB + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.colorMode;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        UniformType uniformType = this.type;
        Object obj = this.value;
        float f = this.x;
        float f2 = this.y;
        float f3 = this.z;
        float f4 = this.w;
        int i2 = this.width;
        int i3 = this.height;
        int i4 = this.format;
        boolean z = this.flip;
        Integer num = this.wrapMode;
        String str2 = this.mediaType;
        Integer num2 = this.filterMode;
        Integer num3 = this.colorMode;
        StringBuilder sb = new StringBuilder("Uniform(id=");
        sb.append(i);
        sb.append(", name=");
        sb.append(str);
        sb.append(", type=");
        sb.append(uniformType);
        sb.append(", value=");
        sb.append(obj);
        sb.append(", x=");
        com.heytap.log.a.w(sb, f, ", y=", f2, ", z=");
        com.heytap.log.a.w(sb, f3, ", w=", f4, ", width=");
        com.heytap.log.a.x(sb, i2, ", height=", i3, ", format=");
        sb.append(i4);
        sb.append(", flip=");
        sb.append(z);
        sb.append(", wrapMode=");
        sb.append(num);
        sb.append(", mediaType=");
        sb.append(str2);
        sb.append(", filterMode=");
        sb.append(num2);
        sb.append(", colorMode=");
        sb.append(num3);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ Uniform(int i, String str, UniformType uniformType, Object obj, float f, float f2, float f3, float f4, int i2, int i3, int i4, boolean z, Integer num, String str2, Integer num2, Integer num3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, uniformType, obj, f, f2, f3, f4, (i5 & 256) != 0 ? 100 : i2, (i5 & 512) != 0 ? 100 : i3, (i5 & 1024) != 0 ? 0 : i4, (i5 & 2048) != 0 ? true : z, (i5 & 4096) != 0 ? 10497 : num, (i5 & 8192) != 0 ? "" : str2, (i5 & 16384) != 0 ? 9729 : num2, (i5 & 32768) != 0 ? 32856 : num3);
    }
}
