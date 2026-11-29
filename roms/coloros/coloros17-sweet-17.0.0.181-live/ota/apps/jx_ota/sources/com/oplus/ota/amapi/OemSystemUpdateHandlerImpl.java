package com.oplus.ota.amapi;

import android.text.TextUtils;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler;
import com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse;
import com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest;
import com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import com.google.common.collect.ImmutableList;
import com.oplus.ota.OTAApplication;
import dc.a;
import fc.b;
import fc.e;
import ic.f;
import n8.k;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class OemSystemUpdateHandlerImpl implements OemSystemUpdateHandler {
    private static final OemSystemUpdateHandlerImpl INSTANCE = new OemSystemUpdateHandlerImpl();

    private OemSystemUpdateHandlerImpl() {
    }

    public static OemSystemUpdateHandler asHandler() {
        return INSTANCE;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler
    public UpdateControlState getUpdateControlState(GetUpdateControlStateRequest getUpdateControlStateRequest) {
        OTAApplication oTAApplication = OTAApplication.f7930i;
        if (oTAApplication == null) {
            return UpdateControlState.builder().setControlState(UpdateControlState.ControlState.UNIFIED_UPDATE_CONTROL).build();
        }
        return UpdateControlState.builder().setControlState(OtaAmapiOemClientHooks.resolveTargetControlState(oTAApplication)).build();
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler
    public ListPendingSystemUpdatesResponse listPendingSystemUpdates(ListPendingSystemUpdatesRequest listPendingSystemUpdatesRequest) {
        SystemUpdate systemUpdateA;
        OTAApplication oTAApplication = OTAApplication.f7930i;
        if (oTAApplication == null || !OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(oTAApplication)) {
            return ListPendingSystemUpdatesResponse.builder().setSystemUpdates(ImmutableList.of()).build();
        }
        boolean zContains = false;
        try {
            f fVar = f.f9938f;
            if (fVar != null) {
                zContains = k.f11872h.contains(Integer.valueOf(fVar.e(0, "update_state")));
            }
        } catch (Exception unused) {
        }
        if (zContains && (systemUpdateA = b.a(OTAApplication.f7930i)) != null) {
            return ListPendingSystemUpdatesResponse.builder().setSystemUpdates(ImmutableList.of(systemUpdateA)).build();
        }
        return ListPendingSystemUpdatesResponse.builder().setSystemUpdates(ImmutableList.of()).build();
    }

    @Override // com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler
    public NotifySystemUpdatesChangedResponse onSystemUpdatesChanged(NotifySystemUpdatesChangedRequest notifySystemUpdatesChangedRequest) {
        OTAApplication oTAApplication;
        SystemUpdate systemUpdate;
        if (notifySystemUpdatesChangedRequest != null) {
            ImmutableList<SystemUpdate> systemUpdates = notifySystemUpdatesChangedRequest.getSystemUpdates();
            a.v(systemUpdates == null ? 0 : systemUpdates.size(), "HDL onSystemUpdatesChanged count=", "OemSysUpdate/AMAPI");
            if (systemUpdates != null && (oTAApplication = OTAApplication.f7930i) != null && OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(oTAApplication)) {
                OTAApplication oTAApplication2 = OTAApplication.f7930i;
                if (!systemUpdates.isEmpty()) {
                    f fVarV = f.v();
                    String strJ = fVarV != null ? fVarV.j("new_otaVersion", "") : "";
                    if (TextUtils.isEmpty(strJ)) {
                        systemUpdate = null;
                        break;
                    }
                    int i9 = 0;
                    while (true) {
                        if (i9 >= systemUpdates.size()) {
                            systemUpdate = null;
                            break;
                        }
                        systemUpdate = systemUpdates.get(i9);
                        if (systemUpdate != null && systemUpdate.hasInstruction() && strJ.equals(systemUpdate.getName())) {
                            break;
                        }
                        i9++;
                    }
                    if (systemUpdate == null) {
                        for (int i10 = 0; i10 < systemUpdates.size(); i10++) {
                            SystemUpdate systemUpdate2 = systemUpdates.get(i10);
                            if (systemUpdate2 != null && systemUpdate2.hasInstruction()) {
                                systemUpdate = systemUpdate2;
                                break;
                            }
                        }
                    }
                    if (systemUpdate != null) {
                        e.a(oTAApplication2, systemUpdate, "notify");
                    }
                }
            }
        } else {
            l.i("OemSysUpdate/AMAPI", "HDL onSystemUpdatesChanged: null request");
        }
        return NotifySystemUpdatesChangedResponse.builder().build();
    }
}
