package com.google.android.gms.internal.amapi;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbus extends InputStream {

    @Nullable
    private zzasr zza;

    @Nullable
    private ByteArrayInputStream zzb;

    public zzbus(zzasr zzasrVar, zzasy zzasyVar) {
        this.zza = zzasrVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        zzasr zzasrVar = this.zza;
        if (zzasrVar != null) {
            return zzasrVar.zzar();
        }
        ByteArrayInputStream byteArrayInputStream = this.zzb;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        zzasr zzasrVar = this.zza;
        if (zzasrVar != null) {
            this.zzb = new ByteArrayInputStream(zzasrVar.zzap());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzb;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) throws IOException {
        zzasr zzasrVar = this.zza;
        if (zzasrVar != null) {
            int iZzar = zzasrVar.zzar();
            if (iZzar == 0) {
                this.zza = null;
                this.zzb = null;
                return -1;
            }
            if (i10 >= iZzar) {
                zzaqt zzaqtVarZzA = zzaqt.zzA(bArr, i9, iZzar);
                this.zza.zzaM(zzaqtVarZzA);
                zzaqtVarZzA.zzB();
                this.zza = null;
                this.zzb = null;
                return iZzar;
            }
            this.zzb = new ByteArrayInputStream(this.zza.zzap());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzb;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i9, i10);
        }
        return -1;
    }
}
