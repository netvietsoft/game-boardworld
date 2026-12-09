package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.math.d;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.t0;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class TooltipManager {
    private static Files files;
    private static TooltipManager instance;
    Tooltip showTooltip;
    public float initialTime = 2.0f;
    public float subsequentTime = 0.0f;
    public float resetTime = 1.5f;
    public boolean enabled = true;
    public boolean animations = true;
    public float maxWidth = 2.1474836E9f;
    public float offsetX = 15.0f;
    public float offsetY = 19.0f;
    public float edgeDistance = 7.0f;
    final com.badlogic.gdx.utils.b<Tooltip> shown = new com.badlogic.gdx.utils.b<>();
    float time = this.initialTime;
    final t0.a resetTask = new a();
    final t0.a showTask = new b();

    public class a extends t0.a {
        public a() {
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            TooltipManager tooltipManager = TooltipManager.this;
            tooltipManager.time = tooltipManager.initialTime;
        }
    }

    public class b extends t0.a {
        public b() {
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            Actor actor;
            Stage stage;
            Tooltip tooltip = TooltipManager.this.showTooltip;
            if (tooltip == null || (actor = tooltip.targetActor) == null || (stage = actor.getStage()) == null) {
                return;
            }
            stage.addActor(TooltipManager.this.showTooltip.container);
            TooltipManager.this.showTooltip.container.toFront();
            TooltipManager tooltipManager = TooltipManager.this;
            tooltipManager.shown.a(tooltipManager.showTooltip);
            TooltipManager.this.showTooltip.container.clearActions();
            TooltipManager tooltipManager2 = TooltipManager.this;
            tooltipManager2.showAction(tooltipManager2.showTooltip);
            TooltipManager tooltipManager3 = TooltipManager.this;
            if (tooltipManager3.showTooltip.instant) {
                return;
            }
            tooltipManager3.time = tooltipManager3.subsequentTime;
            tooltipManager3.resetTask.cancel();
        }
    }

    public static TooltipManager getInstance() {
        Files files2 = files;
        if (files2 == null || files2 != g.f64391e) {
            files = g.f64391e;
            instance = new TooltipManager();
        }
        return instance;
    }

    public void enter(Tooltip tooltip) {
        this.showTooltip = tooltip;
        this.showTask.cancel();
        if (this.enabled || tooltip.always) {
            float f10 = this.time;
            if (f10 == 0.0f || tooltip.instant) {
                this.showTask.run();
            } else {
                t0.c(this.showTask, f10);
            }
        }
    }

    public void hide(Tooltip tooltip) {
        this.showTooltip = null;
        this.showTask.cancel();
        if (tooltip.container.hasParent()) {
            this.shown.v(tooltip, true);
            hideAction(tooltip);
            this.resetTask.cancel();
            t0.c(this.resetTask, this.resetTime);
        }
    }

    public void hideAction(Tooltip tooltip) {
        Group group = tooltip.container;
        d dVar = d.f33351e;
        group.addAction(Actions.sequence(Actions.parallel(Actions.alpha(0.2f, 0.2f, dVar), Actions.scaleTo(0.05f, 0.05f, 0.2f, dVar)), Actions.removeActor()));
    }

    public void hideAll() {
        this.resetTask.cancel();
        this.showTask.cancel();
        this.time = this.initialTime;
        this.showTooltip = null;
        com.badlogic.gdx.utils.b.C0105b<Tooltip> it = this.shown.iterator();
        while (it.hasNext()) {
            it.next().hide();
        }
        this.shown.clear();
    }

    public void instant() {
        this.time = 0.0f;
        this.showTask.run();
        this.showTask.cancel();
    }

    public void showAction(Tooltip tooltip) {
        float f10;
        if (this.animations) {
            f10 = this.time > 0.0f ? 0.5f : 0.15f;
        } else {
            f10 = 0.1f;
        }
        tooltip.container.setTransform(true);
        tooltip.container.getColor().f32883a = 0.2f;
        tooltip.container.setScale(0.05f);
        Group group = tooltip.container;
        d dVar = d.f33351e;
        group.addAction(Actions.parallel(Actions.fadeIn(f10, dVar), Actions.scaleTo(1.0f, 1.0f, f10, dVar)));
    }

    public void touchDown(Tooltip tooltip) {
        this.showTask.cancel();
        if (tooltip.container.remove()) {
            this.resetTask.cancel();
        }
        this.resetTask.run();
        if (this.enabled || tooltip.always) {
            this.showTooltip = tooltip;
            t0.c(this.showTask, this.time);
        }
    }
}
