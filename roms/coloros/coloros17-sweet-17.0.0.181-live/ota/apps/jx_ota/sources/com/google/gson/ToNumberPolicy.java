package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public enum ToNumberPolicy implements k {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.k
        public Double readNumber(s7.b bVar) throws IOException {
            return Double.valueOf(bVar.o());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.k
        public Number readNumber(s7.b bVar) throws IOException {
            return new LazilyParsedNumber(bVar.v());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.k
        public Number readNumber(s7.b bVar) throws JsonParseException, IOException {
            String strV = bVar.v();
            try {
                try {
                    return Long.valueOf(Long.parseLong(strV));
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(strV);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!bVar.f13013b) {
                            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + bVar.j());
                        }
                    }
                    return dValueOf;
                }
            } catch (NumberFormatException e3) {
                StringBuilder sbV = androidx.view.e.v("Cannot parse ", strV, "; at path ");
                sbV.append(bVar.j());
                throw new JsonParseException(sbV.toString(), e3);
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.ToNumberPolicy, com.google.gson.k
        public BigDecimal readNumber(s7.b bVar) throws IOException {
            String strV = bVar.v();
            try {
                return new BigDecimal(strV);
            } catch (NumberFormatException e3) {
                StringBuilder sbV = androidx.view.e.v("Cannot parse ", strV, "; at path ");
                sbV.append(bVar.j());
                throw new JsonParseException(sbV.toString(), e3);
            }
        }
    };

    ToNumberPolicy(AnonymousClass1 anonymousClass1) {
    }

    @Override // com.google.gson.k
    public abstract /* synthetic */ Number readNumber(s7.b bVar) throws IOException;
}
