package com.heytap.nearx.track.internal;

import com.heytap.nearx.track.internal.db.ExceptionEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class RealExceptionChain {
    private List<ExceptionInterceptor> mExceptionInterceptors;

    public RealExceptionChain(List<ExceptionInterceptor> list) {
        this.mExceptionInterceptors = list;
    }

    public List<ExceptionEntity> proceed(Thread thread, Throwable th) {
        HashMap map = new HashMap();
        for (ExceptionInterceptor exceptionInterceptor : this.mExceptionInterceptors) {
            if (exceptionInterceptor.filter(thread, th)) {
                ExceptionEntity exceptionEntityObtainExceptionEntity = exceptionInterceptor.obtainExceptionEntity();
                long j2 = exceptionEntityObtainExceptionEntity.moduleId;
                if (!map.containsKey(Long.valueOf(j2))) {
                    map.put(Long.valueOf(j2), exceptionEntityObtainExceptionEntity);
                }
            }
        }
        return new ArrayList(map.values());
    }
}
