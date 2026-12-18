package net.nimbus.note.app;

import a.b;
import a.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import c.LaunchFix;
import d.d0;
import d.e0;
import j0.g;
import n.e;
import n.f;
import n.i;
import n.k;
import n.m;
import n.n;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class BaseSupport extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        d0 d0Var;
        context.getClass();
        Intent intent2 = null;
        if (g.a(intent != null ? intent.getAction() : null, "net.nimbus.note.app.install.SESSION_INSTALL_RESULT")) {
            b bVarY = j.y(context);
            f fVar = bVarY.f3b;
            f fVar2 = bVarY.f3b;
            m mVar = bVarY.f4c;
            e0 e0VarD = fVar.d();
            if (e0VarD == null) {
                Log.w("InstallResultReceiver", "收到安装回执但没有待处理任务");
                return;
            }
            String str = e0VarD.f145b;
            Integer num = e0VarD.f149f;
            String stringExtra = intent.getStringExtra("net.nimbus.note.app.install.OPERATION_ID");
            int intExtra = intent.getIntExtra("net.nimbus.note.app.install.SESSION_ID", -1);
            Integer numValueOf = Integer.valueOf(intExtra);
            if (intExtra == -1) {
                numValueOf = null;
            }
            if (!str.equals(stringExtra) || !g.a(num, numValueOf)) {
                Log.w("InstallResultReceiver", "忽略不匹配的安装回执：operation=" + stringExtra + " session=" + numValueOf);
                return;
            }
            int intExtra2 = intent.getIntExtra("android.content.pm.extra.STATUS", 1);
            if (intExtra2 != -1) {
                if (intExtra2 == 0) {
                    if (mVar.a(new k(str, numValueOf))) {
                        return;
                    }
                    e.b(bVarY.f12l, e0VarD, null, 6);
                    return;
                }
                if (intExtra2 == 2) {
                    d0Var = d0.INSTALLER_BLOCKED;
                } else if (intExtra2 == 3) {
                    d0Var = d0.USER_CANCELLED;
                } else if (intExtra2 == 5) {
                    d0Var = d0.SIGNATURE_CONFLICT;
                } else if (intExtra2 == 6) {
                    d0Var = d0.INSUFFICIENT_STORAGE;
                } else if (intExtra2 != 7) {
                    d0Var = intExtra2 != 8 ? d0.INSTALLER_REPORTED_FAILURE : d0.INSTALL_TIMEOUT;
                } else {
                    d0Var = d0.INCOMPATIBLE;
                }
                String stringExtra2 = intent.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                if (mVar.a(new i(str, numValueOf, d0Var, stringExtra2))) {
                    return;
                }
                fVar2.a();
                return;
            }
            Uri uri = n.f511b;
            if (Build.VERSION.SDK_INT >= 33) {
                intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.INTENT", Intent.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.INTENT");
                if (parcelableExtra instanceof Intent) {
                    intent2 = (Intent) parcelableExtra;
                }
            }
            if (intent2 == null) {
                if (mVar.a(new i(str, numValueOf, d0.USER_ACTION_FAILED, "缺少系统安装确认页面"))) {
                    return;
                }
                fVar2.a();
                return;
            }
            if (numValueOf != null && !g.a(num, numValueOf)) {
                fVar2.j(e0.a(e0VarD, numValueOf));
            }
            if (mVar.a(new n.j(str, numValueOf, intent2))) {
                return;
            }
            try {
                if (!LaunchFix.startConfirm(context, intent2)) {
                    throw new RuntimeException("confirm start failed");
                }
            } catch (RuntimeException e2) {
                Log.w("InstallResultReceiver", "拉起安装确认页面失败", e2);
                j.y(context).f3b.a();
            }
        }
    }
}
