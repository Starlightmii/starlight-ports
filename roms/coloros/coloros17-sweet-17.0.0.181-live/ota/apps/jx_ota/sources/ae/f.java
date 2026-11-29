package ae;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.widget.Toast;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.sau.common.R$string;
import com.oplusos.sau.aidl.AppUpdateInfo;
import com.oplusos.sau.aidl.DataresUpdateInfo;
import fa.j;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f246a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Looper looper) {
        super(looper);
        this.f246a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x039a  */
    /* JADX WARN: Code duplicated, block: B:193:0x03be  */
    /* JADX WARN: Code duplicated, block: B:195:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:198:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:201:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:202:0x03dc  */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x008e. Please report as an issue. */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String str;
        AppUpdateInfo appUpdateInfo;
        boolean z10;
        AppUpdateInfo appUpdateInfo2;
        int i9;
        AppUpdateInfo appUpdateInfo3;
        ce.a aVar;
        String str2;
        int i10;
        int i11;
        int i12;
        int i13;
        if (message == null) {
            a8.e.n("SauUpdateAgent", "message is null");
        }
        StringBuilder sbA = w.a("msg=");
        sbA.append((String) com.oplusos.sau.common.utils.a.d.get(Integer.valueOf(message.what)));
        a8.e.g("SauUpdateAgent", sbA.toString());
        int i14 = message.what;
        g gVar = this.f246a;
        if (i14 != 1002) {
            gVar.b();
        }
        com.oplusos.sau.aidl.a aVar2 = gVar.f249b;
        if (aVar2 == null && 1002 != (i12 = message.what) && 1001 != i12 && 1005 != i12) {
            a8.e.g("SauUpdateAgent", "service is null, will binder");
            int i15 = gVar.f254i;
            if (i15 >= 10) {
                a8.e.n("SauUpdateAgent", "request time out");
                if ((message.obj instanceof String) && (i13 = message.what) != 2006 && i13 != 3003) {
                    switch (i13) {
                    }
                }
                gVar.f254i = 0;
                return;
            }
            gVar.f254i = i15 + 1;
            sendEmptyMessage(DataTypeConstants.USER_ACTION);
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.what = message.what;
            messageObtainMessage.obj = message.obj;
            messageObtainMessage.arg1 = message.arg1;
            messageObtainMessage.arg2 = message.arg2;
            Bundle data = message.getData();
            if (data != null) {
                messageObtainMessage.setData(data);
            }
            sendMessageDelayed(messageObtainMessage, 500L);
            return;
        }
        if (aVar2 == null && 1001 != (i11 = message.what) && 1005 != i11) {
            a8.e.n("SauUpdateAgent", "service is null");
            return;
        }
        int i16 = gVar.f258m;
        if (i16 == -1 && (i10 = message.what) != 1002 && i10 != 1001 && i10 != 1003 && i10 != 1005 && gVar.f255j < 6) {
            a8.e.g("SauUpdateAgent", "permission check has not finish, try latter");
            gVar.f255j++;
            Message messageObtainMessage2 = obtainMessage();
            messageObtainMessage2.what = message.what;
            messageObtainMessage2.obj = message.obj;
            messageObtainMessage2.arg1 = message.arg1;
            messageObtainMessage2.arg2 = message.arg2;
            Bundle data2 = message.getData();
            if (data2 != null) {
                messageObtainMessage2.setData(data2);
            }
            sendMessageDelayed(messageObtainMessage2, 500L);
            return;
        }
        int i17 = message.what;
        switch (i17) {
            case DataTypeConstants.USER_ACTION /* 1001 */:
                Intent intent = new Intent(com.oplusos.sau.common.utils.a.f8395a);
                Intent intent2 = new Intent("com.oplusos.sau.app_update");
                intent.setPackage(com.oplusos.sau.common.utils.a.c);
                intent2.setPackage("com.oplus.sau");
                List<ResolveInfo> listQueryIntentServices = gVar.f248a.getPackageManager().queryIntentServices(intent, 0);
                Context context = gVar.f248a;
                List<ResolveInfo> listQueryIntentServices2 = context.getPackageManager().queryIntentServices(intent2, 0);
                d dVar = gVar.f259n;
                if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                    Log.w("SauUpdateAgent", "is old sauBinderservice");
                    context.bindService(intent, dVar, 1);
                    break;
                } else if (listQueryIntentServices2 != null && listQueryIntentServices2.size() > 0) {
                    Log.w("SauUpdateAgent", "is new sauBinderservice ,reset description");
                    com.oplusos.sau.aidl.a.AbstractBinderC0016a.b();
                    com.oplusos.sau.aidl.b.a.b();
                    context.bindService(intent2, dVar, 1);
                    break;
                }
                break;
            case 1002:
                Context context2 = gVar.f248a;
                if (aVar2 != null) {
                    try {
                        aVar2.a(context2.getPackageName(), gVar.f260o);
                    } catch (Exception e3) {
                        StringBuilder sbA2 = w.a("some thing error--");
                        sbA2.append(e3.getMessage());
                        a8.e.n("SauUpdateAgent", sbA2.toString());
                    }
                    try {
                        context2.unbindService(gVar.f259n);
                    } catch (Exception e10) {
                        StringBuilder sbA3 = w.a("unbind service error--");
                        sbA3.append(e10.getMessage());
                        a8.e.n("SauUpdateAgent", sbA3.toString());
                    }
                    gVar.f249b = null;
                    gVar.c = false;
                } else {
                    Log.w("SauUpdateAgent", "service is null, when unbind, only return");
                }
                break;
            case DataTypeConstants.PAGE_VISIT /* 1003 */:
                Object obj = message.obj;
                if (obj instanceof String) {
                    int i18 = message.arg1;
                    int i19 = message.arg2;
                    if (((String) obj).equals(gVar.f248a.getPackageName())) {
                        gVar.f258m = i18;
                        a8.e.f170e = (i19 & 2) != 0;
                    }
                }
                break;
            case DataTypeConstants.EXCEPTION /* 1004 */:
                if (aVar2 == null) {
                    a8.e.d("SauUpdateAgent", "mSauUpdateService is null");
                } else {
                    try {
                        String packageName = gVar.f248a.getPackageName();
                        e eVar = gVar.f260o;
                        aVar2.b(packageName, eVar);
                        a8.e.d("SauUpdateAgent", "resetObserver : " + eVar);
                    } catch (Exception e11) {
                        StringBuilder sbA4 = w.a("The exception is ");
                        sbA4.append(e11.getMessage());
                        a8.e.d("SauUpdateAgent", sbA4.toString());
                        return;
                    }
                }
                break;
            case DataTypeConstants.SPECIAL_APP_START /* 1005 */:
                int i20 = gVar.f257l;
                Context context3 = gVar.f248a;
                try {
                    gVar.f249b = com.oplusos.sau.aidl.a.AbstractBinderC0016a.a((IBinder) message.obj);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(context3.getPackageName());
                    sb2.append(" observer stub ");
                    e eVar2 = gVar.f260o;
                    sb2.append(eVar2);
                    a8.e.d("SauUpdateAgent", sb2.toString());
                    gVar.f249b.b(context3.getPackageName(), eVar2);
                    a8.e.d("SauUpdateAgent", "request check permission tid:" + Thread.currentThread().getId());
                    Log.i("SauUpdateAgent", context3.getPackageName() + ", aarVersion=" + i20);
                    gVar.b();
                    gVar.f249b.c(context3.getPackageName(), gVar.f256k, i20);
                } catch (Exception e12) {
                    StringBuilder sbA5 = w.a("register observer failed:");
                    sbA5.append(e12.getMessage());
                    Log.e("SauAar", "SauUpdateAgent: " + sbA5.toString());
                    return;
                }
                break;
            default:
                switch (i17) {
                    case MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP /* 2001 */:
                        Object obj2 = message.obj;
                        if (obj2 instanceof String) {
                            String str3 = (String) obj2;
                            int i21 = message.arg1;
                            if (i16 != 0) {
                                try {
                                    Log.i("SauUpdateAgent", "request pkg " + str3 + ", flag=" + i21);
                                    com.oplusos.sau.aidl.a aVar3 = gVar.f249b;
                                    if (aVar3 == null) {
                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                    } else {
                                        aVar3.e(gVar.f248a.getPackageName(), str3, i21);
                                    }
                                } catch (RemoteException e13) {
                                    StringBuilder sbA6 = w.a("the errorInfo is ");
                                    sbA6.append(e13.getMessage());
                                    Log.i("SauUpdateAgent", sbA6.toString());
                                    return;
                                }
                                break;
                            }
                        }
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION /* 2002 */:
                        Object obj3 = message.obj;
                        if (obj3 instanceof String) {
                            String str4 = (String) obj3;
                            int i22 = message.arg1 | Integer.MIN_VALUE;
                            if (i16 != 0) {
                                try {
                                    if (aVar2 == null) {
                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                    } else {
                                        aVar2.d(gVar.f248a.getPackageName(), str4, i22);
                                    }
                                } catch (RemoteException e14) {
                                    g.a(e14);
                                    return;
                                }
                                break;
                            }
                        }
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME /* 2003 */:
                        Object obj4 = message.obj;
                        if (obj4 instanceof String) {
                            String str5 = (String) obj4;
                            if (i16 != 0) {
                                try {
                                    if (aVar2 == null) {
                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                    } else {
                                        aVar2.c(gVar.f248a.getPackageName(), str5);
                                    }
                                } catch (RemoteException e15) {
                                    g.a(e15);
                                    return;
                                }
                                break;
                            }
                        }
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL /* 2004 */:
                        Object obj5 = message.obj;
                        if (obj5 instanceof String) {
                            String str6 = (String) obj5;
                            if (i16 != 0) {
                                try {
                                    if (aVar2 == null) {
                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                    } else {
                                        aVar2.e(gVar.f248a.getPackageName(), str6);
                                    }
                                } catch (RemoteException e16) {
                                    g.a(e16);
                                    return;
                                }
                                break;
                            }
                        }
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP /* 2005 */:
                        Object obj6 = message.obj;
                        if (obj6 instanceof String) {
                            String str7 = (String) obj6;
                            int i23 = message.arg1;
                            if (i16 != 0) {
                                try {
                                    if (aVar2 == null) {
                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                    } else {
                                        aVar2.f(gVar.f248a.getPackageName(), str7, i23);
                                    }
                                } catch (RemoteException e17) {
                                    g.a(e17);
                                    return;
                                }
                                break;
                            }
                        }
                        break;
                    case MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK /* 2006 */:
                        Object obj7 = message.obj;
                        if (obj7 instanceof String) {
                            String str8 = (String) obj7;
                            if (i16 != 0) {
                                try {
                                    if (aVar2 == null) {
                                        Log.i("SauUpdateAgent", "SauUpdateService is null");
                                    } else {
                                        aVar2.f(gVar.f248a.getPackageName(), str8);
                                    }
                                } catch (RemoteException e18) {
                                    g.a(e18);
                                    return;
                                }
                                break;
                            }
                        }
                        break;
                    default:
                        switch (i17) {
                            case 2011:
                                Object obj8 = message.obj;
                                if (obj8 instanceof String) {
                                    String str9 = (String) obj8;
                                    int i24 = message.arg1;
                                    if (i16 != 0) {
                                        try {
                                            a8.e.d("SauUpdateAgent", "request bucode  " + str9 + ", flag=" + i24);
                                            com.oplusos.sau.aidl.a aVar4 = gVar.f249b;
                                            if (aVar4 == null) {
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                            } else {
                                                aVar4.a(gVar.f248a.getPackageName(), str9, i24);
                                            }
                                        } catch (RemoteException e19) {
                                            g.a(e19);
                                            return;
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 2012:
                                Object obj9 = message.obj;
                                if (obj9 instanceof String) {
                                    String str10 = (String) obj9;
                                    int i25 = message.arg1;
                                    if (i16 != 0) {
                                        try {
                                            if (aVar2 == null) {
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                            } else {
                                                aVar2.b(gVar.f248a.getPackageName(), str10, i25);
                                            }
                                        } catch (RemoteException e20) {
                                            g.a(e20);
                                            return;
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 2013:
                                Object obj10 = message.obj;
                                if (obj10 instanceof String) {
                                    String str11 = (String) obj10;
                                    if (i16 != 0) {
                                        try {
                                            if (aVar2 == null) {
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                            } else {
                                                aVar2.d(gVar.f248a.getPackageName(), str11);
                                            }
                                        } catch (RemoteException e21) {
                                            g.a(e21);
                                            return;
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 2014:
                                Object obj11 = message.obj;
                                if (obj11 instanceof String) {
                                    String str12 = (String) obj11;
                                    if (i16 != 0) {
                                        try {
                                            if (aVar2 == null) {
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                            } else {
                                                aVar2.a(gVar.f248a.getPackageName(), str12);
                                            }
                                        } catch (RemoteException e22) {
                                            g.a(e22);
                                            return;
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 2015:
                                Object obj12 = message.obj;
                                if (obj12 instanceof String) {
                                    String str13 = (String) obj12;
                                    int i26 = message.arg1;
                                    if (i16 != 0) {
                                        try {
                                            if (aVar2 == null) {
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                            } else {
                                                aVar2.g(gVar.f248a.getPackageName(), str13, i26);
                                            }
                                        } catch (RemoteException e23) {
                                            g.a(e23);
                                            return;
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 2016:
                                Object obj13 = message.obj;
                                if (obj13 instanceof String) {
                                    String str14 = (String) obj13;
                                    if (i16 != 0) {
                                        try {
                                            if (aVar2 == null) {
                                                Log.i("SauUpdateAgent", "SauUpdateService is null");
                                            } else {
                                                aVar2.b(gVar.f248a.getPackageName(), str14);
                                            }
                                        } catch (RemoteException e24) {
                                            g.a(e24);
                                            return;
                                        }
                                        break;
                                    }
                                }
                                break;
                            default:
                                switch (i17) {
                                    case MspSdkCode.CODE_NO_NETWORK /* 3001 */:
                                        Object obj14 = message.obj;
                                        if (obj14 instanceof String) {
                                            String str15 = (String) obj14;
                                            int i27 = message.arg1;
                                            j jVar = gVar.d;
                                            if (jVar != null) {
                                                ce.a aVar5 = (ce.a) ((WeakReference) jVar.f8911b).get();
                                                if (aVar5 == null || (str = aVar5.f2941h) == null) {
                                                    if (aVar5 != null) {
                                                        a8.e.n("SauSelfUpdateAgent", "some thing error, set observer to null");
                                                        aVar5.c.d = null;
                                                    }
                                                    a8.e.n("SauSelfUpdateAgent", "agent == null");
                                                } else if (!str.equals(str15)) {
                                                    a8.e.d("SauSelfUpdateAgent", androidx.view.e.m("packageName=", str15, ", target=", str, ", mismatch only return"));
                                                } else {
                                                    g gVar2 = aVar5.c;
                                                    w1.f fVar = aVar5.f2936a;
                                                    if (i27 == 1) {
                                                        AppUpdateInfo appUpdateInfo4 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                        ArrayMap arrayMap = gVar2.f251f;
                                                        if (((appUpdateInfo4 != null && appUpdateInfo4.f8355b == 2) || ((appUpdateInfo = (AppUpdateInfo) arrayMap.get(str)) != null && appUpdateInfo.f8355b == 1)) && (appUpdateInfo3 = (AppUpdateInfo) arrayMap.get(str)) != null && appUpdateInfo3.c == 1) {
                                                            a8.e.g("SauSelfUpdateAgent", "not allow to pop");
                                                            if (fVar != null) {
                                                                AppUpdateInfo appUpdateInfo5 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                                fVar.b(i27, appUpdateInfo5 != null ? appUpdateInfo5.f8354a : -1, aVar5.f2943j);
                                                            }
                                                            gVar2.d = null;
                                                            break;
                                                        } else {
                                                            SharedPreferences sharedPreferences = aVar5.f2937b.getSharedPreferences("sau_aar_update_dialog_record", 0);
                                                            int i28 = sharedPreferences.getInt("sp_last_pop_update_dialog", 0) + 1;
                                                            if (aVar5.f2938e == 0) {
                                                                if (aVar5.a()) {
                                                                    aVar5.f2938e = 2;
                                                                } else {
                                                                    aVar5.f2938e = 1;
                                                                }
                                                            }
                                                            if (i28 < aVar5.f2938e) {
                                                                sharedPreferences.edit().putInt("sp_last_pop_update_dialog", i28).apply();
                                                                if (fVar != null) {
                                                                    AppUpdateInfo appUpdateInfo6 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                                    fVar.b(i27, appUpdateInfo6 != null ? appUpdateInfo6.f8354a : -1, aVar5.f2943j);
                                                                }
                                                                gVar2.d = null;
                                                                a8.e.d("SauSelfUpdateAgent", "lastPop < threshold ,not pop");
                                                                break;
                                                            } else {
                                                                sharedPreferences.edit().putInt("sp_last_pop_update_dialog", 0).apply();
                                                                a8.e.d("SauSelfUpdateAgent", " pop times set to 0");
                                                                AppUpdateInfo appUpdateInfo7 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                                if (appUpdateInfo7 == null || (!((i9 = appUpdateInfo7.f8356e) == 8 || i9 == 32) || (appUpdateInfo7.f8357f & 8) == 0)) {
                                                                    AppUpdateInfo appUpdateInfo8 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                                    if ((appUpdateInfo8 != null ? appUpdateInfo8.f8356e : -1) != -1) {
                                                                        AppUpdateInfo appUpdateInfo9 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                                        if ((appUpdateInfo9 != null ? appUpdateInfo9.f8356e : -1) == 32) {
                                                                            AppUpdateInfo appUpdateInfo10 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                                            z10 = (appUpdateInfo10 == null || (appUpdateInfo10.f8357f & 8) == 0) ? false : true ? false : true;
                                                                        }
                                                                    }
                                                                    if (z10) {
                                                                        AppUpdateInfo appUpdateInfo11 = (AppUpdateInfo) aVar5.c.f251f.get(aVar5.f2941h);
                                                                        if ((appUpdateInfo11 == null || (appUpdateInfo11.f8357f & 2) == 0) ? false : true) {
                                                                            a8.e.d("SauSelfUpdateAgent", "package is before download and has notwork connected");
                                                                            jVar.t(0);
                                                                        } else {
                                                                            appUpdateInfo2 = (AppUpdateInfo) aVar5.c.f251f.get(aVar5.f2941h);
                                                                            if (appUpdateInfo2 != null ? (appUpdateInfo2.f8357f & 2) != 0 : false) {
                                                                                a8.e.g("SauSelfUpdateAgent", str.concat(" is downloading"));
                                                                            } else {
                                                                                a8.e.g("SauSelfUpdateAgent", "has no network");
                                                                            }
                                                                        }
                                                                    } else {
                                                                        appUpdateInfo2 = (AppUpdateInfo) aVar5.c.f251f.get(aVar5.f2941h);
                                                                        if (appUpdateInfo2 != null) {
                                                                        }
                                                                        if (appUpdateInfo2 != null ? (appUpdateInfo2.f8357f & 2) != 0 : false) {
                                                                            a8.e.g("SauSelfUpdateAgent", "has no network");
                                                                        } else {
                                                                            a8.e.g("SauSelfUpdateAgent", str.concat(" is downloading"));
                                                                        }
                                                                    }
                                                                } else {
                                                                    a8.e.d("SauSelfUpdateAgent", "package has finishDownload");
                                                                    jVar.t(1);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        a8.e.g("SauSelfUpdateAgent", "no new update version");
                                                    }
                                                    a8.e.d("SauSelfUpdateAgent", "action = " + fVar);
                                                    if (fVar != null) {
                                                        AppUpdateInfo appUpdateInfo12 = (AppUpdateInfo) gVar2.f251f.get(str);
                                                        fVar.b(i27, appUpdateInfo12 != null ? appUpdateInfo12.f8354a : -1, aVar5.f2943j);
                                                    }
                                                    if (!aVar5.f2943j) {
                                                        gVar2.d = null;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case MspSdkCode.CODE_REFUSE_GUIDE /* 3002 */:
                                        Object obj15 = message.obj;
                                        if (obj15 instanceof String) {
                                            String str16 = (String) obj15;
                                            Bundle data3 = message.getData();
                                            if (data3 != null) {
                                                long j2 = data3.getLong("currentSize");
                                                long j3 = data3.getLong("totalSize");
                                                long j4 = data3.getLong("speed");
                                                int i29 = data3.getInt(ClientDataEntity.COL_STATUS);
                                                AppUpdateInfo appUpdateInfo13 = (AppUpdateInfo) gVar.f251f.get(str16);
                                                if (appUpdateInfo13 != null) {
                                                    appUpdateInfo13.f8359h = j2;
                                                    appUpdateInfo13.f8361j = j4;
                                                    appUpdateInfo13.f8356e = i29;
                                                }
                                                j jVar2 = gVar.d;
                                                if (jVar2 != null && (aVar = (ce.a) ((WeakReference) jVar2.f8911b).get()) != null && (str2 = aVar.f2941h) != null && str2.equals(str16) && aVar.f2939f && j2 != -1 && j2 != 0 && j2 == j3) {
                                                    aVar.c.d = null;
                                                    EntryActivity entryActivity = aVar.f2937b;
                                                    if (entryActivity != null) {
                                                        entryActivity.finish();
                                                        Toast.makeText(entryActivity, R$string.sau_dialog_upgrade_installing, 0).show();
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case MspSdkCode.CODE_FAILED_GET_DOWNLOAD_INFO /* 3003 */:
                                        Object obj16 = message.obj;
                                        if (obj16 instanceof String) {
                                            gVar.f251f.remove((String) obj16);
                                        }
                                        break;
                                    case MspSdkCode.CODE_FAILED_VERIFIED_APK_FILE /* 3004 */:
                                        Object obj17 = message.obj;
                                        if (obj17 instanceof AppUpdateInfo) {
                                            AppUpdateInfo appUpdateInfo14 = (AppUpdateInfo) obj17;
                                            AppUpdateInfo appUpdateInfo15 = new AppUpdateInfo();
                                            appUpdateInfo15.f8356e = -1;
                                            String str17 = appUpdateInfo14.f8362p;
                                            appUpdateInfo15.f8362p = str17;
                                            appUpdateInfo15.f8354a = appUpdateInfo14.f8354a;
                                            appUpdateInfo15.f8363r = appUpdateInfo14.f8363r;
                                            appUpdateInfo15.f8364s = appUpdateInfo14.f8364s;
                                            appUpdateInfo15.f8359h = appUpdateInfo14.f8359h;
                                            appUpdateInfo15.f8360i = appUpdateInfo14.f8360i;
                                            appUpdateInfo15.f8361j = appUpdateInfo14.f8361j;
                                            appUpdateInfo15.f8355b = appUpdateInfo14.f8355b;
                                            appUpdateInfo15.c = appUpdateInfo14.c;
                                            appUpdateInfo15.d = appUpdateInfo14.d;
                                            appUpdateInfo15.f8356e = appUpdateInfo14.f8356e;
                                            appUpdateInfo15.f8357f = appUpdateInfo14.f8357f;
                                            appUpdateInfo15.f8358g = appUpdateInfo14.f8358g;
                                            gVar.f251f.put(str17, appUpdateInfo15);
                                        }
                                        break;
                                    default:
                                        switch (i17) {
                                            case MspSdkCode.CODE_METHOD_CALL_EXCEPTION /* 3011 */:
                                                boolean z11 = message.obj instanceof String;
                                                break;
                                            case MspSdkCode.CODE_REFLECT_EXCEPTION /* 3012 */:
                                                Object obj18 = message.obj;
                                                if (obj18 instanceof String) {
                                                    String str18 = (String) obj18;
                                                    Bundle data4 = message.getData();
                                                    if (data4 != null) {
                                                        long j10 = data4.getLong("currentSize");
                                                        data4.getLong("totalSize");
                                                        long j11 = data4.getLong("speed");
                                                        data4.getInt(ClientDataEntity.COL_STATUS);
                                                        DataresUpdateInfo dataresUpdateInfo = (DataresUpdateInfo) gVar.f252g.get(str18);
                                                        if (dataresUpdateInfo != null) {
                                                            dataresUpdateInfo.d = j10;
                                                            dataresUpdateInfo.f8368f = j11;
                                                        }
                                                    }
                                                }
                                                break;
                                            case 3013:
                                                Object obj19 = message.obj;
                                                if (obj19 instanceof String) {
                                                    gVar.f251f.remove((String) obj19);
                                                }
                                                break;
                                            case 3014:
                                                Object obj20 = message.obj;
                                                if (obj20 instanceof DataresUpdateInfo) {
                                                    DataresUpdateInfo dataresUpdateInfo2 = (DataresUpdateInfo) obj20;
                                                    DataresUpdateInfo dataresUpdateInfo3 = new DataresUpdateInfo();
                                                    dataresUpdateInfo3.f8369g = -1;
                                                    String str19 = dataresUpdateInfo2.f8365a;
                                                    dataresUpdateInfo3.f8365a = str19;
                                                    dataresUpdateInfo3.f8366b = dataresUpdateInfo2.f8366b;
                                                    dataresUpdateInfo3.c = dataresUpdateInfo2.c;
                                                    dataresUpdateInfo3.f8367e = dataresUpdateInfo2.f8367e;
                                                    dataresUpdateInfo3.d = dataresUpdateInfo2.d;
                                                    dataresUpdateInfo3.f8368f = dataresUpdateInfo2.f8368f;
                                                    dataresUpdateInfo3.f8369g = dataresUpdateInfo2.f8369g;
                                                    dataresUpdateInfo3.f8370h = dataresUpdateInfo2.f8370h;
                                                    StringBuilder sbA7 = w.a("busCod=");
                                                    sbA7.append(str19);
                                                    sbA7.append(", localInfo=");
                                                    sbA7.append(dataresUpdateInfo3);
                                                    a8.e.d("SauUpdateAgent", sbA7.toString());
                                                    gVar.f252g.put(str19, dataresUpdateInfo3);
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }
}
