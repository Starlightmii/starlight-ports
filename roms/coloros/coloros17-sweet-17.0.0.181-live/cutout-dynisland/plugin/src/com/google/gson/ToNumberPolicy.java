package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.MalformedJsonException;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.C0456pd;
import com.oplus.systemui.plugins.r8.In;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public enum ToNumberPolicy implements In {
    b { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.oplus.systemui.plugins.r8.In
        public final Number a(C0456pd c0456pd) {
            return Double.valueOf(c0456pd.K());
        }
    },
    c { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.oplus.systemui.plugins.r8.In
        public final Number a(C0456pd c0456pd) {
            return new LazilyParsedNumber(c0456pd.R());
        }
    },
    /* JADX INFO: Fake field, exist only in values array */
    EF16 { // from class: com.google.gson.ToNumberPolicy.3
        @Override // com.oplus.systemui.plugins.r8.In
        public final Number a(C0456pd c0456pd) throws IOException {
            String strR = c0456pd.R();
            try {
                try {
                    return Long.valueOf(Long.parseLong(strR));
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(strR);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!c0456pd.c) {
                            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c0456pd.F());
                        }
                    }
                    return dValueOf;
                }
            } catch (NumberFormatException e) {
                StringBuilder sbO = a.o("Cannot parse ", strR, "; at path ");
                sbO.append(c0456pd.F());
                throw new JsonParseException(sbO.toString(), e);
            }
        }
    },
    /* JADX INFO: Fake field, exist only in values array */
    EF21 { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.oplus.systemui.plugins.r8.In
        public final Number a(C0456pd c0456pd) throws IOException {
            String strR = c0456pd.R();
            try {
                return new BigDecimal(strR);
            } catch (NumberFormatException e) {
                StringBuilder sbO = a.o("Cannot parse ", strR, "; at path ");
                sbO.append(c0456pd.F());
                throw new JsonParseException(sbO.toString(), e);
            }
        }
    }
}
