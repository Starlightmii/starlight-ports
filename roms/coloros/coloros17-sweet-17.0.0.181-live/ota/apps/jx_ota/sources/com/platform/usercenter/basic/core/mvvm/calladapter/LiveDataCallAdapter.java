package com.platform.usercenter.basic.core.mvvm.calladapter;

import androidx.lifecycle.g0;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import retrofit2.c;
import retrofit2.e;
import retrofit2.f;
import retrofit2.k0;

/* JADX INFO: loaded from: classes2.dex */
public class LiveDataCallAdapter<R> implements e {
    private final Type responseType;

    public LiveDataCallAdapter(Type type) {
        this.responseType = type;
    }

    @Override // retrofit2.e
    public Type responseType() {
        return this.responseType;
    }

    @Override // retrofit2.e
    public g0 adapt(final c<R> cVar) {
        return new g0() { // from class: com.platform.usercenter.basic.core.mvvm.calladapter.LiveDataCallAdapter.1
            final AtomicBoolean started = new AtomicBoolean(false);

            @Override // androidx.lifecycle.g0
            public void onActive() {
                super.onActive();
                if (this.started.compareAndSet(false, true)) {
                    cVar.k(new f() { // from class: com.platform.usercenter.basic.core.mvvm.calladapter.LiveDataCallAdapter.1.1
                        @Override // retrofit2.f
                        public void onFailure(c<R> cVar2, Throwable th) {
                            postValue(new ApiResponse(cVar2, th));
                        }

                        @Override // retrofit2.f
                        public void onResponse(c<R> cVar2, k0<R> k0Var) {
                            postValue(new ApiResponse(cVar2, k0Var));
                        }
                    });
                }
            }
        };
    }
}
