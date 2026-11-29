package com.heytap.msp.okipc;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.msp.okipc.exception.IPCServerBundleException;
import com.heytap.msp.okipc.exception.IPCServerUnknownProtocolException;

/* JADX INFO: loaded from: classes.dex */
public class IPCRawRequest {
    private String authOrAction;
    public final byte[] body;
    private String callingPackage;
    public final Headers headers;
    public final String path;
    public int protocolVersion = 1;
    private final String targetPackage;
    private final IPCMethod type;

    public IPCRawRequest(String str, String str2, IPCMethod iPCMethod, String str3, Headers headers, byte[] bArr) {
        this.targetPackage = str;
        this.path = str2;
        this.type = iPCMethod == null ? IPCMethod.Service : iPCMethod;
        this.authOrAction = str3 == null ? "" : str3;
        this.headers = headers == null ? new Headers() : headers;
        this.body = bArr == null ? new byte[0] : bArr;
    }

    public static IPCRawRequest client(String str, String str2, IPCMethod iPCMethod, String str3, Headers headers, byte[] bArr) {
        return new IPCRawRequest(str, str2, iPCMethod, str3, headers, bArr);
    }

    public static IPCRawRequest fromClient(Bundle bundle) {
        if (bundle == null) {
            throw new IPCServerBundleException("bundle is null");
        }
        int i9 = bundle.getInt(Constants.MSP_PROTOCOL_VERSION, -1);
        if (i9 != 1) {
            throw new IPCServerUnknownProtocolException(i9);
        }
        Headers headers = new Headers(bundle.getBundle(Constants.KIT_HEADERS));
        String string = bundle.getString(Constants.URI);
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString(Constants.AUTH_OR_ACTION);
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString(Constants.MSP_IPC_TYPE);
        if (string3 == null) {
            string3 = "Service";
        }
        IPCMethod iPCMethodValueOf = IPCMethod.valueOf(string3);
        byte[] byteArray = bundle.getByteArray(Constants.BODY);
        if (byteArray == null) {
            byteArray = new byte[0];
        }
        String string4 = bundle.getString(Constants.CALLING_PACKAGE);
        String str = string4 != null ? string4 : "";
        IPCRawRequest iPCRawRequestServer = server(string, iPCMethodValueOf, string2, headers, byteArray);
        iPCRawRequestServer.callingPackage = str;
        iPCRawRequestServer.protocolVersion = i9;
        return iPCRawRequestServer;
    }

    public static IPCRawRequest server(String str, IPCMethod iPCMethod, String str2, Headers headers, byte[] bArr) {
        return client(null, str, iPCMethod, str2, headers, bArr);
    }

    public Bundle asBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.MSP_PROTOCOL_VERSION, this.protocolVersion);
        bundle.putString(Constants.URI, this.path);
        bundle.putString(Constants.AUTH_OR_ACTION, this.authOrAction);
        bundle.putString(Constants.MSP_IPC_TYPE, this.type.toString());
        bundle.putBundle(Constants.KIT_HEADERS, this.headers.asBundle());
        bundle.putByteArray(Constants.BODY, this.body);
        bundle.putString(Constants.CALLING_PACKAGE, this.callingPackage);
        return bundle;
    }

    public String getAuthOrAction() {
        return this.authOrAction;
    }

    public String getCallingPkg() {
        return this.callingPackage;
    }

    public IPCMethod getType() {
        return this.type;
    }

    public void needFixAuthOrAction(String str, String str2) {
        if (TextUtils.isEmpty(this.authOrAction)) {
            IPCMethod iPCMethod = this.type;
            if (iPCMethod == IPCMethod.Provider) {
                if (str == null || str.isEmpty()) {
                    str = "";
                }
                this.authOrAction = str;
            } else if (iPCMethod == IPCMethod.Service) {
                if (str2 == null || str2.isEmpty()) {
                    str2 = "";
                }
                this.authOrAction = str2;
            }
        }
        if (TextUtils.isEmpty(this.authOrAction)) {
            throw new IllegalArgumentException("authOrAction is empty");
        }
    }

    public Uri providerAuth() {
        try {
            return Uri.parse("content://" + this.authOrAction);
        } catch (Exception unused) {
            return Uri.EMPTY;
        }
    }

    public String toString() {
        return this.path + ", " + this.targetPackage + "(" + this.type + ":" + this.authOrAction + "), from:" + this.callingPackage + ", " + this.protocolVersion + "," + this.headers + "," + new String(this.body);
    }

    public void updateCallingPkg(String str) {
        this.callingPackage = str;
    }
}
