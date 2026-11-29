package com.platform.usercenter.basic.core.mvvm.calladapter;

import androidx.lifecycle.g0;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.d;
import retrofit2.e;
import retrofit2.n0;

/* JADX INFO: loaded from: classes2.dex */
public class LiveDataCallAdapterFactory extends d {
    private LiveDataCallAdapterFactory() {
    }

    public static LiveDataCallAdapterFactory create() {
        return new LiveDataCallAdapterFactory();
    }

    @Override // retrofit2.d
    public e get(Type type, Annotation[] annotationArr, n0 n0Var) {
        if (d.getRawType(type) != g0.class) {
            return null;
        }
        Type parameterUpperBound = d.getParameterUpperBound(0, (ParameterizedType) type);
        if (d.getRawType(parameterUpperBound) != ApiResponse.class) {
            throw new IllegalArgumentException("type must be a resource");
        }
        if (parameterUpperBound instanceof ParameterizedType) {
            return new LiveDataCallAdapter(d.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound));
        }
        throw new IllegalArgumentException("resource must be parameterized");
    }
}
