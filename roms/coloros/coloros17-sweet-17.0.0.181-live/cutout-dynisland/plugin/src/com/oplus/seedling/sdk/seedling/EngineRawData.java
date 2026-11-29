package com.oplus.seedling.sdk.seedling;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class EngineRawData {
    private final byte[] byteArray;
    private final String type;
    private final String uri;

    public EngineRawData(String uri, String type, byte[] bArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(type, "type");
        this.uri = uri;
        this.type = type;
        this.byteArray = bArr;
    }

    public static /* synthetic */ EngineRawData copy$default(EngineRawData engineRawData, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = engineRawData.uri;
        }
        if ((i & 2) != 0) {
            str2 = engineRawData.type;
        }
        if ((i & 4) != 0) {
            bArr = engineRawData.byteArray;
        }
        return engineRawData.copy(str, str2, bArr);
    }

    public final String component1() {
        return this.uri;
    }

    public final String component2() {
        return this.type;
    }

    public final byte[] component3() {
        return this.byteArray;
    }

    public final EngineRawData copy(String uri, String type, byte[] bArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(type, "type");
        return new EngineRawData(uri, type, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(EngineRawData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.seedling.sdk.seedling.EngineRawData");
        EngineRawData engineRawData = (EngineRawData) obj;
        if (!Intrinsics.areEqual(this.uri, engineRawData.uri) || !Intrinsics.areEqual(this.type, engineRawData.type)) {
            return false;
        }
        byte[] bArr = this.byteArray;
        if (bArr != null) {
            byte[] bArr2 = engineRawData.byteArray;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (engineRawData.byteArray != null) {
            return false;
        }
        return true;
    }

    public final byte[] getByteArray() {
        return this.byteArray;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iB = AbstractC0517rj.b(this.uri.hashCode() * 31, 31, this.type);
        byte[] bArr = this.byteArray;
        return iB + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        String str = this.uri;
        String str2 = this.type;
        return a.j(AbstractC0517rj.m("EngineRawData(uri=", str, ", type=", str2, ", byteArray="), Arrays.toString(this.byteArray), ")");
    }
}
