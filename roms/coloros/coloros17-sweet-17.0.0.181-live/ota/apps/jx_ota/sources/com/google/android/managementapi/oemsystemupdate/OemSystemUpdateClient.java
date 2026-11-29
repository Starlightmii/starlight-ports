package com.google.android.managementapi.oemsystemupdate;

import com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingResponse;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest;
import com.google.common.util.concurrent.d0;
import kotlin.Metadata;
import kotlin.coroutines.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0004\u001a\u00020\u000fH'J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0004\u001a\u00020\u0014H'J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\u0006\u0010\u0004\u001a\u00020\u0019H'J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u001eH§@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\b2\u0006\u0010\u0004\u001a\u00020\u001eH'J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020#H§@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\b2\u0006\u0010\u0004\u001a\u00020#H'J\u0016\u0010&\u001a\u00020'2\u0006\u0010\u0004\u001a\u00020(H§@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\b2\u0006\u0010\u0004\u001a\u00020(H'J\u0016\u0010+\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020-H§@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\b2\u0006\u0010\u0004\u001a\u00020-H'J\u0016\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u000202H§@¢\u0006\u0002\u00103J\u0016\u00104\u001a\b\u0012\u0004\u0012\u0002010\b2\u0006\u0010\u0004\u001a\u000202H'J\u0016\u00105\u001a\u0002062\u0006\u0010\u0004\u001a\u000207H§@¢\u0006\u0002\u00108J\u0016\u00109\u001a\b\u0012\u0004\u0012\u0002060\b2\u0006\u0010\u0004\u001a\u000207H'J\u0016\u0010:\u001a\u00020;2\u0006\u0010\u0004\u001a\u00020<H§@¢\u0006\u0002\u0010=J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\b2\u0006\u0010\u0004\u001a\u00020<H'J\u0016\u0010?\u001a\u00020@2\u0006\u0010\u0004\u001a\u00020AH§@¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020@0\b2\u0006\u0010\u0004\u001a\u00020AH'J\u0016\u0010D\u001a\u00020@2\u0006\u0010\u0004\u001a\u00020EH§@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020@0\b2\u0006\u0010\u0004\u001a\u00020EH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006HÀ\u0006\u0001"}, d2 = {"Lcom/google/android/managementapi/oemsystemupdate/OemSystemUpdateClient;", "", "createSystemUpdate", "Lcom/google/android/managementapi/oemsystemupdate/model/SystemUpdate;", "request", "Lcom/google/android/managementapi/oemsystemupdate/model/CreateSystemUpdateRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/CreateSystemUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSystemUpdateFuture", "Lcom/google/common/util/concurrent/ListenableFuture;", "listSystemUpdates", "Lcom/google/android/managementapi/oemsystemupdate/model/ListSystemUpdatesResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ListSystemUpdatesRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ListSystemUpdatesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listSystemUpdatesFuture", "getSystemUpdate", "Lcom/google/android/managementapi/oemsystemupdate/model/GetSystemUpdateRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/GetSystemUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSystemUpdateFuture", "reportSystemUpdateDownloading", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadingResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadingRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateDownloadingFuture", "reportSystemUpdateDownloaded", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadedResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadedRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadedRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateDownloadedFuture", "reportSystemUpdateApplied", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAppliedResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAppliedRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAppliedRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateAppliedFuture", "reportSystemUpdateAborted", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAbortedResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAbortedRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAbortedRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateAbortedFuture", "reportSystemUpdateDownloadingWithOverride", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadingWithOverrideResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadingWithOverrideRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadingWithOverrideRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateDownloadingWithOverrideFuture", "reportSystemUpdateDownloadedWithOverride", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadedWithOverrideResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadedWithOverrideRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadedWithOverrideRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateDownloadedWithOverrideFuture", "reportSystemUpdateAppliedWithOverride", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAppliedWithOverrideResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAppliedWithOverrideRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateAppliedWithOverrideRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateAppliedWithOverrideFuture", "reportSystemUpdateDownloadPrevented", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadPreventedResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadPreventedRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateDownloadPreventedRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateDownloadPreventedFuture", "reportSystemUpdateApplyPrevented", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateApplyPreventedResponse;", "Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateApplyPreventedRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/ReportSystemUpdateApplyPreventedRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportSystemUpdateApplyPreventedFuture", "updateUpdateControlState", "Lcom/google/android/managementapi/oemsystemupdate/model/UpdateControlState;", "Lcom/google/android/managementapi/oemsystemupdate/model/UpdateUpdateControlStateRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/UpdateUpdateControlStateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUpdateControlStateFuture", "getUpdateControlState", "Lcom/google/android/managementapi/oemsystemupdate/model/GetUpdateControlStateRequest;", "(Lcom/google/android/managementapi/oemsystemupdate/model/GetUpdateControlStateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdateControlStateFuture", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.oemsystemupdate_client"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OemSystemUpdateClient {
    Object createSystemUpdate(CreateSystemUpdateRequest createSystemUpdateRequest, c<? super SystemUpdate> cVar);

    d0 createSystemUpdateFuture(CreateSystemUpdateRequest createSystemUpdateRequest);

    Object getSystemUpdate(GetSystemUpdateRequest getSystemUpdateRequest, c<? super SystemUpdate> cVar);

    d0 getSystemUpdateFuture(GetSystemUpdateRequest getSystemUpdateRequest);

    Object getUpdateControlState(GetUpdateControlStateRequest getUpdateControlStateRequest, c<? super UpdateControlState> cVar);

    d0 getUpdateControlStateFuture(GetUpdateControlStateRequest getUpdateControlStateRequest);

    Object listSystemUpdates(ListSystemUpdatesRequest listSystemUpdatesRequest, c<? super ListSystemUpdatesResponse> cVar);

    d0 listSystemUpdatesFuture(ListSystemUpdatesRequest listSystemUpdatesRequest);

    Object reportSystemUpdateAborted(ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest, c<? super ReportSystemUpdateAbortedResponse> cVar);

    d0 reportSystemUpdateAbortedFuture(ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest);

    Object reportSystemUpdateApplied(ReportSystemUpdateAppliedRequest reportSystemUpdateAppliedRequest, c<? super ReportSystemUpdateAppliedResponse> cVar);

    d0 reportSystemUpdateAppliedFuture(ReportSystemUpdateAppliedRequest reportSystemUpdateAppliedRequest);

    Object reportSystemUpdateAppliedWithOverride(ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest, c<? super ReportSystemUpdateAppliedWithOverrideResponse> cVar);

    d0 reportSystemUpdateAppliedWithOverrideFuture(ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest);

    Object reportSystemUpdateApplyPrevented(ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest, c<? super ReportSystemUpdateApplyPreventedResponse> cVar);

    d0 reportSystemUpdateApplyPreventedFuture(ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest);

    Object reportSystemUpdateDownloadPrevented(ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest, c<? super ReportSystemUpdateDownloadPreventedResponse> cVar);

    d0 reportSystemUpdateDownloadPreventedFuture(ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest);

    Object reportSystemUpdateDownloaded(ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest, c<? super ReportSystemUpdateDownloadedResponse> cVar);

    d0 reportSystemUpdateDownloadedFuture(ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest);

    Object reportSystemUpdateDownloadedWithOverride(ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest, c<? super ReportSystemUpdateDownloadedWithOverrideResponse> cVar);

    d0 reportSystemUpdateDownloadedWithOverrideFuture(ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest);

    Object reportSystemUpdateDownloading(ReportSystemUpdateDownloadingRequest reportSystemUpdateDownloadingRequest, c<? super ReportSystemUpdateDownloadingResponse> cVar);

    d0 reportSystemUpdateDownloadingFuture(ReportSystemUpdateDownloadingRequest reportSystemUpdateDownloadingRequest);

    Object reportSystemUpdateDownloadingWithOverride(ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest, c<? super ReportSystemUpdateDownloadingWithOverrideResponse> cVar);

    d0 reportSystemUpdateDownloadingWithOverrideFuture(ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest);

    Object updateUpdateControlState(UpdateUpdateControlStateRequest updateUpdateControlStateRequest, c<? super UpdateControlState> cVar);

    d0 updateUpdateControlStateFuture(UpdateUpdateControlStateRequest updateUpdateControlStateRequest);
}
