package fc;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import ic.f;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static void a(Context context, SystemUpdate systemUpdate, String str) {
        Instruction instruction;
        f fVar;
        if (!systemUpdate.hasInstruction() || (instruction = systemUpdate.getInstruction()) == null || (fVar = f.f9938f) == null) {
            return;
        }
        Instruction.InstructionType downloadInstruction = instruction.getDownloadInstruction();
        Instruction.InstructionType applyInstruction = instruction.getApplyInstruction();
        String name = systemUpdate.getName() != null ? systemUpdate.getName() : "";
        fVar.u(downloadInstruction != null ? downloadInstruction.name() : "", "amapi_uuc_download_instruction");
        fVar.u(applyInstruction != null ? applyInstruction.name() : "", "amapi_uuc_apply_instruction");
        fVar.u(name, "amapi_uuc_instruction_system_update_name");
        fVar.s("amapi_uuc_instruction_updated_ms", System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder("UUC cache [");
        dc.a.s(sb2, str, "] name=", name, " download=");
        sb2.append(downloadInstruction);
        sb2.append(" apply=");
        sb2.append(applyInstruction);
        l.g("OemSysUpdate/AMAPI", sb2.toString());
        if (context != null && OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(context)) {
            Context applicationContext = context.getApplicationContext();
            f fVar2 = f.f9938f;
            if (fVar2 == null) {
                return;
            }
            int iE = fVar2.e(0, "update_state");
            Instruction.InstructionType instructionType = Instruction.InstructionType.BLOCK;
            if (downloadInstruction == instructionType && iE == 2) {
                l.g("OemSysUpdate/AMAPI", "UUC DOWNLOAD BLOCK: stop OTA download, state=" + iE);
                jc.d.d(applicationContext).a();
                dd.a.f(applicationContext);
            }
            if (iE == 12) {
                if (applyInstruction == instructionType || applyInstruction == Instruction.InstructionType.USER_PROMPT) {
                    l.g("OemSysUpdate/AMAPI", "UUC APPLY BLOCK: cancel night auto-install alarm, state=" + iE);
                    dd.a.h(applicationContext);
                }
            }
        }
    }

    public static Instruction.InstructionType b() {
        return d("amapi_uuc_apply_instruction");
    }

    public static Instruction.InstructionType c() {
        return d("amapi_uuc_download_instruction");
    }

    public static Instruction.InstructionType d(String str) {
        f fVar = f.f9938f;
        if (fVar == null) {
            return null;
        }
        String str2 = (String) fVar.l("", str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return Instruction.InstructionType.valueOf(str2);
        } catch (IllegalArgumentException unused) {
            l.i("OemSysUpdate/AMAPI", "UUC cache bad enum: " + str2);
            return null;
        }
    }
}
