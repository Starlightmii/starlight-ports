package com.platform.usercenter.common.net.newnet.data;

import androidx.annotation.Keep;
import com.platform.usercenter.common.util.AcJsonUtils;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIdSdkNetResponse<T, E> {
    private int code;
    private T data;
    private AcIdSdkErrorBean<E> error;
    private String netMessage;

    @Keep
    public static class AcIdSdkErrorBean<E> {
        private E errorData;
        private String message;

        public E getErrorData() {
            return this.errorData;
        }

        public String getMessage() {
            return this.message;
        }

        public void setErrorData(E e3) {
            this.errorData = e3;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        private AcIdSdkErrorBean(String str, E e3) {
            this.message = str;
            this.errorData = e3;
        }
    }

    public AcIdSdkNetResponse(int i9, AcIdSdkErrorBean<E> acIdSdkErrorBean, T t4, String str) {
        this.code = i9;
        this.error = acIdSdkErrorBean;
        this.data = t4;
        this.netMessage = str;
    }

    public static <T, E> AcIdSdkNetResponse<T, E> createError(int i9, String str, String str2) {
        a aVar = null;
        return new AcIdSdkNetResponse<>(i9, new AcIdSdkErrorBean(str, aVar), null, str2);
    }

    public static <T, E> AcIdSdkNetResponse<T, E> createSuccess(T t4) {
        a aVar = null;
        return new AcIdSdkNetResponse<>(200, new AcIdSdkErrorBean("", aVar), t4, "");
    }

    public static boolean isNetWorkError(int i9) {
        if (-417006 == i9 || -417005 == i9 || -417004 == i9 || -417003 == i9 || -417002 == i9 || -417001 == i9) {
            return true;
        }
        return i9 > 200 && i9 < 1000;
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public AcIdSdkErrorBean<E> getError() {
        return this.error;
    }

    public String getErrorMessage() {
        AcIdSdkErrorBean<E> acIdSdkErrorBean = this.error;
        return acIdSdkErrorBean != null ? ((AcIdSdkErrorBean) acIdSdkErrorBean).message : "";
    }

    public String getNetMessage() {
        return this.netMessage;
    }

    public boolean isSuccess() {
        return this.code == 200;
    }

    public void setCode(int i9) {
        this.code = i9;
    }

    public void setData(T t4) {
        this.data = t4;
    }

    public void setError(AcIdSdkErrorBean<E> acIdSdkErrorBean) {
        this.error = acIdSdkErrorBean;
    }

    public void setNetMessage(String str) {
        this.netMessage = str;
    }

    public String toString() {
        return AcJsonUtils.toJson(this);
    }

    public boolean isNetWorkError() {
        return isNetWorkError(this.code);
    }
}
