// SPDX-License-Identifier: GPL-3.0-only
// Copyright 2026 Tectra team. Original source.
package tectra.manualwaves;

import arc.Core;
import arc.Events;
import mindustry.Vars;
import mindustry.content.Planets;
import mindustry.core.GameState;
import mindustry.game.Rules;
import mindustry.game.EventType;
import mindustry.mod.Mod;

/** Local Serpulo defense campaign accessibility option. No networking, no reflection. */
public final class ManualWaves extends Mod {
    public static final String key = "tectra-manual-waves-enabled";
    private Rules owned;
    private GameState ownedState;

    public static boolean eligible(GameState s, boolean multiplayer, boolean enabled){
        if(!enabled || multiplayer || s == null || !s.isGame() || s.gameOver || s.isEditor()) return false;
        Rules r = s.rules;
        return r != null && s.isCampaign() && r.sector.planet == Planets.serpulo
            && r.waves && r.waveSending && !r.pvp && !r.attackMode;
    }

    /** Restore only the same rule object we changed, never override an unrelated map. */
    public void restore(){
        if(owned != null && ownedState != null && ownedState.rules == owned) owned.waveTimer = true;
        owned = null;
        ownedState = null;
    }

    public void tick(GameState s, boolean multiplayer, boolean enabled){
        if(owned != null && (s != ownedState || s.rules != owned)){
            // Old map no longer current: do not touch newly loaded rules.
            owned = null;
            ownedState = null;
        }
        if(!eligible(s, multiplayer, enabled)){
            restore();
            return;
        }
        Rules r = s.rules;
        if(r.waveTimer){
            owned = r;
            ownedState = s;
            r.waveTimer = false;
        }
        // Even with a stopped timer, the native engine sends waves at zero.
        // Leave native already-manual maps alone; adjust only a rule we own.
        if(owned == r && s.wavetime <= 0f) s.wavetime = Math.max(60f, r.waveSpacing);
    }

    private void update(){
        // Never modify network games or remote peers. The headless QA harness runs offline.
        tick(Vars.state, Vars.net == null || Vars.net.active(), Core.settings.getBool(key, true));
    }

    @Override public void init(){
        Core.settings.defaults(key, true);
        Events.run(EventType.Trigger.update, this::update);
        // Native engine can reapply rules; re-evaluate immediately before its game update.
        Events.run(EventType.Trigger.beforeGameUpdate, this::update);
        Events.on(EventType.SaveWriteEvent.class, e -> restore());
        if(!Vars.headless){
            Events.on(EventType.ClientLoadEvent.class, e ->
                Vars.ui.settings.addCategory(Core.bundle.get("tectra.manualwaves.title", "Manual Campaign Waves"),
                    table -> table.checkPref(key, true, value -> { if(!value) restore(); })));
        }
    }
}
