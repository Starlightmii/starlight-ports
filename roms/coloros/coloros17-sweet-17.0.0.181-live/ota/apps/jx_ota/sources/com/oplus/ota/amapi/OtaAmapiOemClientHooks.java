package com.oplus.ota.amapi;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.l0;
import androidx.appcompat.app.n;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient;
import com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.w;
import com.heytap.nearx.tangramconfig.datasource.task.a;
import com.oplus.ota.shelf.g;
import fc.b;
import fc.d;
import fc.e;
import ic.f;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import n8.h;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class OtaAmapiOemClientHooks {
    private static final String DOWNLOAD_REASON_FAILED_PIECE_INFO_ERROR = "download_failed_piece_info_error";
    private static final String DOWNLOAD_REASON_FAILED_URL_ERROR = "download_failed_url_error";
    private static final String DOWNLOAD_REASON_FILE_DELETE = "file_delete";
    private static final String DOWNLOAD_REASON_HASH_NOT_MATCH = "hash_not_match";
    private static final String DOWNLOAD_REASON_INTERRUPTED_ERROR = "download_interrupted_error";
    private static final String DOWNLOAD_REASON_MD5_NOT_MATCH = "md5_not_match";
    private static final String DOWNLOAD_REASON_NO_SPACE = "no_space";
    private static final String DOWNLOAD_REASON_OPERATION_EXECUTION_ERROR = "download_operation_execution_error";
    private static final String DOWNLOAD_REASON_OTHER_FAILED = "other_failed";
    private static final String DOWNLOAD_REASON_ROAMING_CAN_NOT_DOWNLOAD = "Roaming_can_not_download";
    private static final String DOWNLOAD_REASON_SERVER_SUPPORT_CODE_ERROR = "download_server_support_code_error";
    private static final String DOWNLOAD_REASON_SIZE_NOT_MATCH = "size_not_match";
    private static final String DOWNLOAD_REASON_SIZE_NOT_MATCH_ERROR = "download_size_not_match_error";
    private static final String DOWNLOAD_REASON_UPDATE_DB_ERROR = "download_update_db_error";
    public static final int OEM_PREVENTED_AUTO_BATTERY_OR_GATE = 20225;
    public static final int OEM_PREVENTED_AUTO_BIGVERSION_MOBILE = 20229;
    public static final int OEM_PREVENTED_AUTO_BIGVERSION_WIFI = 20228;
    public static final int OEM_PREVENTED_AUTO_NO_PACKAGES = 20226;
    public static final int OEM_PREVENTED_AUTO_STORAGE = 20227;
    private static final Executor S_EXECUTOR = Executors.newSingleThreadExecutor(new a(3));

    private OtaAmapiOemClientHooks() {
    }

    private static SystemUpdate buildSystemUpdateForCreate(Context context) {
        return b.a(context.getApplicationContext());
    }

    private static void getSystemUpdateBestEffort(Context context, OemSystemUpdateClient oemSystemUpdateClient, String str, String str2) {
        try {
            SystemUpdate systemUpdate = (SystemUpdate) getUnchecked(oemSystemUpdateClient.getSystemUpdateFuture(GetSystemUpdateRequest.builder().setName(str).build()));
            StringBuilder sb2 = new StringBuilder("AMAPI: getSystemUpdate tag=");
            sb2.append(str2);
            sb2.append(" hasInstruction=");
            sb2.append(systemUpdate != null && systemUpdate.hasInstruction());
            l.c("OemSysUpdate/AMAPI", sb2.toString());
            if (systemUpdate != null) {
                e.a(context, systemUpdate, str2);
            }
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "getSystemUpdate: " + e3);
        }
    }

    public static void getSystemUpdateSyncOnWorkerThread(Context context) {
        if (shouldRunAmapiUucHooks(context)) {
            try {
                OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
                if (oemSystemUpdateClientA == null) {
                    return;
                }
                f fVar = f.f9938f;
                String str = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                getSystemUpdateBestEffort(context.getApplicationContext(), oemSystemUpdateClientA, str, "getSystemUpdate");
            } catch (Exception e3) {
                l.i("OemSysUpdate/AMAPI", "getSystemUpdateSyncOnWorkerThread: " + e3);
            }
        }
    }

    private static <T> T getUnchecked(d0 d0Var) {
        d0Var.getClass();
        try {
            return (T) w.c(d0Var);
        } catch (ExecutionException e3) {
            if (e3.getCause() instanceof Error) {
                throw new ExecutionError((Error) e3.getCause());
            }
            throw new UncheckedExecutionException(e3.getCause());
        }
    }

    public static boolean isUucDownloadBlocked(Context context, boolean z10) {
        if (!shouldRunAmapiUucHooks(context)) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
            if (oemSystemUpdateClientA == null) {
                return false;
            }
            f fVar = f.f9938f;
            String str = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            getSystemUpdateBestEffort(applicationContext, oemSystemUpdateClientA, str, "beforeStartDownload");
            Instruction.InstructionType instructionTypeD = e.d("amapi_uuc_download_instruction");
            if (instructionTypeD != null) {
                int i9 = d.f8915a[instructionTypeD.ordinal()];
                if (i9 == 1) {
                    l.g("OemSysUpdate/AMAPI", "isUucDownloadBlocked: UUC DOWNLOAD BLOCK, name=" + str);
                    return true;
                }
                if (i9 == 2 && z10) {
                    l.g("OemSysUpdate/AMAPI", "isUucDownloadBlocked: UUC USER_PROMPT, skip auto download, name=" + str);
                    return true;
                }
            }
            return false;
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "isUucDownloadBlocked: " + e3);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onDownloadFailed$5(int i9, String str) {
        try {
            OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
            if (oemSystemUpdateClientA == null) {
                return;
            }
            f fVar = f.f9938f;
            String str2 = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonTypeMapOtaDownloadFailCodeToPreventionType = mapOtaDownloadFailCodeToPreventionType(i9);
            if (TextUtils.isEmpty(str)) {
                str = oemDownloadFailReasonLabel(i9);
            }
            getUnchecked(oemSystemUpdateClientA.reportSystemUpdateDownloadPreventedFuture(ReportSystemUpdateDownloadPreventedRequest.builder().setName(str2).setReason(SystemUpdate.SystemUpdateState.PreventionReason.builder().setPreventionReasonType(preventionReasonTypeMapOtaDownloadFailCodeToPreventionType).setOemReasonCode(Integer.valueOf(i9)).setOemReasonDescription(str).build()).build()));
            l.c("OemSysUpdate/AMAPI", "reportSystemUpdateDownloadPrevented name=" + str2 + " type=" + preventionReasonTypeMapOtaDownloadFailCodeToPreventionType);
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "onDownloadFailed: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onDownloadFinishedSuccess$4() {
        try {
            OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
            if (oemSystemUpdateClientA == null) {
                return;
            }
            f fVar = f.f9938f;
            String str = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
            if (TextUtils.isEmpty(str)) {
                return;
            }
            getUnchecked(oemSystemUpdateClientA.reportSystemUpdateDownloadedFuture(ReportSystemUpdateDownloadedRequest.builder().setName(str).build()));
            l.c("OemSysUpdate/AMAPI", "reportSystemUpdateDownloaded name=" + str);
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "onDownloadFinishedSuccess: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onNewVersionDiscovered$2(Context context) {
        try {
            OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
            if (oemSystemUpdateClientA == null) {
                return;
            }
            SystemUpdate systemUpdateBuildSystemUpdateForCreate = buildSystemUpdateForCreate(context);
            if (systemUpdateBuildSystemUpdateForCreate == null) {
                l.i("OemSysUpdate/AMAPI", "onNewVersionDiscovered: no pending OTA name, skip createSystemUpdate");
                return;
            }
            l.g("OemSysUpdate/AMAPI", "AMAPI: createSystemUpdate ok name=" + ((SystemUpdate) getUnchecked(oemSystemUpdateClientA.createSystemUpdateFuture(CreateSystemUpdateRequest.builder().setSystemUpdate(systemUpdateBuildSystemUpdateForCreate).build()))).getName());
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "onNewVersionDiscovered: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onOtaAborted$6(String str) {
        try {
            OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
            if (oemSystemUpdateClientA == null) {
                return;
            }
            getUnchecked(oemSystemUpdateClientA.reportSystemUpdateAbortedFuture(ReportSystemUpdateAbortedRequest.builder().setName(str).setReason(SystemUpdate.SystemUpdateState.AbortReason.builder().setAbortReasonType(SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.NEWER_UPDATE_AVAILABLE).setOemReasonCode(0).setOemReasonDescription("A newer OTA is available; current session abandoned").build()).build()));
            l.c("OemSysUpdate/AMAPI", "reportSystemUpdateAborted (newer) name=" + str);
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "onOtaAbortedByNewerUpdate: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$refreshUucInstructionFromGetSystemUpdate$3(Context context) {
        try {
            OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
            if (oemSystemUpdateClientA == null) {
                l.c("OemSysUpdate/AMAPI", "AMAPI: refresh UUC skipped (client null)");
                return;
            }
            f fVar = f.f9938f;
            String str = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
            if (TextUtils.isEmpty(str)) {
                l.c("OemSysUpdate/AMAPI", "AMAPI: refresh UUC skipped (no pending update name)");
            } else {
                getSystemUpdateBestEffort(context.getApplicationContext(), oemSystemUpdateClientA, str, "getSystemUpdateProactive");
            }
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "refreshUucInstructionFromGetSystemUpdate: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportCurrentUpdateControlStateToAmapi$1(Context context, OemSystemUpdateClient oemSystemUpdateClient) {
        try {
            UpdateControlState.ControlState controlStateResolveTargetControlState = resolveTargetControlState(context);
            getUnchecked(oemSystemUpdateClient.updateUpdateControlStateFuture(UpdateUpdateControlStateRequest.builder().setUpdateControlState(UpdateControlState.builder().setControlState(controlStateResolveTargetControlState).build()).build()));
            l.c("OemSysUpdate/AMAPI", "AMAPI: updateUpdateControlState ok " + controlStateResolveTargetControlState);
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "updateUpdateControlState: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "OtaAmapi-OemClient");
        thread.setPriority(4);
        return thread;
    }

    private static SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType mapOtaDownloadFailCodeToPreventionType(int i9) {
        if (i9 == -3) {
            return SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_STORAGE;
        }
        return i9 == -1 ? SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.NETWORK_DISCONNECTED : SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.OEM_PREVENTION;
    }

    private static String oemDownloadFailReasonLabel(int i9) {
        if (i9 == -42) {
            return DOWNLOAD_REASON_ROAMING_CAN_NOT_DOWNLOAD;
        }
        if (i9 == -5) {
            return DOWNLOAD_REASON_MD5_NOT_MATCH;
        }
        if (i9 == -4) {
            return DOWNLOAD_REASON_SIZE_NOT_MATCH;
        }
        if (i9 == -3) {
            return DOWNLOAD_REASON_NO_SPACE;
        }
        if (i9 == -2) {
            return DOWNLOAD_REASON_FILE_DELETE;
        }
        if (i9 == -1) {
            return DOWNLOAD_REASON_OTHER_FAILED;
        }
        switch (i9) {
            case -33:
                return DOWNLOAD_REASON_FAILED_PIECE_INFO_ERROR;
            case -32:
                return DOWNLOAD_REASON_FAILED_URL_ERROR;
            case -31:
                return DOWNLOAD_REASON_UPDATE_DB_ERROR;
            case -30:
                return DOWNLOAD_REASON_SIZE_NOT_MATCH_ERROR;
            case -29:
                return DOWNLOAD_REASON_SERVER_SUPPORT_CODE_ERROR;
            default:
                switch (i9) {
                    case -17:
                        return DOWNLOAD_REASON_INTERRUPTED_ERROR;
                    case -16:
                        return DOWNLOAD_REASON_OPERATION_EXECUTION_ERROR;
                    case -15:
                        return DOWNLOAD_REASON_HASH_NOT_MATCH;
                    default:
                        return i9 > 0 ? DOWNLOAD_REASON_SERVER_SUPPORT_CODE_ERROR : DOWNLOAD_REASON_OTHER_FAILED;
                }
        }
    }

    public static void onDownloadFailed(Context context, int i9, String str) {
        if (shouldRunAmapiUucHooks(context)) {
            S_EXECUTOR.execute(new com.google.android.material.appbar.f(i9, str, 1));
        }
    }

    public static void onDownloadFinishedSuccess(Context context) {
        if (shouldRunAmapiUucHooks(context)) {
            S_EXECUTOR.execute(new com.coloros.operationmanual.sdk.b(4));
        }
    }

    public static void onNewVersionDiscovered(Context context) {
        if (shouldRunAmapiUucHooks(context)) {
            S_EXECUTOR.execute(new n(context, 4));
        }
    }

    public static void onOtaAborted(Context context, String str) {
        if (shouldRunAmapiUucHooks(context)) {
            S_EXECUTOR.execute(new androidx.view.b(str, 17));
        }
    }

    public static void refreshUucInstructionFromGetSystemUpdate(Context context) {
        if (shouldRunAmapiUucHooks(context)) {
            S_EXECUTOR.execute(new n(context, 5));
        }
    }

    public static void reportCurrentUpdateControlStateToAmapi(Context context, OemSystemUpdateClient oemSystemUpdateClient) {
        if (shouldRunAmapiUucHooks(context)) {
            S_EXECUTOR.execute(new l0(28, context.getApplicationContext(), oemSystemUpdateClient));
        }
    }

    public static void reportDownloadPreventedBeforeStart(Context context, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType, int i9, String str) {
        if (shouldRunAmapiUucHooks(context)) {
            try {
                OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
                if (oemSystemUpdateClientA == null) {
                    return;
                }
                f fVar = f.f9938f;
                String str2 = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                getUnchecked(oemSystemUpdateClientA.reportSystemUpdateDownloadPreventedFuture(ReportSystemUpdateDownloadPreventedRequest.builder().setName(str2).setReason(SystemUpdate.SystemUpdateState.PreventionReason.builder().setPreventionReasonType(preventionReasonType).setOemReasonCode(Integer.valueOf(i9)).setOemReasonDescription(str).build()).build()));
                l.c("OemSysUpdate/AMAPI", "reportDownloadPreventedBeforeStart name=" + str2 + " type=" + preventionReasonType + " code=" + i9);
            } catch (Exception e3) {
                l.i("OemSysUpdate/AMAPI", "reportDownloadPreventedBeforeStart: " + e3);
            }
        }
    }

    public static void reportSystemUpdateAppliedSyncOnWorkerThread(Context context) {
        if (shouldRunAmapiUucHooks(context)) {
            try {
                OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
                if (oemSystemUpdateClientA == null) {
                    return;
                }
                f fVar = f.f9938f;
                String str = fVar == null ? "" : (String) fVar.l(h.x(), "new_otaVersion");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                getUnchecked(oemSystemUpdateClientA.reportSystemUpdateAppliedFuture(ReportSystemUpdateAppliedRequest.builder().setName(str).build()));
                l.c("OemSysUpdate/AMAPI", "reportSystemUpdateApplied name=" + str);
            } catch (Exception e3) {
                l.i("OemSysUpdate/AMAPI", "reportSystemUpdateAppliedSyncOnWorkerThread: " + e3);
            }
        }
    }

    public static void reportSystemUpdateApplyPreventedSyncOnWorkerThread(Context context, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType, int i9, String str) {
        if (shouldRunAmapiUucHooks(context)) {
            try {
                OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
                if (oemSystemUpdateClientA == null) {
                    return;
                }
                f fVar = f.f9938f;
                String str2 = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                getUnchecked(oemSystemUpdateClientA.reportSystemUpdateApplyPreventedFuture(ReportSystemUpdateApplyPreventedRequest.builder().setName(str2).setReason(SystemUpdate.SystemUpdateState.PreventionReason.builder().setPreventionReasonType(preventionReasonType).setOemReasonCode(Integer.valueOf(i9)).setOemReasonDescription(str).build()).build()));
                l.c("OemSysUpdate/AMAPI", "reportSystemUpdateApplyPrevented name=" + str2 + " type=" + preventionReasonType);
            } catch (Exception e3) {
                l.i("OemSysUpdate/AMAPI", "reportSystemUpdateApplyPreventedSyncOnWorkerThread: " + e3);
            }
        }
    }

    public static void reportSystemUpdateDownloadingBeforeTransferSync(Context context) {
        if (shouldRunAmapiUucHooks(context)) {
            try {
                OemSystemUpdateClient oemSystemUpdateClientA = fc.a.a();
                if (oemSystemUpdateClientA == null) {
                    return;
                }
                f fVar = f.f9938f;
                String str = fVar != null ? (String) fVar.l("", "new_otaVersion") : "";
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                getUnchecked(oemSystemUpdateClientA.reportSystemUpdateDownloadingFuture(ReportSystemUpdateDownloadingRequest.builder().setName(str).build()));
                l.c("OemSysUpdate/AMAPI", "reportSystemUpdateDownloading name=" + str);
            } catch (Exception e3) {
                l.i("OemSysUpdate/AMAPI", "reportSystemUpdateDownloadingBeforeTransferSync: " + e3);
            }
        }
    }

    public static UpdateControlState.ControlState resolveTargetControlState(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                DevicePolicyManager devicePolicyManager = (DevicePolicyManager) applicationContext.getSystemService("device_policy");
                if (devicePolicyManager != null && devicePolicyManager.getSystemUpdatePolicy() != null) {
                    return UpdateControlState.ControlState.SYSTEM_UPDATE_POLICY_CONTROL;
                }
            } catch (Exception e3) {
                l.i("OemSysUpdate/AMAPI", "OtaAmapiDevicePolicyGate.isSystemUpdatePolicyActive: " + e3);
            }
        }
        return UpdateControlState.ControlState.UNIFIED_UPDATE_CONTROL;
    }

    public static boolean shouldRunAmapiUucHooks(Context context) {
        if (g.q()) {
            return false;
        }
        return fc.a.b(context);
    }
}
