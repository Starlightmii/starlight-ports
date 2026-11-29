package com.platform.usercenter.movehome.ams.api.bean;

import com.accountservice.g;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.common.bean.AcBaseRequestBean;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcGetTicketBean {

    @Keep
    public static class Request extends AcBaseRequestBean {
        private String bizToken;
        private String bizk;
        private String duid;
        private String envInfo;
        private String guid;

        public Request(String str, String str2, String str3, String str4, String str5) {
            this.bizToken = str;
            this.guid = str2;
            this.envInfo = str3;
            this.bizk = str4;
            this.duid = str5;
            signMethod();
        }
    }

    @Keep
    public static class Response {
        public boolean needCTA;
        public String ticket;

        public String toString() {
            StringBuilder sbA = g.a("Response{ticket='");
            sbA.append(this.ticket);
            sbA.append('\'');
            sbA.append(", needCTA=");
            sbA.append(this.needCTA);
            sbA.append('}');
            return sbA.toString();
        }
    }
}
