package com.heytap.msp.ipc.client;

import android.text.TextUtils;
import androidx.view.e;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class TargetInfo {
    String action;
    String authority;
    String name;
    String packageName;
    String processName;

    private TargetInfo() {
    }

    public static TargetInfo fromAction(String str, String str2) {
        return fromAction(str, null, str2, null);
    }

    public static TargetInfo fromAuth(String str, String str2) {
        return fromAuth(str, null, str2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TargetInfo targetInfo = (TargetInfo) obj;
        return Objects.equals(this.name, targetInfo.name) && Objects.equals(this.packageName, targetInfo.packageName) && Objects.equals(this.authority, targetInfo.authority) && Objects.equals(this.action, targetInfo.action);
    }

    public String getAction() {
        return this.action;
    }

    public String getAuthority() {
        return this.authority;
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.packageName, this.authority, this.action);
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.packageName) || (TextUtils.isEmpty(this.action) && TextUtils.isEmpty(this.authority))) ? false : true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TargetInfo{name='");
        sb2.append(this.name);
        sb2.append("', packageName='");
        sb2.append(this.packageName);
        sb2.append("', authorities='");
        sb2.append(this.authority);
        sb2.append("', action='");
        return e.p(sb2, this.action, "'}");
    }

    public TargetInfo(TargetInfo targetInfo) {
        this.name = targetInfo.name;
        this.packageName = targetInfo.packageName;
        this.authority = targetInfo.authority;
        this.action = targetInfo.action;
    }

    public static TargetInfo fromAction(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return null;
        }
        TargetInfo targetInfo = new TargetInfo();
        targetInfo.packageName = str;
        targetInfo.action = str3;
        targetInfo.processName = str2;
        targetInfo.name = str4;
        return targetInfo;
    }

    public static TargetInfo fromAuth(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return null;
        }
        TargetInfo targetInfo = new TargetInfo();
        targetInfo.packageName = str;
        targetInfo.authority = str3;
        targetInfo.processName = str2;
        targetInfo.name = str4;
        return targetInfo;
    }
}
