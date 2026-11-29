package com.oplus.seedling.sdk.statistics;

import android.content.Context;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.G8;
import com.oplus.systemui.plugins.r8.InterfaceC0066bd;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;

/* JADX INFO: loaded from: classes.dex */
public final class StatisticsTrackUtil {
    private static final String BUSINESS_TAG = "business_tag";
    public static final String EVENT_ID_DATABASE_UPGRADE_ERROR = "seedlingsdk_database_upgrade_error";
    public static final String EVENT_ID_DECISION_LIST_EMPTY = "seedlingsdk_decision_list_empty";
    public static final String EVENT_ID_GROUP_CARD_STATE = "group_card_state";
    public static final String EVENT_ID_LOAD_CLASS_ERROR = "seedlingsdk_plugin_load_class_error";
    public static final String EVENT_ID_PANTANAL_SDK_INIT_INFO = "pantanal_sdk_init_info";
    public static final String EVENT_ID_PLUGIN_INIT = "seedlingsdk_plugin_init";
    public static final String EVENT_ID_RECEIVE_UIDATA = "seedlingsdk_receive_ui_data";
    public static final String EVENT_ID_SEEDLINGSDK_CARD_TYPE_ERROR = "seedlingsdk_card_type_error";
    public static final String EVENT_ID_ULE_CLIENT_ERROR = "seedlingsdk_ule_client_error";
    public static final String EVENT_ID_ULE_LOAD_STATUS = "ule_load_status";
    public static final String EVENT_ID_UPDATE_DATA_IGNORE = "seedlingsdk_update_data_ignore";
    public static final String EVENT_ID_UPK_STATUS = "seedlingsdk_upk_status";
    private static final String EVENT_TAG = "event_tag";
    public static final String KEY_CARD_TYPE = "card_type";
    public static final String KEY_CONFIG_COUNT = "config_count";
    public static final String KEY_DURATION = "duration";
    public static final String KEY_ENGINE_TYPE = "engine_type";
    public static final String KEY_ENTRANCE = "entrance";
    public static final String KEY_ENTRANCE_PKG_NAME = "entrance_pkg_name";
    public static final String KEY_ERROR_CODE = "error_code";
    public static final String KEY_EVENT = "event";
    public static final String KEY_FP_TIME = "fp_time";
    public static final String KEY_FROM_VERSION = "from_version";
    public static final String KEY_GROUP_CARD_SERVICE_ID = "service_id";
    public static final String KEY_HOST_ID = "host_id";
    public static final String KEY_INITIALIZATION_TIME = "init_time";
    public static final String KEY_LAST_TS = "last_ts";
    public static final String KEY_LOAD_TIME_OUT = "load_time_out";
    public static final String KEY_MESSAGE = "message";
    public static final String KEY_PACKAGE_NAME = "packagename";
    public static final String KEY_PANTA_SDK_HASH = "panta_sdk_hash";
    public static final String KEY_SERVICE_ID = "serviceId";
    public static final String KEY_SERVICE_INSTANCE_ID = "serviceInstanceId";
    public static final String KEY_SHOULD_NOTIFY_CARD_SERVICE_TO_INIT = "should_notify_card_service_to_init";
    public static final String KEY_START_LOADING = "start_load";
    public static final String KEY_STATE = "state";
    public static final String KEY_STATUS = "status";
    public static final String KEY_SUPPORTED_CARD_CATEGORY = "supported_card_category";
    public static final String KEY_SUPPORT_ENTRANCE = "support_entrance";
    public static final String KEY_THIS_TS = "this_ts";
    public static final String KEY_TOTAL_COUNT = "total_count";
    public static final String KEY_TO_VERSION = "to_version";
    public static final String KEY_TRACK = "milestoneMark";
    private static final String KEY_UPLOAD_TIME_STAMP = "upload_timestamp";
    public static final String KEY_VERSION = "version";
    private static final String TAG = "StatisticsTrackUtil";
    public static final StatisticsTrackUtil INSTANCE = new StatisticsTrackUtil();
    private static final InterfaceC0206ge dateFormat$delegate = a.b(new Function0<SimpleDateFormat>() { // from class: com.oplus.seedling.sdk.statistics.StatisticsTrackUtil$dateFormat$2
        @Override // kotlin.jvm.functions.Function0
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");
        }
    });
    private static final InterfaceC0206ge decimalInt4$delegate = a.b(new Function0<DecimalFormat>() { // from class: com.oplus.seedling.sdk.statistics.StatisticsTrackUtil$decimalInt4$2
        @Override // kotlin.jvm.functions.Function0
        public final DecimalFormat invoke() {
            return new DecimalFormat("0000");
        }
    });
    private static final InterfaceC0172f8 statisticsScope = AbstractC0200g8.a((c) com.pantanal.fundation.internal.thread.a.b.getValue());

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.statistics.StatisticsTrackUtil$delayTask$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.seedling.sdk.statistics.StatisticsTrackUtil$delayTask$1", f = "StatisticsTrackUtil.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Runnable $task;
        final /* synthetic */ long $timeOut;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Runnable runnable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timeOut = j;
            this.$task = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$timeOut, this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                b.b(obj);
                long j = this.$timeOut;
                this.label = 1;
                if (G8.a(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
            }
            this.$task.run();
            return Unit.a;
        }
    }

    private StatisticsTrackUtil() {
    }

    @JvmStatic
    public static final InterfaceC0066bd delayTask(long j, Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return kotlinx.coroutines.a.d(statisticsScope, null, new AnonymousClass1(j, task, null), 3);
    }

    @JvmStatic
    public static final String formatInt4(int i) {
        String str = INSTANCE.getDecimalInt4().format(Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(str, "decimalInt4.format(int)");
        return str;
    }

    private final SimpleDateFormat getDateFormat() {
        return (SimpleDateFormat) dateFormat$delegate.getValue();
    }

    @JvmStatic
    public static final String getDateText(long j) {
        String str = INSTANCE.getDateFormat().format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(Date(date))");
        return str;
    }

    private final DecimalFormat getDecimalInt4() {
        return (DecimalFormat) decimalInt4$delegate.getValue();
    }

    @JvmStatic
    public static final void uploadBusinessTrack(Context context, String eventId, Map<String, String> map, String logTag) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        try {
            objA = kotlinx.coroutines.a.d(statisticsScope, null, new StatisticsTrackUtil$uploadBusinessTrack$1$1(map, context, logTag, eventId, null), 3);
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.B("uploadBusinessTrack error, msg: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public static /* synthetic */ void uploadBusinessTrack$default(Context context, String str, Map map, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            str2 = BUSINESS_TAG;
        }
        uploadBusinessTrack(context, str, map, str2);
    }

    @JvmStatic
    public static final void uploadTechTrack(Context context, String eventId, Map<String, String> map, String logTag) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        try {
            objA = kotlinx.coroutines.a.d(statisticsScope, null, new StatisticsTrackUtil$uploadTechTrack$1$1(map, context, logTag, eventId, null), 3);
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.B("uploadTechTrack error, msg: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public static /* synthetic */ void uploadTechTrack$default(Context context, String str, Map map, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            str2 = EVENT_TAG;
        }
        uploadTechTrack(context, str, map, str2);
    }

    @JvmStatic
    public static final String getDateText(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = INSTANCE.getDateFormat().format(date);
        Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(date)");
        return str;
    }
}
