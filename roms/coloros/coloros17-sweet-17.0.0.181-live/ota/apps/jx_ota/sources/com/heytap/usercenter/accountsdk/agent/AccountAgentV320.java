package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountAgentV320 extends e {
    private static final String TAG = "AccountAgentV320";
    private final String[] queryFields;

    public AccountAgentV320() {
        String[] strArr = e.ACCOUNT_PROJECTION;
        this.queryFields = new String[strArr.length];
        int i9 = 0;
        for (String str : strArr) {
            this.queryFields[i9] = str;
            i9++;
        }
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        if (cursor == null || cursor.getCount() < 1) {
            return null;
        }
        cursor.moveToFirst();
        IpcAccountEntity ipcAccountEntity = new IpcAccountEntity();
        ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryFields[0]));
        ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryFields[1]));
        return ipcAccountEntity;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        return dc.a.e(dc.a.u("(", this.queryFields[0], " is not null)"), " AND ", dc.a.u("(", this.queryFields[1], " is not null)"));
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        return this.queryFields;
    }
}
