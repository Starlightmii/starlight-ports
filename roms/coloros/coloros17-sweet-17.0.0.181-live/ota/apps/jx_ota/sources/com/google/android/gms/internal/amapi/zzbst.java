package com.google.android.gms.internal.amapi;

import com.google.common.base.VerifyException;
import com.google.common.base.y;
import dc.a;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzbst {
    private zzbst() {
    }

    public static Set zza(Map map) {
        Set setZzc = zzc(map, "nonFatalStatusCodes");
        if (setZzc == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(zzbcb.class));
        }
        y.G(!setZzc.contains(zzbcb.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return setZzc;
    }

    public static Set zzb(Map map) {
        Set setZzc = zzc(map, "retryableStatusCodes");
        y.G(setZzc != null, "%s is required in retry policy", "retryableStatusCodes");
        y.G(true ^ setZzc.contains(zzbcb.OK), "%s must not contain OK", "retryableStatusCodes");
        return setZzc;
    }

    private static Set zzc(Map map, String str) {
        zzbcb zzbcbVarZzb;
        List listZzg = zzbmj.zzg(map, str);
        if (listZzg == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(zzbcb.class);
        for (Object obj : listZzg) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                y.G(((double) iIntValue) == d.doubleValue(), "Status code %s is not integral", obj);
                zzbcbVarZzb = zzbcf.zze(iIntValue).zzb();
                y.G(zzbcbVarZzb.zza() == d.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    throw new VerifyException(a.f("Can not convert status code ", String.valueOf(obj), " to Status.Code, because its type is ", String.valueOf(obj.getClass())));
                }
                try {
                    zzbcb zzbcbVar = zzbcb.OK;
                    zzbcbVarZzb = (zzbcb) Enum.valueOf(zzbcb.class, (String) obj);
                } catch (IllegalArgumentException e3) {
                    throw new VerifyException(a.u("Status code ", String.valueOf(obj), " is not valid"), e3);
                }
            }
            enumSetNoneOf.add(zzbcbVarZzb);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }
}
