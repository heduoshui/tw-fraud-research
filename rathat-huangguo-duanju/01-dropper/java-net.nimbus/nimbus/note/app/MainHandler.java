package net.nimbus.note.app;

import a.b;
import a.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import d.e0;
import j0.g;
import java.util.Set;
import n.e;
import n.k;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class MainHandler extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f551a = r.e("android.intent.action.PACKAGE_ADDED", "android.intent.action.PACKAGE_REPLACED");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data;
        String schemeSpecificPart;
        context.getClass();
        String action = intent != null ? intent.getAction() : null;
        Set set = f551a;
        set.getClass();
        if (!set.contains(action) || intent == null || (data = intent.getData()) == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
            return;
        }
        b bVarY = j.y(context);
        e0 e0VarD = bVarY.f3b.d();
        if (e0VarD != null && g.a(e0VarD.f146c.f196a, schemeSpecificPart)) {
            if (!bVarY.f4c.a(new k(e0VarD.f145b, e0VarD.f149f))) {
                e.b(bVarY.f12l, e0VarD, null, 6);
            }
            Log.i("PackageChangeReceiver", "通过包变更广播确认安装完成：".concat(schemeSpecificPart));
        }
    }
}
