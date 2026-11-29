package com.platform.account.net.netrequest.converter;

import androidx.annotation.Keep;
import com.google.gson.b;
import com.google.gson.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import r7.a;
import retrofit2.i;
import retrofit2.j;
import retrofit2.n0;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CloudGsonConverterFactory extends i {
    private b gson;

    private CloudGsonConverterFactory(b bVar) {
        this.gson = bVar;
    }

    public static CloudGsonConverterFactory create() {
        return create(new c().a());
    }

    @Override // retrofit2.i
    public j requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, n0 n0Var) {
        return new CloudGsonRequestBodyConverter(this.gson, this.gson.g(new a(type)));
    }

    @Override // retrofit2.i
    public j responseBodyConverter(Type type, Annotation[] annotationArr, n0 n0Var) {
        return new CloudGsonResponseBodyConverter(this.gson, type);
    }

    public static CloudGsonConverterFactory create(b bVar) {
        return new CloudGsonConverterFactory(bVar);
    }
}
