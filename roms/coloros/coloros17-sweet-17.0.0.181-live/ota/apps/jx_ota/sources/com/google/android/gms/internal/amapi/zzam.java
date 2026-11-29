package com.google.android.gms.internal.amapi;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class zzam implements zzai {
    static final Long zza;
    static final String zzb;
    private static final String[] zzc = new String[0];
    private final ReentrantReadWriteLock zzd;
    private final ReentrantReadWriteLock.ReadLock zze;
    private final ReentrantReadWriteLock.WriteLock zzf;
    private volatile byte zzg;
    private final ConcurrentMap zzh;
    private final ConcurrentMap zzi;
    private final ConcurrentMap zzj;
    private final ConcurrentMap zzk;
    private final ConcurrentMap zzl;
    private Object zzm;
    private boolean zzn;
    private final String[] zzo;

    static {
        new Boolean(false);
        new Float(Float.NaN);
        new Integer(-1);
        zza = new Long(-1L);
        zzb = new String("");
    }

    public zzam() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);
        this.zzd = reentrantReadWriteLock;
        this.zze = reentrantReadWriteLock.readLock();
        this.zzf = reentrantReadWriteLock.writeLock();
        this.zzg = (byte) 0;
        this.zzh = new ConcurrentHashMap();
        this.zzi = new ConcurrentHashMap(5);
        this.zzj = new ConcurrentHashMap(5);
        this.zzk = new ConcurrentHashMap(5);
        this.zzl = new ConcurrentHashMap(5);
        this.zzm = null;
        this.zzn = false;
        this.zzo = zzc;
    }

    private static String zzc(String str, String str2) {
        if (str == zzb) {
            return null;
        }
        return str;
    }

    private final void zzd(ContentResolver contentResolver) {
        byte b4 = this.zzg;
        if (b4 != 0) {
            if (b4 != 1) {
                return;
            }
            zze();
            return;
        }
        ReentrantReadWriteLock.WriteLock writeLock = this.zzf;
        writeLock.lock();
        try {
            byte b6 = this.zzg;
            if (b6 == 1) {
                zze();
                writeLock.unlock();
            } else {
                if (b6 == 2) {
                    writeLock.unlock();
                    return;
                }
                this.zzm = new Object();
                this.zzg = (byte) 2;
                contentResolver.registerContentObserver(zzah.zza, true, new zzak(this, null));
                this.zzf.unlock();
            }
        } catch (Throwable th) {
            this.zzf.unlock();
            throw th;
        }
    }

    private final void zze() {
        ReentrantReadWriteLock.WriteLock writeLock = this.zzf;
        writeLock.lock();
        try {
            if (this.zzg == 2) {
                writeLock.unlock();
                return;
            }
            this.zzh.clear();
            this.zzi.clear();
            this.zzj.clear();
            this.zzk.clear();
            this.zzl.clear();
            this.zzm = new Object();
            this.zzn = false;
            this.zzg = (byte) 2;
            this.zzf.unlock();
        } catch (Throwable th) {
            this.zzf.unlock();
            throw th;
        }
    }

    private static final ContentResolver zzf(ContentResolver contentResolver) {
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
    }

    @Override // com.google.android.gms.internal.amapi.zzai
    public final long zza(ContentResolver contentResolver, String str, long j2) {
        String string;
        zzf(contentResolver);
        zzd(contentResolver);
        this.zze.lock();
        try {
            Object obj = this.zzm;
            ConcurrentMap concurrentMap = this.zzk;
            long j3 = 0;
            Object obj2 = 0L;
            Long l4 = zza;
            Object obj3 = concurrentMap.get("android_id");
            if (obj3 != l4) {
                obj2 = obj3;
            }
            Long lValueOf = (Long) obj2;
            ReentrantReadWriteLock.ReadLock readLock = this.zze;
            readLock.unlock();
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
            zzf(contentResolver);
            zzd(contentResolver);
            readLock.lock();
            try {
                Object obj4 = this.zzm;
                String str2 = (String) this.zzh.get("android_id");
                String strZzc = null;
                if (str2 != null) {
                    strZzc = zzc(str2, null);
                    readLock.unlock();
                } else {
                    this.zze.unlock();
                    try {
                        Uri uri = zzah.zza;
                        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                        try {
                            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                                throw new zzal("Unable to acquire ContentProviderClient");
                            }
                            try {
                                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{"android_id"}, null);
                                try {
                                    if (cursorQuery == null) {
                                        throw new zzal("ContentProvider query returned null cursor");
                                    }
                                    if (cursorQuery.moveToFirst()) {
                                        string = cursorQuery.getString(1);
                                        cursorQuery.close();
                                        contentProviderClientAcquireUnstableContentProviderClient.release();
                                    } else {
                                        cursorQuery.close();
                                        contentProviderClientAcquireUnstableContentProviderClient.release();
                                        string = null;
                                    }
                                    if (string != null && string.equals(null)) {
                                        string = null;
                                    }
                                    this.zze.lock();
                                    try {
                                        if (obj4 == this.zzm) {
                                            this.zzh.put("android_id", string == null ? zzb : string);
                                        }
                                        this.zze.unlock();
                                        if (string != null) {
                                            strZzc = string;
                                        }
                                    } catch (Throwable th) {
                                        this.zze.unlock();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    if (cursorQuery == null) {
                                        throw th2;
                                    }
                                    try {
                                        cursorQuery.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            } catch (RemoteException e3) {
                                throw new zzal("ContentProvider query failed", e3);
                            }
                        } catch (Throwable th4) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            throw th4;
                        }
                    } catch (zzal unused) {
                    }
                }
                if (strZzc != null) {
                    try {
                        long j4 = Long.parseLong(strZzc);
                        lValueOf = Long.valueOf(j4);
                        j3 = j4;
                    } catch (NumberFormatException unused2) {
                    }
                }
                ConcurrentMap concurrentMap2 = this.zzk;
                ReentrantReadWriteLock.WriteLock writeLock = this.zzf;
                Long l10 = zza;
                writeLock.lock();
                try {
                    if (obj == this.zzm) {
                        if (lValueOf == null) {
                            lValueOf = l10;
                        }
                        concurrentMap2.put("android_id", lValueOf);
                        this.zzh.remove("android_id");
                    }
                    return j3;
                } finally {
                    this.zzf.unlock();
                }
            } catch (Throwable th5) {
                this.zze.unlock();
                throw th5;
            }
        } catch (Throwable th6) {
            this.zze.unlock();
            throw th6;
        }
    }
}
