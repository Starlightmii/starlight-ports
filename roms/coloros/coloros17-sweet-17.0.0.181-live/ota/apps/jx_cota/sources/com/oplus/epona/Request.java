package com.oplus.epona;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class Request implements Parcelable {
    private static final String CALLER_PACKAGE_NAME = "com.oplus.appplatform.CALLING_PACKAGE_NAME_KEY";
    public static final Parcelable.Creator<Request> CREATOR = new g();
    private final String mActionName;
    private final Bundle mBundle;
    private String mCallerPackageName;
    private final String mComponentName;
    private c9.a mRouteData;

    public /* synthetic */ Request(Parcel parcel, g gVar) {
        this(parcel);
    }

    private boolean checkCallerPackageNameEmpty() {
        return TextUtils.isEmpty(this.mCallerPackageName);
    }

    private void setCallerPackageName() {
        String packageName = a.a().j == null ? "" : a.a().j.getPackageName();
        this.mCallerPackageName = packageName;
        this.mBundle.putString(CALLER_PACKAGE_NAME, packageName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getActionName() {
        return this.mActionName;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public String getCallerPackageName() {
        String strSubstring;
        if (checkCallerPackageNameEmpty()) {
            Bundle bundle = this.mBundle;
            if (bundle != null) {
                this.mCallerPackageName = bundle.getString(CALLER_PACKAGE_NAME);
            }
            if (checkCallerPackageNameEmpty()) {
                int callingUid = Binder.getCallingUid();
                int callingPid = Binder.getCallingPid();
                Context context = a.a().j;
                String str = "";
                if (context != null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                    if (packagesForUid == null || packagesForUid.length != 1) {
                        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                        if (activityManager != null) {
                            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                                try {
                                    if (runningAppProcessInfo.pid == callingPid) {
                                        String[] strArr = runningAppProcessInfo.pkgList;
                                        if (strArr == null || strArr.length == 0) {
                                            String str2 = runningAppProcessInfo.processName;
                                            if (!str2.contains(":")) {
                                                str = str2;
                                                break;
                                            }
                                            strSubstring = str2.substring(0, str2.indexOf(":"));
                                        } else {
                                            strSubstring = strArr[0];
                                        }
                                        str = strSubstring;
                                        break;
                                    }
                                } catch (Exception e10) {
                                    r9.a.b("Epona->PackageUtils", "get processName form running app processes exception %s", e10.getMessage());
                                }
                            }
                        }
                    } else {
                        str = packagesForUid[0];
                    }
                }
                this.mCallerPackageName = str;
            }
        }
        return this.mCallerPackageName;
    }

    public String getComponentName() {
        return this.mComponentName;
    }

    public c9.a getRouteData() {
        return null;
    }

    public String toFullString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<QUERY> Calling package : [" + getCallerPackageName() + "]");
        sb.append("Component=");
        sb.append(this.mComponentName);
        sb.append(",Action=");
        sb.append(this.mActionName);
        for (String str : this.mBundle.keySet()) {
            sb.append(",key：");
            sb.append(str);
            sb.append(",value:");
            sb.append(this.mBundle.get(str));
        }
        return sb.toString();
    }

    public String toString() {
        return "CallerPackage:" + getCallerPackageName() + " ,componentName:" + this.mComponentName + " ,actionName:" + this.mActionName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.mComponentName);
        parcel.writeString(this.mActionName);
        parcel.writeBundle(this.mBundle);
    }

    public /* synthetic */ Request(String str, String str2, Bundle bundle, c9.a aVar, g gVar) {
        this(str, str2, bundle, aVar);
    }

    private Request(String str, String str2, Bundle bundle, c9.a aVar) {
        this.mComponentName = str;
        this.mActionName = str2;
        this.mBundle = bundle;
        setCallerPackageName();
    }

    private Request(Parcel parcel) {
        this.mComponentName = parcel.readString();
        this.mActionName = parcel.readString();
        this.mBundle = parcel.readBundle(getClass().getClassLoader());
    }
}
