package com.platform.usercenter.common.util;

import android.app.Activity;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.accountservice.e;
import com.accountservice.f0;
import com.accountservice.g;
import com.accountservice.g0;
import com.accountservice.i0;
import com.accountservice.j0;
import com.accountservice.k;
import com.accountservice.t;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.apis.beans.IdTokenPayload;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IAmsBinder;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.ResultHelper;
import com.platform.usercenter.account.ams.ipc.TraceLogBean;
import com.platform.usercenter.account.ams.provider.AcAccountSdkInitProvider;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.data.AcTokenHash;
import com.platform.usercenter.tools.json.JsonUtil;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlin.text.o;
import sf.b;
import sf.c;

/* JADX INFO: loaded from: classes2.dex */
public final class AcRequestHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AcRequestHelper f8436a = new AcRequestHelper();

    public static final class a extends Lambda implements b {
        public final /* synthetic */ Class<T> $clazz;
        public final /* synthetic */ String $fileName;
        public final /* synthetic */ String $key;
        public final /* synthetic */ boolean $mustEncrypted;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Class<T> cls, String str2, boolean z10) {
            super(1);
            this.$fileName = str;
            this.$clazz = cls;
            this.$key = str2;
            this.$mustEncrypted = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // sf.b
        public final T invoke(ContentProviderClient contentProviderClient) {
            Bundle bundleCall;
            Bundle bundle = new Bundle();
            String str = this.$key;
            boolean z10 = this.$mustEncrypted;
            bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_KEY, str);
            bundle.putBoolean(AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, z10);
            T t4 = 0;
            String string = (contentProviderClient == null || (bundleCall = contentProviderClient.call(MethodConstant.LOAD, this.$fileName, bundle)) == null) ? null : bundleCall.getString(AcAccountSdkInitProvider.EXTRA_RESULT);
            if (string == null || string.length() == 0) {
                StringBuilder sbA = g.a("load cache ");
                sbA.append(this.$fileName);
                sbA.append(" , content is null");
                AcLogUtil.e("AcRequestHelper", sbA.toString());
            } else {
                Object objStringToClass = JsonUtil.stringToClass(string, this.$clazz);
                StringBuilder sbA2 = g.a("load cache ");
                sbA2.append(this.$fileName);
                sbA2.append(" finish, bean is null? ");
                sbA2.append(objStringToClass == null);
                AcLogUtil.i("AcRequestHelper", sbA2.toString());
                t4 = objStringToClass;
            }
            return t4;
        }
    }

    public static boolean a(Context context, String fileName, String str, boolean z10, int i9) {
        if ((i9 & 8) != 0) {
            z10 = false;
        }
        j.g(context, "context");
        j.g(fileName, "fileName");
        try {
            Object objA = f8436a.a(context, new f0(fileName, str, z10));
            j.d(objA);
            return ((Boolean) objA).booleanValue();
        } catch (Throwable th) {
            AcLogUtil.e("AcRequestHelper", "clearCache error: " + th);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.String] */
    public static boolean a(Context context, Object cacheObj, String key, String fileName, boolean z10, int i9) {
        if ((i9 & 16) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        j.g(context, "context");
        j.g(cacheObj, "cacheObj");
        j.g(key, "key");
        j.g(fileName, "fileName");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "";
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            f8436a.a(context, new g0(ref$BooleanRef, fileName, ref$ObjectRef, key, JsonUtil.toJson(cacheObj), z11));
            AcLogUtil.i("AcRequestHelper", (String) ref$ObjectRef.element);
        } catch (Throwable th) {
            ref$ObjectRef.element = dc.a.u("write ", fileName, " error");
            AcLogUtil.e("AcRequestHelper", ((String) ref$ObjectRef.element) + ':', th);
        }
        return ref$BooleanRef.element;
    }

    public static final <R> void a(boolean z10, Context context, IpcRequest ipcRequest, BasicInfoBean basicInfoBean, Class<R> clazz, String traceId, boolean z11, AcCallback<AcApiResponse<R>> callback) {
        j.g(context, "context");
        j.g(ipcRequest, "ipcRequest");
        j.g(basicInfoBean, "basicInfoBean");
        j.g(clazz, "clazz");
        j.g(traceId, "traceId");
        j.g(callback, "callback");
        a(z10, context, new WeakReference(context), ipcRequest, basicInfoBean, clazz, traceId, z11, callback);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    /* JADX WARN: Code duplicated, block: B:20:0x009a A[Catch: all -> 0x008e, TryCatch #5 {all -> 0x008e, blocks: (B:10:0x006a, B:12:0x0072, B:14:0x007e, B:18:0x0096, B:20:0x009a, B:21:0x009d), top: B:86:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x014e  */
    public static final <R> void a(final boolean z10, Context context, final WeakReference<Context> contextRef, final IpcRequest ipcRequest, BasicInfoBean basicInfoBean, final Class<R> clazz, final String traceId, final boolean z11, final AcCallback<AcApiResponse<R>> callback) {
        IAmsBinder iAmsBinder;
        boolean z12;
        ContentProviderClient contentProviderClient;
        IAmsBinder iAmsBinderAsInterface;
        IAmsBinder iAmsBinder2;
        boolean z13;
        boolean z14;
        j.g(context, "context");
        j.g(contextRef, "contextRef");
        j.g(ipcRequest, "ipcRequest");
        j.g(basicInfoBean, "basicInfoBean");
        j.g(clazz, "clazz");
        j.g(traceId, "traceId");
        j.g(callback, "callback");
        final Context applicationContext = context.getApplicationContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = k.f3002a;
        j.f(applicationContext, "applicationContext");
        IAmsBinder iAmsBinder3 = k.f3003b;
        if (iAmsBinder3 == null || !iAmsBinder3.asBinder().isBinderAlive()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = applicationContext.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://com.platform.usercenter.account.ams.provider"));
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(RequestConstant.BINDER_REQUEST, null, null);
                        if (bundleCall == null || (iAmsBinderAsInterface = IAmsBinder.Stub.asInterface(bundleCall.getBinder(RequestConstant.KEY_GET_BINDER))) == null) {
                            iAmsBinder2 = null;
                        } else {
                            iAmsBinderAsInterface.asBinder().linkToDeath(kVar.a(applicationContext), 0);
                            iAmsBinder2 = iAmsBinderAsInterface;
                        }
                        k.f3003b = iAmsBinder2;
                        if (iAmsBinder2 == null) {
                            kVar.a();
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
                        if (k.f3003b != null) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        try {
                            String string = acTraceHelper.mapOfRequireBinder(z13, null).toString();
                            contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                            iAmsBinder = null;
                            z12 = false;
                            try {
                                AcChainManager.addChainNode(traceId, applicationContext, linkedHashMap, jCurrentTimeMillis2, jCurrentTimeMillis3, AcTraceConstant.METHOD_ID_REQUIRE_BINDER, null, null, string, (512 & 512) != 0 ? null : null);
                                StringBuilder sb2 = new StringBuilder("requireBinder, traceId: ");
                                sb2.append(traceId);
                                sb2.append(", binder is null? ");
                                if (k.f3003b == null) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                sb2.append(z14);
                                AcLogUtil.i("BinderProvider", sb2.toString());
                                iAmsBinder3 = k.f3003b;
                                if (contentProviderClient != null) {
                                    contentProviderClient.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    AcLogUtil.e("BinderProvider", "requireBinder, traceId: " + traceId + ", error:", th);
                                    kVar.a();
                                    AcChainManager.addChainNode(traceId, applicationContext, new LinkedHashMap(), jCurrentTimeMillis2, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REQUIRE_BINDER, null, null, AcTraceHelper.INSTANCE.mapOfRequireBinder(z12, th.getMessage()).toString(), (512 & 512) != 0 ? null : null);
                                    if (contentProviderClient != null) {
                                        contentProviderClient.close();
                                    }
                                    iAmsBinder3 = iAmsBinder;
                                } catch (Throwable th2) {
                                    if (contentProviderClient != null) {
                                        contentProviderClient.close();
                                    }
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                            iAmsBinder = null;
                            z12 = false;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                        z12 = false;
                        iAmsBinder = null;
                        AcLogUtil.e("BinderProvider", "requireBinder, traceId: " + traceId + ", error:", th);
                        kVar.a();
                        AcChainManager.addChainNode(traceId, applicationContext, new LinkedHashMap(), jCurrentTimeMillis2, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REQUIRE_BINDER, null, null, AcTraceHelper.INSTANCE.mapOfRequireBinder(z12, th.getMessage()).toString(), (512 & 512) != 0 ? null : null);
                        if (contentProviderClient != null) {
                            contentProviderClient.close();
                        }
                        iAmsBinder3 = iAmsBinder;
                        if (iAmsBinder3 != null) {
                        }
                        AcLogUtil.e("AcRequestHelper", "request error: binder is null, traceId: ".concat(traceId));
                        callback.call(new AcApiResponse<>(ResponseEnum.REMOTE_UNKNOWN_ERROR.getCode(), "require binder is null", null, 4, null));
                        return;
                    }
                } else {
                    iAmsBinder2 = null;
                    k.f3003b = iAmsBinder2;
                    if (iAmsBinder2 == null) {
                        kVar.a();
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    AcTraceHelper acTraceHelper2 = AcTraceHelper.INSTANCE;
                    if (k.f3003b != null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    String string2 = acTraceHelper2.mapOfRequireBinder(z13, null).toString();
                    contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                    iAmsBinder = null;
                    z12 = false;
                    AcChainManager.addChainNode(traceId, applicationContext, linkedHashMap2, jCurrentTimeMillis2, jCurrentTimeMillis4, AcTraceConstant.METHOD_ID_REQUIRE_BINDER, null, null, string2, (512 & 512) != 0 ? null : null);
                    StringBuilder sb3 = new StringBuilder("requireBinder, traceId: ");
                    sb3.append(traceId);
                    sb3.append(", binder is null? ");
                    if (k.f3003b == null) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    sb3.append(z14);
                    AcLogUtil.i("BinderProvider", sb3.toString());
                    iAmsBinder3 = k.f3003b;
                    if (contentProviderClient != null) {
                        contentProviderClient.close();
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                iAmsBinder = null;
                z12 = false;
                contentProviderClient = null;
            }
        }
        if (iAmsBinder3 != null || !iAmsBinder3.asBinder().isBinderAlive()) {
            AcLogUtil.e("AcRequestHelper", "request error: binder is null, traceId: ".concat(traceId));
            callback.call(new AcApiResponse<>(ResponseEnum.REMOTE_UNKNOWN_ERROR.getCode(), "require binder is null", null, 4, null));
            return;
        }
        final AcInnerCallbackWrapper acInnerCallbackWrapper = new AcInnerCallbackWrapper(traceId, callback);
        k kVar2 = k.f3002a;
        AcLogUtil.i("BinderProvider", "register callback : " + acInnerCallbackWrapper);
        k.c.add(acInnerCallbackWrapper);
        final Chain chain = AcChainManager.getChain(traceId);
        if (z11 && chain != null) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            AcTraceHelper acTraceHelper3 = AcTraceHelper.INSTANCE;
            int requestType = ipcRequest.getRequestType();
            String json = AcJsonUtils.toJson(basicInfoBean);
            String paramsJson = ipcRequest.getParamsJson();
            if (paramsJson == null) {
                paramsJson = "";
            }
            chain.add(applicationContext, linkedHashMap3, jCurrentTimeMillis, jCurrentTimeMillis5, AcTraceConstant.METHOD_ID_IPC_REQUEST, null, acTraceHelper3.mapOfIpcRequest(requestType, json, paramsJson).toString(), null, (256 & 256) != 0 ? null : null);
            basicInfoBean.setTraceInfo(new TraceLogBean(chain.getCurLogSpanId()));
        }
        ipcRequest.setBasicInfo(AcJsonUtils.toJson(basicInfoBean));
        try {
            try {
                iAmsBinder3.execute(ipcRequest, new ResultReceiver() { // from class: com.platform.usercenter.common.util.AcRequestHelper$requestIpc$1

                    public static final class a extends Lambda implements sf.b {
                        public final /* synthetic */ AcCallback<AcApiResponse<R>> $callback;
                        public final /* synthetic */ AcInnerCallbackWrapper $callbackWrapper;
                        public final /* synthetic */ Class<R> $clazz;
                        public final /* synthetic */ String $responseJson;
                        public final /* synthetic */ int $resultCode;
                        public final /* synthetic */ String $traceId;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public a(AcInnerCallbackWrapper acInnerCallbackWrapper, String str, Class<R> cls, int i9, String str2, AcCallback<AcApiResponse<R>> acCallback) {
                            super(1);
                            this.$callbackWrapper = acInnerCallbackWrapper;
                            this.$responseJson = str;
                            this.$clazz = cls;
                            this.$resultCode = i9;
                            this.$traceId = str2;
                            this.$callback = acCallback;
                        }

                        @Override // sf.b
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Bundle) obj);
                            return n.f10928a;
                        }

                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        public final void invoke(Bundle data) {
                            j.g(data, "data");
                            k.f3002a.a(this.$callbackWrapper);
                            Object objStringToClass = JsonUtil.stringToClass(this.$responseJson, this.$clazz);
                            StringBuilder sbA = g.a("onReceiveResult ");
                            sbA.append(this.$resultCode);
                            sbA.append(", data is null? ");
                            sbA.append(objStringToClass == null);
                            sbA.append(", traceId: ");
                            e.a(sbA, this.$traceId, "AcRequestHelper");
                            if (objStringToClass != null) {
                                this.$callback.call((AcApiResponse<R>) new AcApiResponse(ResponseEnum.SUCCESS.getCode(), null, objStringToClass, 2, null));
                                return;
                            }
                            AcCallback<AcApiResponse<R>> acCallback = this.$callback;
                            ResponseEnum responseEnum = ResponseEnum.REMOTE_DATA_NULL;
                            acCallback.call((AcApiResponse<R>) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                        }
                    }

                    public static final class b extends Lambda implements c {
                        public final /* synthetic */ AcCallback<AcApiResponse<R>> $callback;
                        public final /* synthetic */ AcInnerCallbackWrapper $callbackWrapper;
                        public final /* synthetic */ WeakReference<Context> $contextRef;
                        public final /* synthetic */ boolean $needJump;
                        public final /* synthetic */ Bundle $resultData;
                        public final /* synthetic */ String $traceId;
                        public final /* synthetic */ AcRequestHelper$requestIpc$1 this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(String str, AcInnerCallbackWrapper acInnerCallbackWrapper, Bundle bundle, boolean z10, WeakReference<Context> weakReference, AcRequestHelper$requestIpc$1 acRequestHelper$requestIpc$1, AcCallback<AcApiResponse<R>> acCallback) {
                            super(2);
                            this.$traceId = str;
                            this.$callbackWrapper = acInnerCallbackWrapper;
                            this.$resultData = bundle;
                            this.$needJump = z10;
                            this.$contextRef = weakReference;
                            this.this$0 = acRequestHelper$requestIpc$1;
                            this.$callback = acCallback;
                        }

                        @Override // sf.c
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke(((Number) obj).intValue(), (String) obj2);
                            return n.f10928a;
                        }

                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        public final void invoke(int i9, String msg) {
                            j.g(msg, "msg");
                            AcLogUtil.e("AcRequestHelper", "onReceiveResult error: code " + i9 + ", msg " + msg + ", traceId: " + this.$traceId);
                            k.f3002a.a(this.$callbackWrapper);
                            if (i9 != -32001) {
                                this.$callback.call((AcApiResponse<R>) new AcApiResponse(i9, msg, null, 4, null));
                                return;
                            }
                            Intent jumpAction = ResultHelper.INSTANCE.getJumpAction(this.$resultData);
                            if (!this.$needJump) {
                                AcLogUtil.e("AcRequestHelper", "jumpIntent failed: needJump is false");
                                AcCallback<AcApiResponse<R>> acCallback = this.$callback;
                                ResponseEnum responseEnum = ResponseEnum.ERROR_JUMP_CONTEXT_ERROR;
                                acCallback.call((AcApiResponse<R>) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                                return;
                            }
                            WeakReference<Context> weakReference = this.$contextRef;
                            AcRequestHelper$requestIpc$1 acRequestHelper$requestIpc$1 = this.this$0;
                            AcCallback<AcApiResponse<R>> acCallback2 = this.$callback;
                            if (jumpAction == null) {
                                AcLogUtil.e("AcRequestHelper", "jumpIntent failed: intent is null");
                                ResponseEnum responseEnum2 = ResponseEnum.ERROR_JUMP_INTENT_NULL;
                                acCallback2.call((AcApiResponse<R>) new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
                                return;
                            }
                            Context context = weakReference != null ? weakReference.get() : null;
                            if (context == null) {
                                AcLogUtil.e("AcRequestHelper", "jumpIntent failed:context is null");
                                ResponseEnum responseEnum3 = ResponseEnum.ERROR_JUMP_CONTEXT_ERROR;
                                acCallback2.call((AcApiResponse<R>) new AcApiResponse(responseEnum3.getCode(), responseEnum3.getRemark(), null, 4, null));
                                return;
                            }
                            if (!(context instanceof Activity)) {
                                AcLogUtil.e("AcRequestHelper", "jumpIntent in newTask: context is not Activity");
                                jumpAction.addFlags(268435456);
                                Parcel parcelObtain = Parcel.obtain();
                                j.f(parcelObtain, "obtain()");
                                acRequestHelper$requestIpc$1.writeToParcel(parcelObtain, 0);
                                parcelObtain.setDataPosition(0);
                                ResultReceiver receiverForSending = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
                                parcelObtain.recycle();
                                j.f(receiverForSending, "receiverForSending");
                                jumpAction.putExtra(ResultHelper.KEY_RESULT_RECEIVER, receiverForSending);
                                try {
                                    context.startActivity(jumpAction);
                                    return;
                                } catch (Throwable th) {
                                    AcLogUtil.e("AcRequestHelper", "jumpIntent error", th);
                                    acCallback2.call((AcApiResponse<R>) new AcApiResponse(ResponseEnum.ERROR_JUMP_UNKNOWN.getCode(), ResponseEnum.ERROR_JUMP_UNKNOWN.getRemark(), null, 4, null));
                                    return;
                                }
                            }
                            boolean zIsForeground = AcProcessForegroundMonitor.getInstance().isForeground();
                            AcLogUtil.i("AcRequestHelper", "jumpIntent isForeground: " + zIsForeground);
                            if (!zIsForeground) {
                                ResponseEnum responseEnum4 = ResponseEnum.ERROR_JUMP_IN_BACKGROUND;
                                acCallback2.call((AcApiResponse<R>) new AcApiResponse(responseEnum4.getCode(), responseEnum4.getRemark(), null, 4, null));
                                return;
                            }
                            Parcel parcelObtain2 = Parcel.obtain();
                            j.f(parcelObtain2, "obtain()");
                            acRequestHelper$requestIpc$1.writeToParcel(parcelObtain2, 0);
                            parcelObtain2.setDataPosition(0);
                            ResultReceiver receiverForSending2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain2);
                            parcelObtain2.recycle();
                            j.f(receiverForSending2, "receiverForSending");
                            jumpAction.putExtra(ResultHelper.KEY_RESULT_RECEIVER, receiverForSending2);
                            try {
                                ((Activity) context).startActivity(jumpAction);
                            } catch (Throwable th2) {
                                AcLogUtil.e("AcRequestHelper", "jumpIntent error", th2);
                                ResponseEnum responseEnum5 = ResponseEnum.ERROR_JUMP_UNKNOWN;
                                acCallback2.call((AcApiResponse<R>) new AcApiResponse(responseEnum5.getCode(), responseEnum5.getRemark(), null, 4, null));
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null);
                    }

                    @Override // android.os.ResultReceiver
                    public void onReceiveResult(int i9, Bundle resultData) {
                        Chain chain2;
                        j.g(resultData, "resultData");
                        Context applicationContext2 = applicationContext;
                        j.f(applicationContext2, "applicationContext");
                        String configJson = resultData.getString(ResultHelper.KEY_SDK_CONFIG, "");
                        if (configJson == null || configJson.length() == 0) {
                            AcLogUtil.e("AcRequestHelper", "no sdk config");
                        } else {
                            i0 i0VarA = j0.a(applicationContext2);
                            j.f(configJson, "configJson");
                            i0VarA.b(AcConstants.SP_KEY_SDK_CONFIG, configJson);
                        }
                        String string3 = resultData.getString(ResultHelper.KEY_RESULT);
                        String string4 = resultData.getString(ResultHelper.KEY_MSG);
                        if (z11 && (chain2 = chain) != null) {
                            Context applicationContext3 = applicationContext;
                            j.f(applicationContext3, "applicationContext");
                            chain2.add(applicationContext3, AcTraceHelper.INSTANCE.mapOfIpcResponse(ipcRequest.getRequestType(), i9, string4), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_IPC_RESPONSE, null, null, string3 == null ? "empty" : "not empty", (256 & 256) != 0 ? null : null);
                        }
                        ResultHelper.INSTANCE.analyzeResult(i9, resultData, new a(acInnerCallbackWrapper, string3, clazz, i9, traceId, callback), new b(traceId, acInnerCallbackWrapper, resultData, z10, contextRef, this, callback));
                    }
                });
            } catch (Throwable th6) {
                th = th6;
                if (th instanceof DeadObjectException) {
                    AcLogUtil.e("AcRequestHelper", "request error: binder is dead, traceId: ".concat(traceId));
                    ResponseEnum responseEnum = ResponseEnum.REMOTE_SERVICE_DEAD;
                    callback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                } else {
                    AcLogUtil.e(r9, "request error: " + th + ", traceId: " + r11);
                    callback.call(new AcApiResponse<>(ResponseEnum.REMOTE_UNKNOWN_ERROR.getCode(), th.toString(), null, 4, null));
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static /* synthetic */ Object a(Context context, String str, String str2, Class cls, boolean z10, int i9) {
        if ((i9 & 16) != 0) {
            z10 = false;
        }
        return a(context, str, str2, cls, z10);
    }

    public static final <T> T a(Context context, String fileName, String key, Class<T> clazz, boolean z10) {
        j.g(context, "context");
        j.g(fileName, "fileName");
        j.g(key, "key");
        j.g(clazz, "clazz");
        try {
            return (T) f8436a.a(context, new a(fileName, clazz, key, z10));
        } catch (Throwable th) {
            AcLogUtil.e("AcRequestHelper", "load cache " + fileName + " error:", th);
            return null;
        }
    }

    public static final boolean a(Context context, AuthResponse authResponse, String appId) {
        j.g(context, "context");
        j.g(authResponse, "authResponse");
        j.g(appId, "appId");
        String id2 = authResponse.getId();
        if (id2 == null || id2.length() == 0) {
            a(authResponse);
        }
        int iA = com.accountservice.a.a(context);
        if (iA != 0) {
            a(context, (Object) new AcTokenHash(iA), "settings_token_hash_value", "settings_token_hash_file", false, 16);
        }
        return a(context, (Object) authResponse, appId, FileConstants.AUTH_SP_NAME, false, 16);
    }

    public static final void a(Context context) {
        j.g(context, "context");
        a(context, FileConstants.AUTH_SP_NAME, (String) null, false, 8);
        a(context, "settings_token_hash_value", "settings_token_hash_file", false, 8);
        t.a(context).reset();
        j0.b(context).a((Context) null);
    }

    public static final boolean a(AuthResponse authResponse) {
        String str;
        j.g(authResponse, "authResponse");
        IdTokenPayload idTokenPayload = (IdTokenPayload) AcJsonUtils.stringToClass(AcBase64Helper.base64Decode((String) o.r0(authResponse.getIdToken(), new String[]{"."}).get(1)), IdTokenPayload.class);
        boolean z10 = (idTokenPayload == null || (str = idTokenPayload.ssoid) == null || str.length() == 0) ? false : true;
        if (idTokenPayload != null) {
            authResponse.setId(idTokenPayload.ssoid);
            authResponse.setIdc(idTokenPayload.idc);
            authResponse.setBrand(idTokenPayload.brand);
            authResponse.setCountry(idTokenPayload.country);
        }
        AcLogUtil.i("AcRequestHelper", "parseIdToken " + z10 + "!!");
        return z10;
    }

    public final <R> R a(Context context, b bVar) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://" + AcEnvUtil.getPkgName(context) + ".account.ams.AcAccountSDKInitProvider"));
        } catch (Throwable th) {
            AcLogUtil.e("AcRequestHelper", "invokeFileProvider error:", th);
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        R r6 = (R) bVar.invoke(contentProviderClientAcquireUnstableContentProviderClient);
        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
            contentProviderClientAcquireUnstableContentProviderClient.close();
        } else {
            AcLogUtil.e("AcRequestHelper", "invokeFileProvider is null");
        }
        return r6;
    }
}
