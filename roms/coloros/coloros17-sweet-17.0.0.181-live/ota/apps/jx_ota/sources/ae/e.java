package ae;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplusos.sau.aidl.AppUpdateInfo;
import com.oplusos.sau.aidl.DataresUpdateInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.oplusos.sau.aidl.b.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f245k;

    public e(g gVar) {
        this.f245k = gVar;
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, int i9, String str2) {
        a8.e.d("SauUpdateAgent", "in aar: callerPkgName=" + str + ", permission result= " + i9 + ", controlString=" + str2);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(DataTypeConstants.PAGE_VISIT);
        messageObtainMessage.obj = str;
        messageObtainMessage.arg1 = i9;
        try {
            messageObtainMessage.arg2 = Integer.parseInt(str2);
        } catch (Exception e3) {
            messageObtainMessage.arg2 = 0;
            a8.e.n("SauUpdateAgent", e3.getMessage() + ", " + str2);
        }
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b.a, android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // com.oplusos.sau.aidl.b
    public final void b(String str, long j2, long j3, long j4, int i9) {
        a8.e.d("SauUpdateAgent", "in aar: update download pkg=" + str + ",curentSize=" + j2 + ", totalSize=" + j3 + ", speed=" + j4 + ", status=" + i9);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
        messageObtainMessage.obj = str;
        Bundle bundle = new Bundle();
        bundle.putLong("currentSize", j2);
        bundle.putLong("totalSize", j3);
        bundle.putLong("speed", j4);
        bundle.putInt(ClientDataEntity.COL_STATUS, i9);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void c(String str, int i9) {
        a8.e.d("SauUpdateAgent", "in aar: busCode=" + str + ", result = " + i9);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(MspSdkCode.CODE_METHOD_CALL_EXCEPTION);
        messageObtainMessage.obj = str;
        messageObtainMessage.arg1 = i9;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void d(String str, int i9) {
        a8.e.d("SauUpdateAgent", "in aar: install pkg=" + str + ", result=" + i9);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(MspSdkCode.CODE_FAILED_GET_DOWNLOAD_INFO);
        messageObtainMessage.obj = str;
        messageObtainMessage.arg1 = i9;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, AppUpdateInfo appUpdateInfo) {
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(MspSdkCode.CODE_FAILED_VERIFIED_APK_FILE);
        messageObtainMessage.obj = appUpdateInfo;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void b(String str, int i9) {
        a8.e.d("SauUpdateAgent", "in aar: install busCode=" + str + ", result=" + i9);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(3013);
        messageObtainMessage.obj = str;
        messageObtainMessage.arg1 = i9;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, int i9) {
        a8.e.d("SauUpdateAgent", "in aar: packageName=" + str + ", result = " + i9);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(MspSdkCode.CODE_NO_NETWORK);
        messageObtainMessage.obj = str;
        messageObtainMessage.arg1 = i9;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, DataresUpdateInfo dataresUpdateInfo) {
        a8.e.d("SauUpdateAgent", "in aar: busCode=" + str + ", info=" + dataresUpdateInfo + ", info_flag=" + dataresUpdateInfo.f8370h);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(3014);
        messageObtainMessage.obj = dataresUpdateInfo;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, long j2, long j3, long j4, int i9) {
        a8.e.d("SauUpdateAgent", "in aar: update download busCode=" + str + ",curentSize=" + j2 + ", totalSize=" + j3 + ", speed=" + j4 + ", status=" + i9);
        Message messageObtainMessage = this.f245k.f250e.obtainMessage(MspSdkCode.CODE_REFLECT_EXCEPTION);
        messageObtainMessage.obj = str;
        Bundle bundle = new Bundle();
        bundle.putLong("currentSize", j2);
        bundle.putLong("totalSize", j3);
        bundle.putLong("speed", j4);
        bundle.putInt(ClientDataEntity.COL_STATUS, i9);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }
}
