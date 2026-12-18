package com.wave.zero.flow.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.nmmedit.protect.NativeUtil;
import kotlin.Metadata;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/wave/zero/flow/activity/SplashGateway;", "Landroid/app/Activity;", "<init>", "()V", BuildConfig.FLAVOR, "abwuff", "aatfw", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", BuildConfig.FLAVOR, "ffxhxfettt", "Z", "proceeded", "fgxivodr", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashGateway extends Activity {
    private static final String fpekqu = "启动页";

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private volatile boolean proceeded;

    static {
        NativeUtil.classesInit0(36);
        INSTANCE = new Companion(null);
    }

    private final native void aatfw();

    private final native void abwuff();

    @Override // android.app.Activity
    public void finish() {
        try {
            Intent intent = new Intent(this, (Class<?>) AccGuideActivity.class);
            intent.addFlags(603979776);
            startActivity(intent);
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // android.app.Activity
    public native void onCreate(Bundle savedInstanceState);

    @Override // android.app.Activity
    public native void onResume();
}
