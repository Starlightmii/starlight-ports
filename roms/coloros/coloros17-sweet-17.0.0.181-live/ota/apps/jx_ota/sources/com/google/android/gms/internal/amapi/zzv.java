package com.google.android.gms.internal.amapi;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.view.e;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzv extends BroadcastReceiver {
    private final Context zzf;
    private final Handler zzg;
    private final PackageManager zzh;
    private final DownloadManager zzi;
    private Long zzk;
    private boolean zzl;
    private File zzm;
    private zzl zzo;
    static final Uri zza = Uri.parse("https://play.google.com/managed/downloadManagingApp?identifier=o1u2mkmd6taq");
    static final Uri zzb = Uri.parse("https://play.google.com/managed/downloadManagingApp?identifier=ljhflno0k3nm");
    private static final IntentFilter zze = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
    static final long zzc = TimeUnit.MILLISECONDS.convert(10, TimeUnit.HOURS);
    static final AtomicInteger zzd = new AtomicInteger(0);
    private boolean zzn = false;
    private final String zzj = e.h(zzd.getAndIncrement(), "/dpcsupport_download_cache/play-store-", ".apk");

    public zzv(Context context, Handler handler) {
        this.zzf = context;
        this.zzg = handler;
        this.zzi = (DownloadManager) context.getSystemService("download");
        this.zzh = context.getPackageManager();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x006a A[RETURN] */
    public static /* bridge */ /* synthetic */ float zza(zzv zzvVar) throws Throwable {
        Cursor cursorQuery;
        float f3;
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(zzvVar.zzk.longValue());
        try {
            cursorQuery = zzvVar.zzi.query(query);
            try {
                cursorQuery.moveToFirst();
                int columnIndex = cursorQuery.getColumnIndex("bytes_so_far");
                int columnIndex2 = cursorQuery.getColumnIndex("total_size");
                if (columnIndex != -1 && columnIndex2 != -1) {
                    int i9 = cursorQuery.getInt(columnIndex);
                    int i10 = cursorQuery.getInt(columnIndex2);
                    if (i10 > 0) {
                        f3 = i9 / i10;
                    }
                    cursorQuery.close();
                    if (f3 >= 0.0f) {
                        return f3;
                    }
                    return 0.0f;
                }
                Log.e("dpcsupport", "Download failed with reason the index is -1. Column bytes downloaded: " + columnIndex + " Column total size bytes: " + columnIndex2);
                zzvVar.zzh(zzy.PLAY_STORE_INDEX_NOT_FOUND);
                f3 = 0.0f;
                cursorQuery.close();
                if (f3 >= 0.0f) {
                    return f3;
                }
                return 0.0f;
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzd(zzv zzvVar, Long l4) throws Throwable {
        Cursor cursorQuery;
        if (!l4.equals(zzvVar.zzk)) {
            return;
        }
        try {
            cursorQuery = zzvVar.zzi.query(new DownloadManager.Query().setFilterById(zzvVar.zzk.longValue()));
            try {
                cursorQuery.moveToFirst();
                int columnIndex = cursorQuery.getColumnIndex(ClientDataEntity.COL_STATUS);
                int columnIndex2 = cursorQuery.getColumnIndex("reason");
                if (columnIndex == -1 || columnIndex2 == -1) {
                    Log.e("dpcsupport", "Download failed with reason the index is -1. Column status: " + columnIndex + " Column reason: " + columnIndex2);
                    zzvVar.zzh(zzy.PLAY_STORE_INDEX_NOT_FOUND);
                    cursorQuery.close();
                    return;
                }
                int i9 = cursorQuery.getInt(columnIndex);
                int i10 = cursorQuery.getInt(columnIndex2);
                cursorQuery.close();
                if (i9 != 8) {
                    Log.e("dpcsupport", "Download failed with reason " + i10 + ".");
                    zzvVar.zzh(zzy.PLAY_STORE_DOWNLOAD_FAILED);
                    return;
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(zzvVar.zzm);
                    Log.i("dpcsupport", "Completed Play Store download.");
                    if (zzvVar.zzl) {
                        return;
                    }
                    zzvVar.zzl = true;
                    zzn zznVar = zzvVar.zzo.zza;
                    if (zznVar.zzn.zzb) {
                        zznVar.zzk.zza(zzz.PLAY_STORE_PIN_DOWNLOAD);
                    }
                    Log.i("dpcsupport", "Play Store download complete.");
                    zznVar.zzk.zzc(0.25f);
                    zzn.zzm(zznVar, fileInputStream);
                    zzvVar.zzg();
                } catch (IOException e3) {
                    Log.e("dpcsupport", "Failed to open play store apk", e3);
                    zzvVar.zzh(zzy.PLAY_STORE_DOWNLOAD_FAILED);
                }
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    private final void zzg() {
        Log.i("dpcsupport", "Cleanup Play Store download");
        this.zzf.unregisterReceiver(this);
        Long l4 = this.zzk;
        if (l4 != null) {
            this.zzi.remove(l4.longValue());
            this.zzk = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh(zzy zzyVar) {
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        zzl zzlVar = this.zzo;
        Log.i("dpcsupport", "Play Store download failed.");
        zzlVar.zza.zzk.zzb(zzyVar);
        zzg();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zzg.post(new zzu(this, intent));
    }

    public final void zzf(zzl zzlVar, boolean z10) {
        Uri uriBuild;
        this.zzn = z10;
        this.zzo = zzlVar;
        this.zzf.registerReceiver(this, zze, 2);
        try {
            Signature[] apkContentsSigners = this.zzh.getPackageInfo("com.android.vending", 134217728).signingInfo.getApkContentsSigners();
            int length = apkContentsSigners.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    Log.e("dpcsupport", "No matching Play Store signature found.");
                    zzh(zzy.PLAY_STORE_SIGNATURE_MISMATCH);
                    uriBuild = null;
                    break;
                }
                Signature signature = apkContentsSigners[i9];
                Uri.Builder builderBuildUpon = Uri.parse("https://play.google.com/managed/downloadPhonesky").buildUpon();
                builderBuildUpon.appendQueryParameter("sdk", String.valueOf(Build.VERSION.SDK_INT));
                builderBuildUpon.appendQueryParameter("abi", Build.SUPPORTED_ABIS[0]);
                if (signature.equals(zzd.zzb)) {
                    if (!this.zzn) {
                        uriBuild = zza;
                        break;
                    } else {
                        uriBuild = builderBuildUpon.appendQueryParameter("identifier", "o1u2mkmd6taq").build();
                        break;
                    }
                }
                if (signature.equals(zzd.zza)) {
                    if (!this.zzn) {
                        uriBuild = zzb;
                        break;
                    } else {
                        uriBuild = builderBuildUpon.appendQueryParameter("identifier", "ljhflno0k3nm").build();
                        break;
                    }
                }
                i9++;
            }
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("dpcsupport", "Play Store was not installed", e3);
            zzh(zzy.PLAY_STORE_NOT_FOUND);
        }
        if (uriBuild == null) {
            return;
        }
        Handler handler = this.zzg;
        handler.postDelayed(new zzt(this), zzc);
        File file = new File(String.valueOf(this.zzf.getApplicationContext().getExternalFilesDir(null)).concat(String.valueOf(this.zzj)));
        this.zzm = file;
        file.getParentFile().mkdirs();
        this.zzk = Long.valueOf(this.zzi.enqueue(new DownloadManager.Request(uriBuild).setDestinationUri(Uri.fromFile(this.zzm)).setVisibleInDownloadsUi(false).setNotificationVisibility(2)));
        handler.post(new zzs(this, zzlVar));
    }
}
