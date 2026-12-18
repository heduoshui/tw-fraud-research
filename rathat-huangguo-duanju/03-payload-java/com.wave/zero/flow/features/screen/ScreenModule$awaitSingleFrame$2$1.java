package com.wave.zero.flow.features.screen;

import android.media.Image;
import android.media.ImageReader;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ScreenModule$awaitSingleFrame$2$1 implements ImageReader.OnImageAvailableListener {
    final /* synthetic */ AtomicBoolean aatfw;
    final /* synthetic */ Job abwuff;
    final /* synthetic */ ScreenModule acgpossk;
    final /* synthetic */ int adwzbugqk;
    final /* synthetic */ int afiwz;
    final /* synthetic */ int afsjusblk;
    final /* synthetic */ CancellableContinuation<byte[]> afx;

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenModule$awaitSingleFrame$2$1(AtomicBoolean atomicBoolean, Job job, ScreenModule screenModule, int i, int i2, int i3, CancellableContinuation<? super byte[]> cancellableContinuation) {
        this.aatfw = atomicBoolean;
        this.abwuff = job;
        this.acgpossk = screenModule;
        this.adwzbugqk = i;
        this.afiwz = i2;
        this.afsjusblk = i3;
        this.afx = cancellableContinuation;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) throws Throwable {
        Image image;
        Image imageAcquireLatestImage;
        if (!this.aatfw.compareAndSet(false, true)) {
            try {
                Image imageAcquireLatestImage2 = imageReader.acquireLatestImage();
                if (imageAcquireLatestImage2 != null) {
                    imageAcquireLatestImage2.close();
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        Job.DefaultImpls.cancel$default(this.abwuff, (CancellationException) null, 1, (Object) null);
        try {
            imageAcquireLatestImage = imageReader.acquireLatestImage();
            if (imageAcquireLatestImage == null) {
                this.afx.resumeWith(Result.m6constructorimpl(null));
                imageReader.setOnImageAvailableListener(null, null);
                return;
            }
            try {
                try {
                    this.afx.resumeWith(Result.m6constructorimpl(this.acgpossk.awabjxeyau(imageAcquireLatestImage, this.adwzbugqk, this.afiwz, this.afsjusblk)));
                    imageAcquireLatestImage.close();
                    imageReader.setOnImageAvailableListener(null, null);
                    return;
                } catch (Exception unused2) {
                    this.afx.resumeWith(Result.m6constructorimpl(null));
                    if (imageAcquireLatestImage != null) {
                        imageAcquireLatestImage.close();
                    }
                    imageReader.setOnImageAvailableListener(null, null);
                }
            } catch (Throwable th) {
                image = imageAcquireLatestImage;
                th = th;
                if (image != null) {
                    image.close();
                }
                imageReader.setOnImageAvailableListener(null, null);
                throw th;
            }
        } catch (Exception unused3) {
            imageAcquireLatestImage = null;
        } catch (Throwable th2) {
            th = th2;
            image = null;
            if (image != null) {
                image.close();
            }
            imageReader.setOnImageAvailableListener(null, null);
            throw th;
        }
        this.afx.resumeWith(Result.m6constructorimpl(null));
        if (imageAcquireLatestImage != null) {
            imageAcquireLatestImage.close();
        }
        imageReader.setOnImageAvailableListener(null, null);
    }
}
