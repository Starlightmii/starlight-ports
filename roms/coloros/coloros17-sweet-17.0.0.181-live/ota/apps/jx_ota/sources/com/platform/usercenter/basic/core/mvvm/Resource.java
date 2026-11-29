package com.platform.usercenter.basic.core.mvvm;

/* JADX INFO: loaded from: classes2.dex */
public class Resource<T> {
    public final int code;
    public final T data;
    public final String message;
    public final Status status;

    public Resource(Status status, T t4, int i9, String str) {
        this.status = status;
        this.data = t4;
        this.code = i9;
        this.message = str;
    }

    public static <T> Resource<T> cancel(T t4) {
        Status status = Status.CANCELED;
        return new Resource<>(status, t4, status.ordinal(), status.name());
    }

    public static <T> Resource<T> error(int i9, String str, T t4) {
        return new Resource<>(Status.ERROR, t4, i9, str);
    }

    public static boolean isCanceled(Status status) {
        return status == Status.CANCELED;
    }

    public static boolean isError(Status status) {
        return status == Status.ERROR;
    }

    public static boolean isLoading(Status status) {
        return status == Status.LOADING;
    }

    public static boolean isSuccessed(Status status) {
        return status == Status.SUCCESS;
    }

    public static <T> Resource<T> loading(T t4) {
        Status status = Status.LOADING;
        return new Resource<>(status, t4, status.ordinal(), status.name());
    }

    public static <T> Resource<T> start(T t4) {
        Status status = Status.START;
        return new Resource<>(status, t4, status.ordinal(), status.name());
    }

    public static <T> Resource<T> success(T t4) {
        Status status = Status.SUCCESS;
        return new Resource<>(status, t4, status.ordinal(), status.name());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Resource resource = (Resource) obj;
        if (this.status != resource.status) {
            return false;
        }
        String str = this.message;
        if (str == null ? resource.message != null : !str.equals(resource.message)) {
            return false;
        }
        T t4 = this.data;
        if (t4 != null) {
            return t4.equals(resource.data);
        }
        return resource.data == null;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        T t4 = this.data;
        return iHashCode2 + (t4 != null ? t4.hashCode() : 0);
    }

    public String toString() {
        return "Resource{status=" + this.status + ", message='" + this.message + "', data=" + this.data + '}';
    }
}
