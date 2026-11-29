package com.oplus.utrace.hlog;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ HLogUploaderTask c;

    public /* synthetic */ e(HLogUploaderTask hLogUploaderTask, int i) {
        this.b = i;
        this.c = hLogUploaderTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        HLogUploaderTask hLogUploaderTask = this.c;
        switch (i) {
            case 0:
                HLogUploaderTask.onUploadFinishImpl$lambda$24(hLogUploaderTask);
                break;
            case 1:
                HLogUploaderTask.handleMessage$lambda$12(hLogUploaderTask);
                break;
            case 2:
                HLogUploaderTask.handleMessage$lambda$13(hLogUploaderTask);
                break;
            default:
                HLogUploaderTask.start$lambda$0(hLogUploaderTask);
                break;
        }
    }
}
