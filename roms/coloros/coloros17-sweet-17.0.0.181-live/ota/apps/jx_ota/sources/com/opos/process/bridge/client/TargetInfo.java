package com.opos.process.bridge.client;

import android.text.TextUtils;
import androidx.view.e;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class TargetInfo {
    String action;
    String authorities;
    String name;
    String packageName;

    private TargetInfo() {
    }

    public static TargetInfo targetInfoAction(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        TargetInfo targetInfo = new TargetInfo();
        targetInfo.packageName = str;
        targetInfo.action = str2;
        targetInfo.name = str3;
        return targetInfo;
    }

    public static TargetInfo targetInfoAuthorities(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        TargetInfo targetInfo = new TargetInfo();
        targetInfo.packageName = str;
        targetInfo.authorities = str2;
        targetInfo.name = str3;
        return targetInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TargetInfo targetInfo = (TargetInfo) obj;
        return Objects.equals(this.name, targetInfo.name) && Objects.equals(this.packageName, targetInfo.packageName) && Objects.equals(this.authorities, targetInfo.authorities) && Objects.equals(this.action, targetInfo.action);
    }

    public String getAction() {
        return this.action;
    }

    public String getAuthorities() {
        return this.authorities;
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.packageName, this.authorities, this.action);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TargetInfo{name='");
        sb2.append(this.name);
        sb2.append("', packageName='");
        sb2.append(this.packageName);
        sb2.append("', authorities='");
        sb2.append(this.authorities);
        sb2.append("', action='");
        return e.p(sb2, this.action, "'}");
    }

    public TargetInfo(TargetInfo targetInfo) {
        this.name = targetInfo.name;
        this.packageName = targetInfo.packageName;
        this.authorities = targetInfo.authorities;
        this.action = targetInfo.action;
    }
}
