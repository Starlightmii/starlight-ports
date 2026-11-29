package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.g0;
import androidx.lifecycle.l0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ComputableLiveData<T> {
    final AtomicBoolean mComputing;
    final Executor mExecutor;
    final AtomicBoolean mInvalid;
    final Runnable mInvalidationRunnable;
    final l0 mLiveData;
    final Runnable mRefreshRunnable;

    public ComputableLiveData() {
        this(AppExecutors.getInstance().diskIO());
    }

    public abstract T compute();

    public g0 getLiveData() {
        return this.mLiveData;
    }

    public void invalidate() {
        AppExecutors.getInstance().mainThread().execute(this.mInvalidationRunnable);
    }

    public ComputableLiveData(Executor executor) {
        this.mInvalid = new AtomicBoolean(true);
        this.mComputing = new AtomicBoolean(false);
        this.mRefreshRunnable = new Runnable() { // from class: com.platform.usercenter.basic.core.mvvm.ComputableLiveData.2
            @Override // java.lang.Runnable
            public void run() {
                do {
                    boolean z10 = false;
                    if (ComputableLiveData.this.mComputing.compareAndSet(false, true)) {
                        Object objCompute = null;
                        boolean z11 = false;
                        while (ComputableLiveData.this.mInvalid.compareAndSet(true, false)) {
                            try {
                                objCompute = ComputableLiveData.this.compute();
                                z11 = true;
                            } catch (Throwable th) {
                                ComputableLiveData.this.mComputing.set(false);
                                throw th;
                            }
                        }
                        if (z11) {
                            ComputableLiveData.this.mLiveData.postValue(objCompute);
                        }
                        ComputableLiveData.this.mComputing.set(false);
                        z10 = z11;
                    }
                    if (!z10) {
                        return;
                    }
                } while (ComputableLiveData.this.mInvalid.get());
            }
        };
        this.mInvalidationRunnable = new Runnable() { // from class: com.platform.usercenter.basic.core.mvvm.ComputableLiveData.3
            @Override // java.lang.Runnable
            public void run() {
                boolean zHasActiveObservers = ComputableLiveData.this.mLiveData.hasActiveObservers();
                if (ComputableLiveData.this.mInvalid.compareAndSet(false, true) && zHasActiveObservers) {
                    ComputableLiveData computableLiveData = ComputableLiveData.this;
                    computableLiveData.mExecutor.execute(computableLiveData.mRefreshRunnable);
                }
            }
        };
        this.mExecutor = executor;
        this.mLiveData = new l0() { // from class: com.platform.usercenter.basic.core.mvvm.ComputableLiveData.1
            @Override // androidx.lifecycle.g0
            public void onActive() {
                ComputableLiveData computableLiveData = ComputableLiveData.this;
                computableLiveData.mExecutor.execute(computableLiveData.mRefreshRunnable);
            }
        };
    }
}
