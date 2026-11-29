package com.google.android.managementapi.oemsystemupdate;

import com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse;
import com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest;
import com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedResponse;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/managementapi/oemsystemupdate/OemSystemUpdateHandler;", "", "onSystemUpdatesChanged", "Lcom/google/android/managementapi/oemsystemupdate/model/NotifySystemUpdatesChangedResponse;", "notifySystemUpdatesChangedRequest", "Lcom/google/android/managementapi/oemsystemupdate/model/NotifySystemUpdatesChangedRequest;", "listPendingSystemUpdates", "Lcom/google/android/managementapi/oemsystemupdate/model/ListPendingSystemUpdatesResponse;", "listPendingSystemUpdatesRequest", "Lcom/google/android/managementapi/oemsystemupdate/model/ListPendingSystemUpdatesRequest;", "getUpdateControlState", "Lcom/google/android/managementapi/oemsystemupdate/model/UpdateControlState;", "request", "Lcom/google/android/managementapi/oemsystemupdate/model/GetUpdateControlStateRequest;", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.oemsystemupdate_handler"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OemSystemUpdateHandler {
    UpdateControlState getUpdateControlState(GetUpdateControlStateRequest request);

    ListPendingSystemUpdatesResponse listPendingSystemUpdates(ListPendingSystemUpdatesRequest listPendingSystemUpdatesRequest);

    NotifySystemUpdatesChangedResponse onSystemUpdatesChanged(NotifySystemUpdatesChangedRequest notifySystemUpdatesChangedRequest);
}
