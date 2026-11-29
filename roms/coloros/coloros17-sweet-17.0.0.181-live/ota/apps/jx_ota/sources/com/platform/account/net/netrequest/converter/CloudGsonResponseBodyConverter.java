package com.platform.account.net.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.b;
import java.io.IOException;
import java.lang.reflect.Type;
import ne.a;
import okhttp3.m0;
import retrofit2.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CloudGsonResponseBodyConverter<T> implements j {
    private static final String TAG = "CloudGsonResponseBodyConverter";
    private b gson;
    private Type type;

    public CloudGsonResponseBodyConverter(b bVar, Type type) {
        this.gson = bVar;
        this.type = type;
    }

    @Override // retrofit2.j
    public T convert(m0 m0Var) throws IOException {
        try {
            return (T) this.gson.d(m0Var.e(), this.type);
        } catch (Exception e3) {
            a.a(TAG, "convert Exception " + e3.getMessage());
            return null;
        } finally {
            m0Var.close();
        }
    }
}
