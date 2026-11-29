package com.oplus.ota.backuprestore;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import androidx.view.e;
import com.heytap.backup.sdk.common.host.BREngineConfig;
import com.heytap.backup.sdk.common.utils.ModuleType;
import com.heytap.backup.sdk.compat.DataSizeUtils;
import com.heytap.backup.sdk.component.BRPluginHandler;
import com.heytap.backup.sdk.component.plugin.BackupPlugin;
import com.heytap.backup.sdk.host.listener.ProgressHelper;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class OtaBackupPlugin extends BackupPlugin {
    private static final String BACKUP_FILE = "OtaSetting.xml";
    private static final String TAG = "OtaBackupPlugin";
    private BREngineConfig mBackupConfig;
    private int mCompleteCount;
    private boolean mIsCancel;
    private boolean mIsPause;
    private int mMaxCount;
    private Object mPauseLock = new Object();
    private static final String PARENT_FOLDER = "Setting";
    private static final String BACKUP_FOLDER = e.p(new StringBuilder(PARENT_FOLDER), File.separator, "Ota");

    private int getMaxCount() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public void onBackup(Bundle bundle) throws Throwable {
        ?? r6 = 0;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.mBackupConfig.getBackupRootPath());
                    String str = File.separator;
                    sb2.append(str);
                    sb2.append(BACKUP_FOLDER);
                    sb2.append(str);
                    sb2.append(BACKUP_FILE);
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(getFileDescriptor(sb2.toString())), "UTF-8"));
                    try {
                        if (this.mMaxCount > 0) {
                            while (!this.mIsCancel && this.mCompleteCount < this.mMaxCount) {
                                synchronized (this.mPauseLock) {
                                    while (this.mIsPause) {
                                        try {
                                            l.c(TAG, "on pause wait lock here");
                                            this.mPauseLock.wait();
                                        } catch (InterruptedException unused) {
                                        }
                                    }
                                }
                                int i9 = Settings.Global.getInt(getContext().getContentResolver(), "can_update_at_night", 0);
                                int i10 = Settings.Global.getInt(getContext().getContentResolver(), "auto_download_network_type", 1);
                                bufferedWriter2.write("can_update_at_night:" + i9 + "\n");
                                bufferedWriter2.write("auto_download_network_type:" + i10 + "\n");
                                this.mCompleteCount = this.mCompleteCount + 1;
                                Bundle bundle2 = new Bundle();
                                ProgressHelper.putMaxCount(bundle2, this.mMaxCount);
                                ProgressHelper.putCompletedCount(bundle2, this.mCompleteCount);
                                getPluginHandler().updateProgress(bundle2);
                            }
                            bufferedWriter2.flush();
                        }
                        bufferedWriter2.close();
                    } catch (IOException e3) {
                        e = e3;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                        r6 = "onBackup";
                        l.c(TAG, "onBackup");
                    } catch (Throwable th) {
                        th = th;
                        r6 = bufferedWriter2;
                        if (r6 != 0) {
                            try {
                                r6.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
        r6 = "onBackup";
        l.c(TAG, "onBackup");
    }

    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public void onCancel(Bundle bundle) {
        this.mIsCancel = true;
        this.mIsPause = false;
        synchronized (this.mPauseLock) {
            this.mPauseLock.notifyAll();
            l.c(TAG, "onCancel mLock.notifyAll()");
        }
    }

    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public void onContinue(Bundle bundle) {
        this.mIsPause = false;
        synchronized (this.mPauseLock) {
            this.mPauseLock.notifyAll();
            l.c(TAG, "onContinue mPauseLock.notifyAll()");
        }
    }

    @Override // com.heytap.backup.sdk.component.plugin.AbstractPlugin
    public void onCreate(Context context, BRPluginHandler bRPluginHandler, BREngineConfig bREngineConfig) {
        super.onCreate(context, bRPluginHandler, bREngineConfig);
        this.mMaxCount = getMaxCount();
        this.mBackupConfig = bREngineConfig;
        l.c(TAG, "onCreate");
    }

    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public Bundle onDestroy(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        ProgressHelper.putBRResult(bundle2, this.mIsCancel ? 3 : 1);
        ProgressHelper.putMaxCount(bundle2, this.mMaxCount);
        ProgressHelper.putCompletedCount(bundle2, this.mCompleteCount);
        l.c(TAG, "onDestroy:" + bundle2);
        return bundle2;
    }

    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public void onPause(Bundle bundle) {
        this.mIsPause = true;
    }

    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPrepare(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ProgressHelper.MAX_COUNT, this.mMaxCount);
        l.c(TAG, "onPrepare:" + bundle2);
        return bundle2;
    }

    @Override // com.heytap.backup.sdk.component.plugin.IBRPlugin
    public Bundle onPreview(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        long jEstimateSize = DataSizeUtils.estimateSize(ModuleType.TYPE_ACCOUNT, this.mMaxCount);
        ProgressHelper.putMaxCount(bundle2, this.mMaxCount);
        ProgressHelper.putPreviewDataSize(bundle2, jEstimateSize);
        l.c(TAG, "onPreview:" + bundle2);
        return bundle2;
    }
}
