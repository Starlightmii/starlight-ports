package com.google.android.gms.internal.amapi;

import a8.e;
import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.google.android.managementapi.commands.CommandException;
import com.google.common.util.concurrent.d0;
import e5.b;
import f5.d;
import java.io.File;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
public final class zzlz implements zzgw {
    private static final zzajh zza = zzajg.zza("InstallCustomAppCommandIssuer");
    private final Context zzb;
    private final zzjj zzc;
    private final b zzd;
    private final d zze;
    private final zzavb zzf;
    private final File zzg;

    public zzlz(Context context, zzjj client, b installCustomAppCommandHelper, d request, zzavb flowData) {
        j.g(context, "context");
        j.g(client, "client");
        j.g(installCustomAppCommandHelper, "installCustomAppCommandHelper");
        j.g(request, "request");
        j.g(flowData, "flowData");
        this.zzb = context;
        this.zzc = client;
        this.zzd = installCustomAppCommandHelper;
        this.zzf = flowData;
        this.zzg = installCustomAppCommandHelper.getCustomApksStorageDirectory();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.amapi.zzgw
    public final Object zza(c cVar) throws Throwable {
        zzly zzlyVar;
        if (cVar instanceof zzly) {
            zzlyVar = (zzly) cVar;
            int i9 = zzlyVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzlyVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzlyVar = new zzly(this, cVar);
            }
        } else {
            zzlyVar = new zzly(this, cVar);
        }
        Object objE = zzlyVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzlyVar.zzc;
        if (i10 == 0) {
            kotlin.d.b(objE);
            String strZzd = zzgz.zzb(null).zzc().zzd();
            j.f(strZzd, "getPackageName(...)");
            String strZze = zzgz.zzb(null).zzc().zze();
            j.f(strZze, "getPackageUri(...)");
            zzajh zzajhVar = zza;
            zzajhVar.zzb("Received install custom app command. packageName=" + strZzd + ", fileUri=" + strZze);
            if (o.h0(strZze)) {
                throw new CommandException("INVALID_VALUE: Invalid packageUri", null);
            }
            if (o.h0(strZzd)) {
                throw new CommandException("INVALID_VALUE: Invalid packageName", null);
            }
            Uri uri = Uri.parse(strZze);
            j.f(uri, "parse(...)");
            if (!j.b(uri.getScheme(), "file")) {
                throw new CommandException("INVALID_VALUE: packageUri is not a file:/// URI", null);
            }
            if (!j.b(uri.getScheme(), "file")) {
                throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
            }
            String path = uri.getPath();
            if (path == null) {
                throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
            }
            File file = new File(path);
            if (!file.isFile()) {
                throw new CommandException("INVALID_VALUE: packageUri is not a valid file", null);
            }
            if (!j.b(file.getParentFile(), this.zzg)) {
                throw new CommandException("INVALID_VALUE: packageUri is not in the correct directory", null);
            }
            try {
                Context context = this.zzb;
                Uri uriB = FileProvider.b(context, String.valueOf(context.getPackageName()).concat(".AmapiCustomAppProvider"), file);
                j.f(uriB, "getUriForFile(...)");
                uriB.toString();
                zzajhVar.zzb("FileProvider content URI of apk file: ".concat(String.valueOf(uriB)));
                this.zzb.grantUriPermission("com.google.android.apps.work.clouddpc", uriB, 1);
                zzajhVar.zzb("Granted apk content uri permission to CloudDPC");
                zzavb zzavbVar = this.zzf;
                zzjn zzjnVarZza = zzjm.zza(zzks.zza());
                zzkk builder = zzkl.zzb();
                j.g(builder, "builder");
                zzis builder2 = zzit.zza();
                j.g(builder2, "builder");
                builder2.zza(strZzd);
                String string = uriB.toString();
                j.f(string, "toString(...)");
                builder2.zzb(string);
                zzarm zzarmVarZzA = builder2.zzA();
                j.f(zzarmVarZzA, "build(...)");
                builder.zza((zzit) zzarmVarZzA);
                zzarm zzarmVarZzA2 = builder.zzA();
                j.f(zzarmVarZzA2, "build(...)");
                zzjnVarZza.zzc((zzkl) zzarmVarZzA2);
                zzjnVarZza.zzb(zzavbVar);
                d0 d0VarZza = this.zzc.zza(zzjnVarZza.zza());
                j.f(d0VarZza, "issueCommand(...)");
                zzlyVar.zzc = 1;
                objE = e.e(d0VarZza, zzlyVar);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Exception e3) {
                throw new CommandException(e3.getMessage(), e3);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(objE);
        }
        zzkc zzkcVar = (zzkc) objE;
        j.d(zzkcVar);
        return zzkcVar;
    }
}
