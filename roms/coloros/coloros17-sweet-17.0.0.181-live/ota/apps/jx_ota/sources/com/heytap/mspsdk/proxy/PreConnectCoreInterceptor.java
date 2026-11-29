package com.heytap.mspsdk.proxy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import androidx.appcompat.app.l0;
import com.heytap.msp.IMspCoreBinder;
import com.heytap.msp.IResult;
import com.heytap.mspsdk.common.ActivityLifeCallBack;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.core.SdkRunTime;
import com.heytap.mspsdk.event.EventListener;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.executor.ThreadExecutor;
import com.heytap.mspsdk.interceptor.Chain;
import com.heytap.mspsdk.interceptor.Interceptor;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.client.BaseActivityClient;
import com.opos.process.bridge.client.BaseProviderClient;
import com.opos.process.bridge.client.BaseServiceClient;
import com.opos.process.bridge.provider.BridgeExecuteException;
import dc.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class PreConnectCoreInterceptor implements Interceptor<InvokeRequest, Object> {
    private static final String TAG = "PreConnectCoreInterceptor";
    private final ApiProxy apiProxy;

    public PreConnectCoreInterceptor(ApiProxy apiProxy) {
        this.apiProxy = apiProxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> Bundle assembleTargetBundle(T t4, EventListener eventListener) {
        eventListener.onAssembleTargetBundleStart();
        Bundle bundle = new Bundle();
        if (t4 instanceof BaseProviderClient) {
            try {
                String authority = ((BaseProviderClient) t4).getAuthority();
                bundle.putString("target_authority", authority);
                MspLog.iIgnore(TAG, "target_authority, " + authority);
            } catch (BridgeExecuteException e3) {
                e3.printStackTrace();
                MspLog.e(TAG, e3);
            }
        } else if (t4 instanceof BaseServiceClient) {
            try {
                Intent serviceIntent = ((BaseServiceClient) t4).getServiceIntent();
                bundle.putParcelable("target_service_intent", serviceIntent);
                MspLog.iIgnore(TAG, "target_service_intent, " + serviceIntent.toUri(0));
            } catch (BridgeExecuteException e10) {
                e10.printStackTrace();
                MspLog.e(TAG, e10);
            }
        }
        eventListener.onAssembleTargetBundleEnd();
        return bundle;
    }

    private ResultReceiver getResultReceiver(final InvokeRequest invokeRequest) {
        return receiverForSending(new ResultReceiver(null) { // from class: com.heytap.mspsdk.proxy.PreConnectCoreInterceptor.2
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i9, Bundle bundle) {
                super.onReceiveResult(i9, bundle);
                invokeRequest.putTimeRecorder("startActBack");
                MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "MspResultReceiver onReceiveResult " + i9 + ", thread name " + Thread.currentThread().getName());
                if (i9 == 1000) {
                    synchronized (PreConnectCoreInterceptor.this.apiProxy.lock()) {
                        try {
                            IMspCoreBinder iMspCoreBinderAsInterface = IMspCoreBinder.Stub.asInterface(bundle.getBinder(Constants.KEY_MSP_CORE_BINDER));
                            if (iMspCoreBinderAsInterface != null) {
                                MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "MspResultReceiver onReceiveResult takes core binder");
                                SdkRunTime.getInstance().setCoreBinderIfAbsent(iMspCoreBinderAsInterface);
                            }
                            Collection<CountDownLatch> collectionValues = PreConnectCoreInterceptor.this.apiProxy.countDownLatchMap().values();
                            MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "MspResultReceiver onReceiveResult latches size " + collectionValues.size());
                            if (!collectionValues.isEmpty() && collectionValues.size() > 0) {
                                Iterator<CountDownLatch> it = collectionValues.iterator();
                                while (it.hasNext()) {
                                    it.next().countDown();
                                    MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "MspResultReceiver onReceiveResult latches countDown()");
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                invokeRequest.putTimeRecorder("startActBackEnd");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCoreActivity$0(InvokeRequest invokeRequest) {
        try {
            invokeRequest.putTimeRecorder("startActReal");
            startCoreActivityForResult(invokeRequest);
        } catch (Exception e3) {
            invokeRequest.putTimeRecorder("startActivityEpt");
            e3.printStackTrace();
            MspLog.e(TAG, e3);
            Collection<CountDownLatch> collectionValues = this.apiProxy.countDownLatchMap().values();
            if (!collectionValues.isEmpty()) {
                for (CountDownLatch countDownLatch : collectionValues) {
                    if (countDownLatch.getCount() > 0) {
                        countDownLatch.countDown();
                    }
                }
            }
            MspLog.iIgnore(TAG, "start Activity error latch countDown()");
        }
    }

    private ResultReceiver receiverForSending(ResultReceiver resultReceiver) {
        Parcel parcelObtain = Parcel.obtain();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return resultReceiver2;
    }

    private void startCoreActivity(InvokeRequest invokeRequest) throws InterruptedException {
        invokeRequest.listener.onCoreActivityStart();
        boolean z10 = true;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.apiProxy.lock()) {
            try {
                if (this.apiProxy.countDownLatchMap().values().size() > 0) {
                    z10 = false;
                }
                this.apiProxy.countDownLatchMap().put(Long.valueOf(Thread.currentThread().getId()), countDownLatch);
                if (z10) {
                    ThreadExecutor.getInstance().execute(new l0(16, this, invokeRequest));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MspLog.iIgnore(TAG, "InnerInvocationHandler method [" + invokeRequest.method + "], await connect begin");
        invokeRequest.putTimeRecorder("startActivityWait");
        countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        invokeRequest.putTimeRecorder("startActivityWaitEnd");
        this.apiProxy.countDownLatchMap().clear();
        MspLog.iIgnore(TAG, "InnerInvocationHandler method [" + invokeRequest.method + "], await connect end, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    private void startCoreActivityForResult(InvokeRequest invokeRequest) {
        Object obj = invokeRequest.target;
        Intent intent = new Intent(Constants.APP_MSP_CORE_ACTIVITY_ACTION);
        intent.setPackage("com.heytap.htms");
        intent.putExtra(Constants.KEY_MSP_RESULT_RECEIVER, getResultReceiver(invokeRequest));
        long jNanoTime = System.nanoTime();
        StringBuilder sbK = a.k("startTargetCp startTargetCPTime = ", jNanoTime, "   TimeMills = ");
        sbK.append(System.currentTimeMillis());
        MspLog.d(TAG, sbK.toString());
        if (invokeRequest.getBundle().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE) != null) {
            invokeRequest.getBundle().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE).putLong(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
        }
        intent.putExtra(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
        if (obj instanceof BaseProviderClient) {
            try {
                String authority = ((BaseProviderClient) obj).getAuthority();
                intent.putExtra("target_authority", authority);
                MspLog.iIgnore(TAG, "target_authority, " + authority);
            } catch (BridgeExecuteException e3) {
                e3.printStackTrace();
                MspLog.e(TAG, e3);
            }
        } else if (obj instanceof BaseServiceClient) {
            try {
                Intent serviceIntent = ((BaseServiceClient) obj).getServiceIntent();
                intent.putExtra("target_service_intent", serviceIntent);
                MspLog.iIgnore(TAG, "target_service_intent, " + serviceIntent.toUri(0));
            } catch (BridgeExecuteException e10) {
                e10.printStackTrace();
                MspLog.e(TAG, e10);
            }
        }
        Activity activity = ActivityLifeCallBack.getInstance().getActivity();
        if (activity == null) {
            intent.addFlags(276824064);
            SdkRunTime.getInstance().getContext().startActivity(intent);
        } else {
            if (!(obj instanceof BaseActivityClient)) {
                intent.addFlags(276824064);
            }
            activity.startActivity(intent);
        }
    }

    private void startCoreAndStartTargetCP(InvokeRequest invokeRequest) {
        invokeRequest.putTimeRecorder("startCore");
        invokeRequest.listener.onCheckCoreBinderStart();
        boolean zIsIpcEnabledAndGet = SdkRunTime.getInstance().isIpcEnabledAndGet(null);
        invokeRequest.putTimeRecorder("checkBinderEnd");
        invokeRequest.listener.onCheckCoreBinderEnd();
        if (zIsIpcEnabledAndGet) {
            Bundle bundleAssembleTargetBundle = assembleTargetBundle(invokeRequest.target, invokeRequest.listener);
            try {
                invokeRequest.putTimeRecorder("startTarget");
                startTargetCp(invokeRequest, bundleAssembleTargetBundle);
                invokeRequest.putTimeRecorder("startTargetEnd");
                return;
            } catch (RemoteException | InterruptedException e3) {
                invokeRequest.putTimeRecorder("startTargetEx");
                MspLog.e(TAG, e3);
                return;
            }
        }
        MspLog.iIgnore(TAG, "InnerInvocationHandler method [" + invokeRequest.method + "], IPC disabled");
        try {
            invokeRequest.listener.onCoreActivityStart();
            invokeRequest.putTimeRecorder("startActivity");
            startCoreActivity(invokeRequest);
            invokeRequest.putTimeRecorder("startActivityEnd");
            invokeRequest.listener.onCoreActivityResult();
        } catch (InterruptedException e10) {
            MspLog.e(e10);
        }
    }

    @Override // com.heytap.mspsdk.interceptor.Interceptor
    public Object intercept(Chain<InvokeRequest, Object> chain) throws Exception {
        InvokeRequest invokeRequestRequest = chain.request();
        invokeRequestRequest.putTimeRecorder("PreConnect");
        Object obj = invokeRequestRequest.target;
        if (obj instanceof BaseActivityClient) {
            invokeRequestRequest.putTimeRecorder("PreActivityStart");
            return chain.proceed(invokeRequestRequest);
        }
        if (obj instanceof BaseProviderClient) {
            try {
                invokeRequestRequest.putTimeRecorder("PreProviderStart");
                return chain.proceed(invokeRequestRequest);
            } catch (Exception e3) {
                if (e3 instanceof MspProxyException) {
                    Exception exc = (Exception) e3.getCause();
                    if (exc instanceof BridgeExecuteException) {
                        BridgeExecuteException bridgeExecuteException = (BridgeExecuteException) exc;
                        if (bridgeExecuteException.getCode() == 101001 || bridgeExecuteException.getCode() == 101010) {
                            startCoreAndStartTargetCP(invokeRequestRequest);
                            invokeRequestRequest.putTimeRecorder("PreProviderRetry");
                            return chain.proceed(invokeRequestRequest);
                        }
                    }
                }
                throw e3;
            }
        }
        if (!(obj instanceof BaseServiceClient)) {
            return chain.proceed(invokeRequestRequest);
        }
        invokeRequestRequest.putTimeRecorder("BindServiceStart");
        try {
            return chain.proceed(invokeRequestRequest);
        } catch (Exception e10) {
            if (e10 instanceof MspProxyException) {
                Exception exc2 = (Exception) e10.getCause();
                if (exc2 instanceof BridgeExecuteException) {
                    BridgeExecuteException bridgeExecuteException2 = (BridgeExecuteException) exc2;
                    MspLog.e(TAG, "bind service code: " + bridgeExecuteException2.getCode());
                    if (bridgeExecuteException2.getCode() == 101004 || bridgeExecuteException2.getCode() == 101005) {
                        startCoreAndStartTargetCP(invokeRequestRequest);
                        return chain.proceed(invokeRequestRequest);
                    }
                }
            }
            throw e10;
        }
    }

    public void startTargetCp(final InvokeRequest invokeRequest, Bundle bundle) throws InterruptedException, RemoteException {
        invokeRequest.listener.onCheckTargetCpStart();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.apiProxy.lock()) {
            try {
                if (this.apiProxy.countDownLatchMap().values().size() <= 0) {
                    IMspCoreBinder coreBinder = SdkRunTime.getInstance().getCoreBinder();
                    long jNanoTime = System.nanoTime();
                    MspLog.d(TAG, "startTargetCp startTargetCPTime = " + jNanoTime + "   TimeMills = " + System.currentTimeMillis());
                    if (invokeRequest.getBundle().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE) != null) {
                        invokeRequest.getBundle().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE).putLong(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
                    }
                    bundle.putLong(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
                    coreBinder.call("start_target_cp", bundle, new IResult.Stub() { // from class: com.heytap.mspsdk.proxy.PreConnectCoreInterceptor.1
                        @Override // com.heytap.msp.IResult
                        public void onResult(int i9) throws RemoteException {
                            invokeRequest.putTimeRecorder("startTargetBack");
                            if (countDownLatch.getCount() > 0) {
                                countDownLatch.countDown();
                                MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "onResult latch countDown()");
                            }
                            Collection<CountDownLatch> collectionValues = PreConnectCoreInterceptor.this.apiProxy.countDownLatchMap().values();
                            MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "onResult latches size " + collectionValues.size());
                            if (collectionValues.isEmpty() || collectionValues.size() <= 0) {
                                return;
                            }
                            for (CountDownLatch countDownLatch2 : collectionValues) {
                                if (countDownLatch2.getCount() > 0) {
                                    countDownLatch2.countDown();
                                    MspLog.iIgnore(PreConnectCoreInterceptor.TAG, "onResult latches countDown()");
                                }
                            }
                        }
                    });
                }
                if (countDownLatch.getCount() > 0) {
                    this.apiProxy.countDownLatchMap().put(Long.valueOf(Thread.currentThread().getId()), countDownLatch);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MspLog.iIgnore(TAG, "InnerInvocationHandler start target cp, method [" + invokeRequest.method + "], await connect begin");
        invokeRequest.putTimeRecorder("TargetWait");
        countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        invokeRequest.putTimeRecorder("TargetWaitEnd");
        this.apiProxy.countDownLatchMap().clear();
        MspLog.iIgnore(TAG, "InnerInvocationHandler start target cp, method [" + invokeRequest.method + "], await connect end, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        invokeRequest.listener.onCheckTargetCpEnd();
    }
}
