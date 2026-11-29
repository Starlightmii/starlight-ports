package com.heytap.log.nx.obus;

import android.content.Context;
import android.os.Environment;

/* JADX INFO: loaded from: classes2.dex */
public class TaskStatisicsBean {
    public static final int TASK_TYPE_ACTIVE = 0;
    public static final int TASK_TYPE_REPORT = 1;
    long free_space;
    String h_business;
    int h_error_code;
    String h_error_msg;
    long h_file_size;
    int h_status;
    long hlog_sdk_ver;
    int kit_ver;
    int msp_ver;
    int taskType;
    int task_channel;
    String track_id;
    String track_pkg;
    int track_pkg_ver;

    public TaskStatisicsBean(int i, long j, String str, String str2, int i2, String str3, long j2) {
        this.track_id = "";
        this.h_business = "";
        this.task_channel = -1;
        this.track_pkg = "";
        this.track_pkg_ver = 0;
        this.kit_ver = 0;
        this.msp_ver = 0;
        this.hlog_sdk_ver = 0L;
        this.h_file_size = 0L;
        this.free_space = 0L;
        this.h_status = -1;
        this.h_error_code = -1;
        this.h_error_msg = "";
        this.taskType = i;
        this.track_id = j + "";
        this.h_business = str;
        this.track_pkg = str2;
        this.h_status = 0;
        this.h_error_code = i2;
        this.h_error_msg = str3;
        this.task_channel = 0;
        this.hlog_sdk_ver = 1140L;
        this.h_file_size = j2;
    }

    public static void fillExtraData(Context context, TaskStatisicsBean taskStatisicsBean) {
        taskStatisicsBean.track_pkg_ver = com.heytap.log.util.a.b(context);
        taskStatisicsBean.kit_ver = 223;
        taskStatisicsBean.free_space = Environment.getExternalStorageDirectory().getFreeSpace();
    }

    public void setTaskChannel(int i) {
        this.task_channel = i;
    }

    public void setTaskType(int i) {
        this.taskType = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TaskStatisicsBean{track_id='");
        sb.append(this.track_id);
        sb.append("', h_business='");
        sb.append(this.h_business);
        sb.append("', taskType=");
        sb.append(this.taskType);
        sb.append(", task_channel=");
        sb.append(this.task_channel);
        sb.append(", track_pkg='");
        sb.append(this.track_pkg);
        sb.append("', track_pkg_ver=");
        sb.append(this.track_pkg_ver);
        sb.append(", kit_ver=");
        sb.append(this.kit_ver);
        sb.append(", msp_ver=");
        sb.append(this.msp_ver);
        sb.append(", hlog_sdk_ver=");
        sb.append(this.hlog_sdk_ver);
        sb.append(", h_file_size=");
        sb.append(this.h_file_size);
        sb.append(", free_space=");
        sb.append(this.free_space);
        sb.append(", h_status=");
        sb.append(this.h_status);
        sb.append(", h_error_code=");
        sb.append(this.h_error_code);
        sb.append(", h_error_msg='");
        return com.heytap.log.a.j(sb, this.h_error_msg, "'}");
    }

    public TaskStatisicsBean(long j, String str, String str2, int i, String str3, long j2, int i2) {
        this.track_id = "";
        this.h_business = "";
        this.taskType = 0;
        this.task_channel = -1;
        this.track_pkg = "";
        this.track_pkg_ver = 0;
        this.kit_ver = 0;
        this.msp_ver = 0;
        this.hlog_sdk_ver = 0L;
        this.h_file_size = 0L;
        this.free_space = 0L;
        this.h_status = -1;
        this.h_error_code = -1;
        this.h_error_msg = "";
        this.track_id = j + "";
        this.h_business = str;
        this.track_pkg = str2;
        this.h_status = i2;
        this.h_error_code = i;
        this.h_error_msg = str3;
        this.task_channel = 0;
        this.hlog_sdk_ver = 1140L;
        this.h_file_size = j2;
    }

    public TaskStatisicsBean(long j, String str, String str2, int i, String str3, long j2) {
        this.track_id = "";
        this.h_business = "";
        this.taskType = 0;
        this.task_channel = -1;
        this.track_pkg = "";
        this.track_pkg_ver = 0;
        this.kit_ver = 0;
        this.msp_ver = 0;
        this.hlog_sdk_ver = 0L;
        this.h_file_size = 0L;
        this.free_space = 0L;
        this.h_status = -1;
        this.h_error_code = -1;
        this.h_error_msg = "";
        this.track_id = j + "";
        this.h_business = str;
        this.track_pkg = str2;
        this.h_status = 0;
        this.h_error_code = i;
        this.h_error_msg = str3;
        this.task_channel = 0;
        this.hlog_sdk_ver = 1140L;
        this.h_file_size = j2;
    }
}
