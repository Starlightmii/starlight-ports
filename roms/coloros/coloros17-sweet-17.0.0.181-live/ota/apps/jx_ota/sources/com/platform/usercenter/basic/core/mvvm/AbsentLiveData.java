package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.g0;

/* JADX INFO: loaded from: classes2.dex */
public class AbsentLiveData<T> extends g0 {
    private AbsentLiveData(T t4) {
        postValue(t4);
    }

    public static <T> g0 create(T t4) {
        return new AbsentLiveData(t4);
    }
}
