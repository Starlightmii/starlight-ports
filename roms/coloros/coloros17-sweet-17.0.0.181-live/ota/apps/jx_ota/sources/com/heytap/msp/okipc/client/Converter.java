package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.Utils;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public interface Converter<F, T> {

    public static abstract class Factory {
        public static Class<?> getRawType(Type type) {
            return Utils.getRawType(type);
        }

        public Converter<?, byte[]> requestBodyConverter(String str) {
            return null;
        }

        public Converter<byte[], ?> responseBodyConverter(String str) {
            return null;
        }
    }

    T convert(F f3) throws IOException;
}
