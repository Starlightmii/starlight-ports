package com.oplus.ota.shelf;

import android.os.Bundle;
import android.os.Message;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends ICallObserver.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f8151a;

    public l(m mVar) {
        this.f8151a = mVar;
    }

    public final void a(int i9, Response response) {
        ArrayList<? extends Parcelable> parcelableArrayList = response.c.getParcelableArrayList("sotaRUSResult", RUSShelfInfo.class);
        n8.l.g("SotaRusUpdateManager", "mRusObserver sendMessage <" + i9 + "> rus info = " + parcelableArrayList);
        m mVar = this.f8151a;
        Message messageObtainMessage = mVar.f8153a.obtainMessage(i9);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("rusInfo", parcelableArrayList);
        messageObtainMessage.setData(bundle);
        mVar.f8153a.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.shelf.ICallObserver
    public final void onCallResult(Response response) {
        StringBuilder sb2 = new StringBuilder("RUSObserver onCallResult method = ");
        sb2.append(response.f8129a);
        sb2.append(", code = ");
        dc.a.r(sb2, response.f8130b, "SotaRusUpdateManager");
        String str = response.f8129a;
        str.getClass();
        switch (str) {
            case "sotaNotifyRUSUpdate":
                this.f8151a.f8153a.sendEmptyMessage(12023);
                break;
            case "sotaRusInstall":
                a(12020, response);
                break;
            case "sotaQueryRUSInfos":
                a(12026, response);
                break;
            default:
                n8.l.i("SotaRusUpdateManager", "error state");
                break;
        }
    }
}
