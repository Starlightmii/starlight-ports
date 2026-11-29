package com.oplus.nearx.cloudconfig.api;

import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0015\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\u0005j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/nearx/cloudconfig/api/AreaCode;", "", "", "kotlin.jvm.PlatformType", "host", "()Ljava/lang/String;", "Lcom/oplus/nearx/cloudconfig/impl/b;", "areaHost$com_oplus_nearx_cloudconfig", "()Lcom/oplus/nearx/cloudconfig/impl/b;", AreaHostServiceKt.AREA_HOST, CommandMessage.CODE, "Ljava/lang/String;", "getCode", "CN", "EU", "SA", "SEA", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
public enum AreaCode {
    CN("cn"),
    EU("eu"),
    SA("in"),
    SEA("sg");

    private final String code;

    AreaCode(String str) {
        this.code = str;
    }

    public final com.oplus.nearx.cloudconfig.impl.b areaHost$com_oplus_nearx_cloudconfig() {
        String configUrl = host() + "/v2/checkUpdate";
        j.h(configUrl, "configUrl");
        return new com.oplus.nearx.cloudconfig.impl.b();
    }

    public final String getCode() {
        return this.code;
    }

    public final String host() {
        String strA;
        try {
            int i9 = a.$EnumSwitchMapping$0[ordinal()];
            int[] iArr = vb.a.f13450e;
            int[] iArr2 = vb.a.c;
            int[] iArr3 = vb.a.f13452g;
            int[] iArr4 = vb.a.f13449b;
            int[] iArr5 = vb.a.f13448a;
            if (i9 != 1) {
                String str = this.code;
                int[] iArr6 = vb.a.f13451f;
                strA = (str == null || str.isEmpty()) ? vb.a.a(iArr5, iArr4, iArr3, iArr2, iArr6, iArr3, iArr) : String.format(vb.a.a(iArr5, iArr4, vb.a.f13453h, iArr3, iArr2, iArr6, iArr3, iArr), str);
            } else {
                strA = vb.a.a(iArr5, iArr4, vb.a.f13454i, iArr3, iArr2, vb.a.d, iArr3, iArr);
            }
            return strA;
        } catch (Throwable unused) {
            return "";
        }
    }
}
