package com.accountservice;

import android.content.Context;
import com.platform.usercenter.common.util.AcEnvUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class v implements me.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3024a;

    public v(Context context) {
        this.f3024a = context;
    }

    @Override // me.a
    public String extApp() {
        StringBuilder sbA = g.a("/");
        sbA.append(AcEnvUtil.getPkgVersionCode(this.f3024a));
        sbA.append("/");
        sbA.append(AcEnvUtil.getPkgName(this.f3024a));
        return sbA.toString();
    }

    @Override // me.a
    public String fromPkg(Context context) {
        return AcEnvUtil.getPkgName(this.f3024a);
    }

    @Override // me.a
    public int fromPkgVersion(Context context, String str) {
        return AcEnvUtil.getPkgVersionCode(this.f3024a);
    }

    @Override // me.a
    public String getAcPackage() {
        return d.a(this.f3024a);
    }

    @Override // me.a
    public int getAcVersion() {
        return d.b(this.f3024a);
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getApid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ Map getAppMap() {
        return null;
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getAuid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ Map getCommonHeader() {
        return null;
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getDuid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getGuid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getImei() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getImei1() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getMac() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getOuid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ int getPayVersion() {
        return 0;
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSerial() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSerialNum() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSerialNumberForUser() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSlot0Iccid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSlot0Imsi() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSlot0PhoneNum() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSlot1Iccid() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSlot1Imsi() {
        return "";
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getSlot1PhoneNum() {
        return "";
    }

    @Override // me.a
    public String getUcPackage() {
        return d.a(this.f3024a);
    }

    @Override // me.a
    public int getUcVersion() {
        return d.b(this.f3024a);
    }

    @Override // me.a
    public /* bridge */ /* synthetic */ String getWifiSsid() {
        return "";
    }

    @Override // me.a
    public String instantVerson() {
        return "";
    }

    @Override // me.a
    public String pushId() {
        return null;
    }

    @Override // me.a
    public String userDeviceID() {
        return null;
    }
}
