package h;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import net.nimbus.note.app.SecureRepository;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f261c;

    public /* synthetic */ e(Object obj, Object obj2, int i2) {
        this.f259a = i2;
        this.f260b = obj;
        this.f261c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f259a) {
            case 0:
                ((l) ((b0.e) this.f260b).f104c).l((l.a) this.f261c);
                return;
            case 1:
                SecureRepository secureRepository = (SecureRepository) this.f260b;
                String str = (String) this.f261c;
                if (secureRepository.f580p) {
                    return;
                }
                p.f fVar = secureRepository.f567b;
                if (fVar == null) {
                    j0.g.c("statsReporter");
                    throw null;
                }
                boolean zC = false;
                if (!p.f.f621d.contains(str)) {
                    Log.w("ShellStats", "调试上报拒绝：未知事件 ".concat(str));
                } else if (fVar.f623b.e() == null) {
                    Log.w("ShellStats", "调试上报跳过 " + str + "：统计未配置");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1974326182) {
                        if (iHashCode != -1893788444) {
                            if (iHashCode == 1851495242 && str.equals("child_install_cancelled")) {
                                zC = p.f.c(fVar, str, "net.nimbus.note.app.debug", null, null, null, "user_cancelled", 28);
                            } else {
                                zC = p.f.c(fVar, str, "net.nimbus.note.app.debug", null, null, null, null, 60);
                            }
                        } else if (str.equals("child_install_failed")) {
                            zC = p.f.c(fVar, str, "net.nimbus.note.app.debug", null, null, null, "debug_manual_trigger", 28);
                        } else {
                            zC = p.f.c(fVar, str, "net.nimbus.note.app.debug", null, null, null, null, 60);
                        }
                    } else if (str.equals("child_install_succeeded")) {
                        zC = p.f.c(fVar, str, "net.nimbus.note.app.debug", Long.valueOf(jCurrentTimeMillis - 5000), Long.valueOf(jCurrentTimeMillis), 5000L, null, 32);
                    } else {
                        zC = p.f.c(fVar, str, "net.nimbus.note.app.debug", null, null, null, null, 60);
                    }
                }
                if (zC) {
                    String strConcat = "已入队：".concat(str);
                    secureRepository.f(strConcat);
                    b0.e eVar = secureRepository.f568c;
                    if (eVar == null) {
                        j0.g.c("statusBanner");
                        throw null;
                    }
                    a.j.e(eVar, q.f294d, strConcat);
                } else {
                    secureRepository.f("未配置统计（API 地址为空）");
                    b0.e eVar2 = secureRepository.f568c;
                    if (eVar2 == null) {
                        j0.g.c("statusBanner");
                        throw null;
                    }
                    a.j.e(eVar2, q.f295e, "未配置统计（API 地址为空）");
                }
                secureRepository.d();
                return;
            default:
                c cVar = (c) this.f260b;
                String str2 = (String) this.f261c;
                Activity activity = (Activity) cVar.f256b;
                Object systemService = activity.getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("vault-config.json", str2));
                Toast.makeText(activity, "已复制配置 JSON", 0).show();
                return;
        }
    }
}
