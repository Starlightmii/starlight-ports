package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountAgentVAccount extends e {
    private static final String TAG = "AccountAgentVAccount";
    private final String[] queryFields;

    public AccountAgentVAccount() {
        String[] strArr = {"showUserName", "isNeed2Bind", "isNameModified", "ssoid", "avatar", "country", "deviceId"};
        String[] strArr2 = e.ACCOUNT_PROJECTION;
        this.queryFields = new String[strArr2.length + 7];
        int i9 = 0;
        for (String str : strArr2) {
            this.queryFields[i9] = str;
            i9++;
        }
        for (int i10 = 0; i10 < 7; i10++) {
            this.queryFields[i9] = strArr[i10];
            i9++;
        }
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        boolean z10 = true;
        if (cursor.getCount() < 1) {
            return null;
        }
        cursor.moveToFirst();
        IpcAccountEntity ipcAccountEntity = new IpcAccountEntity();
        ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryFields[0]));
        ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryFields[1]));
        try {
            ipcAccountEntity.showUserName = cursor.getString(cursor.getColumnIndex(this.queryFields[2]));
            ipcAccountEntity.isNeed2Bind = cursor.getInt(cursor.getColumnIndex(this.queryFields[3])) == 1;
            if (cursor.getInt(cursor.getColumnIndex(this.queryFields[4])) != 1) {
                z10 = false;
            }
            ipcAccountEntity.isNameModified = z10;
            ipcAccountEntity.ssoid = cursor.getString(cursor.getColumnIndex(this.queryFields[5]));
            ipcAccountEntity.avatar = cursor.getString(cursor.getColumnIndex(this.queryFields[6]));
            ipcAccountEntity.country = cursor.getString(cursor.getColumnIndex(this.queryFields[7]));
            ipcAccountEntity.deviceId = cursor.getString(cursor.getColumnIndex(this.queryFields[8]));
        } catch (Exception e3) {
            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e3.getMessage());
        }
        return ipcAccountEntity;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        String[] strArr = e.ACCOUNT_PROJECTION;
        return dc.a.e(dc.a.u("(", strArr[0], " is not null)"), " AND ", dc.a.u("(", strArr[1], " is not null)"));
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        return this.queryFields;
    }
}
