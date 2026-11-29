package com.platform.usercenter.common.constants;

import com.heytap.mcssdk.mode.CommandMessage;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/platform/usercenter/common/constants/AcBaseResponseEnum;", "", CommandMessage.CODE, "", "remark", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getRemark", "()Ljava/lang/String;", "ERROR_NOT_OAUTH_MANAGER", "ERROR_NOT_VERIFY_AGENT", "ERROR_NOT_TEENAGE_VERIFY_AGENT", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum AcBaseResponseEnum {
    ERROR_NOT_OAUTH_MANAGER(-40001, "oauth manager is null"),
    ERROR_NOT_VERIFY_AGENT(-40002, "verify agent is null"),
    ERROR_NOT_TEENAGE_VERIFY_AGENT(-40003, "teenageVerify agent is null");

    private final int code;
    private final String remark;

    AcBaseResponseEnum(int i9, String str) {
        this.code = i9;
        this.remark = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getRemark() {
        return this.remark;
    }
}
