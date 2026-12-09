package com.badlogic.gdx.physics.box2d.joints;

import com.badlogic.gdx.physics.box2d.Joint;
import com.badlogic.gdx.physics.box2d.World;

/* JADX INFO: loaded from: classes3.dex */
public class GearJoint extends Joint {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Joint f33514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Joint f33515k;

    public GearJoint(World world, long j10, Joint joint, Joint joint2) {
        super(world, j10);
        this.f33514j = joint;
        this.f33515k = joint2;
    }
}
