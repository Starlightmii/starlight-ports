package com.oplus.utrace.hlog.upload;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.utrace.hlog.HLogFilesCollector;
import com.oplus.utrace.hlog.HLogReporter;
import com.oplus.utrace.hlog.HLogUploaderTaskKt;
import com.oplus.utrace.hlog.HLogUtils;
import com.oplus.utrace.hlog.IHLogReporter;
import com.oplus.utrace.hlog.PushData;
import com.oplus.utrace.hlog.UploadFlag;
import com.oplus.utrace.hlog.UploadParams;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.Providers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogHandlerPushCollectFile {
    public static final Companion Companion = new Companion(null);
    private static final String PROVIDER_SCENE_SERVICE_URI = "com.oplus.sceneservice.wxapi.provider.WXContentProvider";
    private static final String TAG = "UTrace.Sdk.HLogHandlerPushCollectFile";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UploadFlag.values().length];
            try {
                iArr[UploadFlag.CAN_UPLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UploadFlag.NEED_PROXY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final Bundle buildBundle(Context context, PushData pushData) {
        Bundle bundle = new Bundle();
        bundle.putString(HLogConst.KEY_BUSINESS, pushData.getBusiness());
        bundle.putLong("traceId", pushData.getTraceId());
        bundle.putLong("startTime", pushData.getBeginTime());
        bundle.putLong("endTime", pushData.getEndTime());
        bundle.putBoolean(HLogConst.KEY_USE_WIFI, pushData.getUseWifi());
        bundle.putLong(HLogConst.KEY_MAX_FILE_SIZE, HLogUploaderTaskKt.DEFAULT_MAX_FILE_SIZE);
        bundle.putString(HLogConst.KEY_SEND_FROM, context.getPackageName());
        bundle.putString(HLogConst.KEY_TRACE_PKG, pushData.getTracePkg());
        bundle.putString(HLogConst.KEY_RAW_CONTENT, pushData.getRawContent());
        if (F2.Q(PackageNames.INSTANCE.getUTRACE_DEMO_APPS(), context.getPackageName())) {
            bundle.putBoolean(HLogConst.KEY_EXTRAS_SIM_FD_TIMEOUT, Intrinsics.areEqual(pushData.getExtras().get(HLogConst.KEY_EXTRAS_SIM_FD_TIMEOUT), Boolean.TRUE));
        }
        return bundle;
    }

    private final Intent buildIntent(Bundle bundle) {
        Intent intent = new Intent(HLogConst.PUSH_TO_UPLOAD_ACTION);
        intent.putExtras(bundle);
        return intent;
    }

    private final UploadFlag checkUploadFlag(PushData pushData, String str) {
        if (F2.Q(PackageNames.INSTANCE.getUTRACE_DEMO_APPS(), str)) {
            Object orDefault = pushData.getExtras().getOrDefault(HLogConst.KEY_EXTRAS_UPLOAD_FLAG, 0);
            Integer num = orDefault instanceof Integer ? (Integer) orDefault : null;
            if (num != null) {
                UploadFlag uploadFlagFrom = UploadFlag.Companion.from(num.intValue());
                if (uploadFlagFrom != null) {
                    return uploadFlagFrom;
                }
            }
        }
        return HLogUtils.INSTANCE.getDefaultUploadFlags$utrace_sdk_log_logRelease().getOrDefault(str, UploadFlag.CAN_UPLOAD);
    }

    private final void collectPackageAppLog(Context context, PushData pushData, String str, List<String> list) {
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[checkUploadFlag(pushData, str).ordinal()];
            if (i == 1) {
                boolean zStartCanUploadTask = startCanUploadTask(context, str, pushData);
                Logs.INSTANCE.i(TAG, "[pkg=" + str + ",traceId=" + pushData.getTraceId() + ",”本次推送通过provider日志处理结果“] collectPackageAppLog result " + zStartCanUploadTask);
                if (!zStartCanUploadTask) {
                    list.add(str);
                }
            } else if (i != 2) {
                Logs.INSTANCE.i(TAG, "no need upload pkg=" + str);
            } else {
                boolean zNotifyAppCollectLogAndProxy = notifyAppCollectLogAndProxy(context, str, pushData);
                Logs.INSTANCE.i(TAG, "[pkg=" + str + ",traceId=" + pushData.getTraceId() + ",”本次推送通过provider日志处理结果“] collectPackageAppLog result " + zNotifyAppCollectLogAndProxy);
                if (!zNotifyAppCollectLogAndProxy) {
                    list.add(str);
                }
            }
            Unit unit = Unit.a;
        } catch (Throwable th) {
            b.a(th);
        }
    }

    private final boolean isSceneServiceApp(String str) {
        return TextUtils.equals(str, PackageNames.SCENE_SERVICE);
    }

    private final boolean isUMSApp(String str) {
        return TextUtils.equals(str, "com.oplus.pantanal.ums");
    }

    private final boolean notifyAppCollectLogAndProxy(Context context, String str, PushData pushData) {
        Bundle bundleBuildBundle = buildBundle(context, pushData);
        ComponentName componentName = new ComponentName(str, HLogFilesCollector.class.getName());
        Providers providers = Providers.INSTANCE;
        Uri uriResolveUriWithComponent = providers.resolveUriWithComponent(context, componentName, false);
        StringBuilder sbO = a.o("[pkg=", str, ",traceId=");
        sbO.append(pushData.getTraceId());
        sbO.append("，”通过provider通知入口发起上传“] collect file upload,notifyAppCollectLogAndProxy notify uri= ");
        sbO.append(uriResolveUriWithComponent);
        sbO.append(" , pushData = ");
        sbO.append(pushData);
        String string = sbO.toString();
        Logs logs = Logs.INSTANCE;
        logs.i(TAG, string);
        if (uriResolveUriWithComponent != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IHLogReporter reporter = pushData.getReporter();
            if (reporter != null) {
                reporter.report(IHLogReporter.Codes.Proxy_180000_start, string);
            }
            Bundle bundleUnstableProviderCall = providers.unstableProviderCall(context, uriResolveUriWithComponent, HLogFilesCollector.METHOD_COLLECT_PUSH_LOG_FILE, "", bundleBuildBundle);
            Integer numValueOf = bundleUnstableProviderCall != null ? Integer.valueOf(bundleUnstableProviderCall.getInt(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE, -2)) : null;
            String string2 = bundleUnstableProviderCall != null ? bundleUnstableProviderCall.getString(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_MSG, "") : null;
            String str2 = "notifyAppCollectLogAndProxy notify result code=" + numValueOf + "，message=" + string2 + " delTime=" + (System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilder sbO2 = a.o("[[pkg=", str, ",traceId=");
            sbO2.append(pushData.getTraceId());
            sbO2.append(",”通过provider通知入口发起上传的结果“] collect file upload,");
            sbO2.append(str2);
            logs.i(TAG, sbO2.toString());
            IHLogReporter reporter2 = pushData.getReporter();
            if (reporter2 != null) {
                reporter2.report(IHLogReporter.Codes.Proxy_180001_result, str2);
            }
            if (numValueOf != null && numValueOf.intValue() == 200) {
                startProxyLogFile(bundleUnstableProviderCall, str);
                return true;
            }
        }
        return false;
    }

    private final boolean startCanUploadTask(Context context, String str, PushData pushData) {
        Uri uriResolveUriWithComponent;
        Bundle bundleBuildBundle = buildBundle(context, pushData);
        Logs logs = Logs.INSTANCE;
        StringBuilder sbO = a.o("[pkg=", str, ",traceId=");
        sbO.append(pushData.getTraceId());
        sbO.append(",开始收集日志] collect file upload start pkg=");
        sbO.append(str);
        sbO.append(',');
        logs.d(TAG, sbO.toString());
        if (isUMSApp(str)) {
            return new HLogUploadHelper().onActionUploadDirectUpload(UploadParams.Companion.fromAndInitReporter(buildIntent(bundleBuildBundle))).length() == 0;
        }
        if (isSceneServiceApp(str)) {
            uriResolveUriWithComponent = Uri.parse("content://com.oplus.sceneservice.wxapi.provider.WXContentProvider");
        } else {
            uriResolveUriWithComponent = Providers.INSTANCE.resolveUriWithComponent(context, new ComponentName(str, HLogFilesCollector.class.getName()), false);
        }
        Uri uri = uriResolveUriWithComponent;
        StringBuilder sbO2 = a.o("[pkg=", str, ",traceId=");
        sbO2.append(pushData.getTraceId());
        sbO2.append(",”通过provider通知入口发起上传“] collect file upload,startCanUploadTask notify uri= ");
        sbO2.append(uri);
        sbO2.append(" , pushData = ");
        sbO2.append(pushData);
        String string = sbO2.toString();
        logs.i(TAG, string);
        if (uri != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IHLogReporter reporter = pushData.getReporter();
            if (reporter != null) {
                reporter.report(IHLogReporter.Codes.Proxy_180000_start, string);
            }
            Bundle bundleUnstableProviderCall = Providers.INSTANCE.unstableProviderCall(context, uri, HLogFilesCollector.METHOD_PULL_LOG_FILE, "", bundleBuildBundle);
            Integer numValueOf = bundleUnstableProviderCall != null ? Integer.valueOf(bundleUnstableProviderCall.getInt(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE, -2)) : null;
            String string2 = bundleUnstableProviderCall != null ? bundleUnstableProviderCall.getString(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_MSG, "") : null;
            String str2 = "startCanUploadTask notify result code=" + numValueOf + "，message=" + string2 + " delTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " pkg=" + str + ",traceId=[" + pushData.getTraceId() + ']';
            StringBuilder sbO3 = a.o("[pkg=", str, ",traceId=");
            sbO3.append(pushData.getTraceId());
            sbO3.append(",”通过provider通知入口发起上传的结果“] collect file upload,");
            sbO3.append(str2);
            logs.i(TAG, sbO3.toString());
            IHLogReporter reporter2 = pushData.getReporter();
            if (reporter2 != null) {
                reporter2.report(IHLogReporter.Codes.Proxy_180001_result, str2);
            }
            if (numValueOf != null && numValueOf.intValue() == 200) {
                return true;
            }
        }
        return false;
    }

    private final void startProxyLogFile(Bundle bundle, String str) {
        Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong("traceId")) : null;
        HLogReporter extras = new HLogReporter().setExtras(new Pair("calling_pkg", str));
        if (lValueOf == null) {
            extras.report(IHLogReporter.Codes.RecvFds_150001_invalid_call, "traceId==null");
            return;
        }
        IHLogReporter.DefaultImpls.report$default(extras.setPushData(lValueOf.longValue(), str, (Object) null), IHLogReporter.Codes.RecvFds_150002_enqueue, null, 2, null);
        Map<String, ParcelFileDescriptor> mapExtractLogFilesFD = HLogFileHelper.extractLogFilesFD(bundle, extras);
        if (!mapExtractLogFilesFD.isEmpty()) {
            new HLogUploadHelper().startUploadProxyLogFile(lValueOf.longValue(), str, mapExtractLogFilesFD, extras);
            return;
        }
        Logs.INSTANCE.i(TAG, "collect file upload,startProxyLogFile package " + str + " collect file is null");
    }

    public final void startCollectAppUploadHLog(Context context, PushData pushData, HashMap<String, Boolean> pkgMap, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        Intrinsics.checkNotNullParameter(pkgMap, "pkgMap");
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<Map.Entry<String, Boolean>> it = pkgMap.entrySet().iterator();
        while (it.hasNext()) {
            collectPackageAppLog(context, pushData, it.next().getKey(), list);
        }
    }
}
