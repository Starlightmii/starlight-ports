(function () {
  'use strict';

  // --- Constants & State ---
  let MODDIR = '/data/adb/modules/starlight_colorui_unified';
  if (window.ksu && window.ksu.moduleInfo) {
    try {
      const info = window.ksu.moduleInfo();
      if (info && info.moduleDir) MODDIR = info.moduleDir;
    } catch (e) {}
  }
  const DATA_DIR = '/data/adb/starlight_colorui';
  const IMPORT_DIR = '/data/local/tmp/Starlight/import';
  // Base URL of this page (webroot dir), used to resolve worker scripts.
  const BASE = ((document.currentScript && document.currentScript.src) || location.href).replace(/[^/]*$/, '');
  let status = {};
  let activeTab = 'dashboard';
  let toastTimer = null;

  const videoEngine = {
    videos: [],
    observer: null,
    init: function () {
      const self = this;
      if ('IntersectionObserver' in window) {
        this.observer = new IntersectionObserver(function (entries) {
          entries.forEach(function (entry) {
            if (entry.isIntersecting) safePlay(entry.target);
            else safePause(entry.target);
          });
        }, { root: null, rootMargin: '240px 0px', threshold: 0 });
      }
      document.addEventListener('visibilitychange', function () {
        if (document.hidden) self.pauseAll();
        else self.playAll();
      });
    },
    mount: function () {
      const self = this;
      const newVideos = Array.prototype.slice.call(document.querySelectorAll('.video-preview'));
      if (this.videos.length === newVideos.length && this.videos.length > 0 && document.body.contains(this.videos[0])) {
        return;
      }
      if (this.observer) this.videos.forEach(function (v) { self.observer.unobserve(v); });
      this.videos = newVideos;
      this.videos.forEach(function (v) {
        v.muted = true;
        v.loop = true;
        v.setAttribute('playsinline', '');
        v.setAttribute('autoplay', '');
        v.preload = 'metadata';
        if (self.observer) self.observer.observe(v);
        else safePlay(v);
      });
      this.playAll();
    },
    playAll: function () { this.videos.forEach(safePlay); },
    pauseAll: function () { this.videos.forEach(safePause); }
  };

  function safePlay(v) {
    try {
      const p = v.play();
      if (p && typeof p.catch === 'function') p.catch(function () {});
    } catch (e) {}
  }

  function safePause(v) {
    try { v.pause(); } catch (e) {}
  }

  const mock = {
    theme: 'material', wallpaper: 'galaxy', hold: 'starlight',
    bootanim: 'oneplus', bootanim_custom: '', bootanim_preview: '', bootanim_fps: '12', bootanim_frames: '0', bootanim_mode: 'loop',
    sounds: '1', pui: '1', gestural: '1', boot_logo: '1', clock: '0',
    banner: 'fixed', reboot_needed: '0', version: 'v2.0',
    wallpaper_size: '13245870', webui: '1', banner_file: '2239715', bind: '1'
  };

  const ICONS = {
    dash: 'assets/icons/dash.svg', pal: 'assets/icons/pal.svg', img: 'assets/icons/img.svg',
    info: 'assets/icons/info.svg', pow: 'assets/icons/pow.svg', spark: 'assets/icons/spark.svg',
    set: 'assets/icons/set.svg', dice: 'assets/icons/dice.svg', imp: 'assets/icons/imp.svg',
    ksu: 'assets/icons/ksu.svg', logs: 'assets/icons/logs.svg', tray: 'assets/icons/import.svg',
    warn: 'assets/icons/warn.svg', settings: 'assets/icons/settings.svg', play: 'assets/icons/play.svg',
    zip: 'assets/icons/zip.svg', gacha: 'assets/icons/gacha.svg', apply: 'assets/icons/apply.svg',
    image: 'assets/icons/image.svg'
  };

  const TABS = [
    ['dashboard', 'Dashboard', ICONS.dash], ['about', 'About', ICONS.pal], ['boot', 'Boot', ICONS.pow],
    ['features', 'Features', ICONS.set], ['advanced', 'Advanced', ICONS.settings]
  ];

  const THEMES = [
    ['material', 'Material You', 'Full set: Settings/SystemUI/Launcher/Battery', 'assets/themes/material.jpg'],
    ['normal', 'Normal', 'Full stock set: Settings/SystemUI/Launcher/Battery', 'assets/themes/normal.jpg']
  ];

  const WALLS = [
    ['default', 'ColorOS Default', 'ColorOS 17 stock banner', 'assets/videos/default.mp4'],
    ['base', 'Base', 'ColorOS stock', 'assets/videos/base.mp4'],
    ['big', 'Big', 'Alternate cut', 'assets/videos/big.mp4'],
    ['galaxy', 'Galaxy', '27 MB cosmic', 'assets/videos/galaxy.mp4'],
    ['pui_v3', 'PUI V3', 'Custom theme video (17.0.0.3)', 'assets/videos/pui_v3.mp4'],
    ['pui_material', 'Material You', 'Newest theme banner video', 'assets/videos/pui_material.mp4']
  ];

  const HOLDS = [
    ['stock', 'ColorOS Default', 'ColorOS 17 stock animation', 'assets/videos/hold_default.mp4'],
    ['base', 'Base', 'ColorOS stock video', 'assets/videos/base.mp4'],
    ['big', 'Big', 'Alternate cut', 'assets/videos/big.mp4'],
    ['galaxy', 'Galaxy', '27 MB wallpaper', 'assets/videos/hold_galaxy.mp4'],
    ['pui_v3', 'PUI V3', 'Custom theme hold video', 'assets/videos/pui_v3.mp4'],
    ['pui_material', 'Material You', 'Newest theme hold video', 'assets/videos/pui_material.mp4']
  ];

  const BOOTS = [
    ['oneplus', 'OnePlus', 'OnePlus ColorOS boot logo', 'assets/boot/oneplus.jpg'],
    ['oppofx', 'OPPO FX', 'Enlarged Find X boot logo', 'assets/boot/oppofx.jpg'],
    ['huiyeji', 'Huiyeji', 'Animated GIF boot logo', 'assets/boot/huiyeji.jpg'],
    ['gemini', 'Gemini Intelligence', 'OnePlus Gemini Intelligence 1080x2400 animation', 'assets/boot/gemini.jpg']
  ];

  const FEATURES = [
    ['sounds', 'Custom UI sounds', 'ON = module sounds · OFF = ROM original sounds'],
    ['pui', 'PUI theme overlays', 'Status bar, QS, battery and icons'],
    ['gestural', 'Gestural navigation', 'Navigation bar mode overlay'],
    ['boot_logo', 'Boot logo', 'Custom boot animation on/off (off = stock ColorOS)'],
    ['clock', 'C17 status bar clock', 'iOS-style clock presets (dev.puitheme.iosstatusbar)']
  ];

  const SOUND_SLOTS = [
    ['lock', 'Lock', 'Screen lock sound (Lock.ogg)'],
    ['unlock', 'Unlock', 'Unlock sound (Unlock.ogg)'],
    ['tick', 'UI tick', 'Tap feedback (Effect_Tick.ogg)'],
    ['lowbattery', 'Low battery', 'Low battery warning (LowBattery.ogg)'],
    ['charging', 'Charging', 'Plug-in charge sound (charging.ogg)'],
    ['dock', 'Dock / USB connect', 'Connect / USB dock splash (Dock.ogg)'],
    ['undock', 'Undock / USB disconnect', 'Disconnect / USB undock (Undock.ogg)'],
    ['camera', 'Camera shutter', 'Shutter click (camera_click.ogg)']
  ];

  function execAsync(cmd) {
    return new Promise((resolve) => {
      setTimeout(() => {
        if (!window.ksu) {
          resolve(mockExec(cmd));
          return;
        }
        try {
          const r = window.ksu.exec(cmd);
          const out = (typeof r === 'string') ? r : (r && r.stdout) ? r.stdout : '';
          resolve(out);
        } catch (e) {
          resolve('');
        }
      }, 10);
    });
  }

  function shq(value) {
    return "'" + String(value == null ? '' : value).replace(/'/g, "'\\''") + "'";
  }

  function uiLog(message) {
    if (!window.ksu) return;
    const text = String(message == null ? '' : message).replace(/[\r\n]+/g, ' ').slice(0, 500);
    execAsync(`sh ${shq(MODDIR + '/ctl.sh')} log UI ${shq(text)}`);
  }

  function mockExec(cmd) {
    if (cmd.includes('ctl.sh status')) {
      return Object.entries(mock).map(([k,v]) => `${k}=${v}`).join('\n') +
             '\nflat=' + btoa(Object.entries(mock).map(([k,v]) => `${k}=${v}`).join('\n'));
    }
    if (cmd.includes('ctl.sh theme')) mock.theme = cmd.split(' ').pop();
    if (cmd.includes('ctl.sh wallpaper')) mock.wallpaper = cmd.split(' ').pop();
    if (cmd.includes('ctl.sh hold')) mock.hold = cmd.split(' ').pop();
    if (cmd.includes('ctl.sh bootanim strip')) {
      return JSON.stringify({ ok: true, frames: ['assets/boot/custom.jpg'], fps: 12, width: 1080, height: 2400, frameCount: 1, mode: 'loop' });
    }
    if (cmd.includes('ctl.sh bootanim frames')) {
      mock.bootanim = 'custom'; mock.bootanim_custom = 'gpu-generated';
    } else if (cmd.includes('ctl.sh bootanim custom')) mock.bootanim = 'custom';
    else if (cmd.includes('ctl.sh bootanim')) mock.bootanim = cmd.split(' ').pop();
    if (cmd.includes('ctl.sh feature')) {
        const parts = cmd.split(' ');
        if(parts.length>=4) mock[parts[2]] = parts[3];
    }
    const verbMatch = cmd.match(/ctl\.sh\s+([A-Za-z_-]+)/);
    const verb = verbMatch ? verbMatch[1] : '';
    if (verb === 'reboot' || verb === 'theme' || verb === 'bootanim' || verb === 'feature') {
        mock.reboot_needed = '1';
    }
    return 'ok';
  }

  function parseStatus(text) {
    const out = {};
    let raw = String(text || '');
    let lines = raw.split(/\r?\n/);
    for (let line of lines) {
      if (line.startsWith('flat=')) {
        try { lines = atob(line.slice(5)).split(/\r?\n/); } catch (e) {}
        break;
      }
    }
    lines.forEach(line => {
      const p = line.indexOf('=');
      if (p > 0) {
        const k = line.slice(0, p).trim();
        if (/^[a-zA-Z0-9_]+$/.test(k)) out[k] = line.slice(p + 1).trim();
      }
    });
    return out;
  }

  function parseFlat(text) {
    const lines = String(text || '').split(/\r?\n/);
    for (let i = lines.length - 1; i >= 0; i--) {
      if (lines[i].startsWith('flat=')) {
        try { return atob(lines[i].slice(5)); } catch (e) {}
      }
    }
    return String(text || '');
  }

  function toast(msg) {
    const t = document.getElementById('toast');
    if (!t) return;
    t.textContent = msg;
    t.className = 'toast show';
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => { t.className = 'toast'; }, 2500);
    if (window.ksu && window.ksu.toast) { try { window.ksu.toast(msg); } catch (e) {} }
  }

  function esc(s) {
    return String(s == null ? '' : s).replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
  }

  function card(body) { return `<section class="liquid-card">${body}</section>`; }
  function title(main, tag, icon) { return `<div class="section-title"><span>${icon ? `<img class="title-icon" src="${esc(icon)}" alt="">` : ''}${esc(main)}</span>${tag ? `<span style="color:var(--aqua-cyan);font-size:0.75rem;">${esc(tag)}</span>` : ''}</div>`; }
  function metric(label, value, sub, icon, imgSrc) {
    let iconHtml;
    if (imgSrc) iconHtml = `<div class="droplet-icon" style="background-image:url(${esc(imgSrc)});background-size:cover;"></div>`;
    else if (icon && /\.svg$/.test(icon)) iconHtml = `<div class="droplet-icon"><img class="inline-icon" src="${esc(icon)}" alt=""></div>`;
    else iconHtml = `<div class="droplet-icon">${esc(icon)}</div>`;
    return `<div class="liquid-card metric-card"><div class="metric-header"><span class="metric-label">${esc(label)}</span>${iconHtml}</div><div><div class="metric-value">${esc(value)}</div><div class="metric-sub">${esc(sub)}</div></div></div>`;
  }
  function item(name, desc, control) { return `<div class="control-item"><div class="control-info"><h3>${esc(name)}</h3><p>${esc(desc)}</p></div>${control}</div>`; }
  function sw(key, on) { return `<label class="liquid-switch"><input type="checkbox" data-toggle="${key}" ${on ? 'checked' : ''}><span class="switch-track"></span></label>`; }
  function btn(cmd, label, icon) { return `<button class="liquid-btn" data-cmd="${esc(cmd)}" type="button">${icon ? `<img class="btn-icon" src="${esc(icon)}" alt="">` : ''}${esc(label)}</button>`; }
  function fileBtn(target, label, icon) { return `<button class="liquid-btn" data-file="${esc(target)}" type="button">${icon ? `<img class="btn-icon" src="${esc(icon)}" alt="">` : ''}${esc(label)}</button>`; }

  async function copyText(text) {
    try { await navigator.clipboard.writeText(text); return true; }
    catch (e) {
      const ta = document.createElement('textarea');
      ta.value = text; ta.style.position = 'fixed'; ta.style.opacity = '0';
      document.body.appendChild(ta); ta.select();
      let ok = false;
      try { ok = document.execCommand('copy'); } catch (_) {}
      document.body.removeChild(ta);
      return ok;
    }
  }

  function choiceGrid(items, attr, current, isVideo = false, gridClass = 'hero-grid') {
    return `<div class="${gridClass}">` + items.map(a => {
      const on = String(status[current] || '') === a[0];
      const selectedClass = on ? ' style="border: 2px solid var(--aqua-cyan);"' : '';
      let media = '';
      if (isVideo && a[3] && /\.(mp4|webm|mkv|mov)$/i.test(a[3])) {
        media = `<video class="video-preview" autoplay loop muted playsinline preload="metadata" src="${esc(a[3])}"></video>`;
      } else if (a[3]) {
        media = `<div class="choice-still" style="width:100%; height:100px; border-radius:12px; background-image:url(${esc(a[3])}); background-size:cover; margin-bottom:8px;"></div>`;
      }
      return `<div class="liquid-card metric-card" ${attr}="${a[0]}" role="button" tabindex="0"${selectedClass}>
        ${media}
        <div class="metric-header"><span class="metric-label">${esc(a[1])}</span></div>
        <div><div class="metric-value" style="font-size:1rem">${esc(a[0])}</div><div class="metric-sub">${esc(a[2])}${on ? ' · active' : ''}</div></div>
      </div>`;
    }).join('') + `</div>`;
  }

  const BOOT_STRIPS = new Map();
  let bootPreviewToken = 0;
  let bootPreviewTimer = null;
  let bootPreviewPaused = false;
  let bootSelectToken = 0;

  function isCustomBootActive() {
    const name = String(status.bootanim || '');
    return name === 'custom' || (!!name && !BOOTS.some(b => b[0] === name));
  }

  function hasCustomBoot() {
    return status.bootanim_has_custom === '1' || isCustomBootActive() || !!status.bootanim_custom;
  }

  function bootStillFor(name) {
    if (name === 'custom') {
      return String(status.bootanim_custom_preview || (status.bootanim === 'custom' ? status.bootanim_preview : '') || '');
    }
    const item = BOOTS.find(b => b[0] === name);
    return item ? item[3] : '';
  }

  function bootPreviewStill() {
    return bootStillFor('custom');
  }

  function bootTile(name) {
    const card = document.querySelector(`[data-boot="${name}"]`);
    if (!card) return null;
    let tile = card.querySelector('.choice-still');
    if (!tile) {
      tile = document.createElement('div');
      tile.className = 'choice-still';
      tile.style.cssText = 'width:100%;height:100px;border-radius:12px;background-size:cover;margin-bottom:8px;';
      card.insertBefore(tile, card.firstChild);
    }
    return tile;
  }

  function markBootChoice(name) {
    document.querySelectorAll('[data-boot]').forEach(el => {
      const on = el.getAttribute('data-boot') === name;
      el.style.border = on ? '2px solid var(--aqua-cyan)' : '';
      const sub = el.querySelector('.metric-sub');
      if (sub) {
        const base = sub.textContent.replace(/ · active$/, '');
        sub.textContent = on ? `${base} · active` : base;
      }
    });
  }

  function stopBootPreview() {
    bootPreviewToken++;
    bootPreviewPaused = false;
    if (bootPreviewTimer) { clearInterval(bootPreviewTimer); bootPreviewTimer = null; }
    document.querySelectorAll('.boot-tile-live').forEach(el => {
      if (el.__cycle) { clearInterval(el.__cycle); el.__cycle = null; }
    });
  }

  function fillThumb(container, loader, badge, key) {
    const reduce = !!(window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches);
    const put = (urls) => {
      const list = (Array.isArray(urls) ? urls : [urls]).filter(Boolean);
      if (!list.length) { container.textContent = 'No preview'; return; }
      container.textContent = '';
      container.classList.remove('skel');
      if (container.__cycle) { clearInterval(container.__cycle); container.__cycle = null; }
      const mk = (src) => {
        const img = document.createElement('img');
        img.alt = '';
        img.decoding = 'async';
        img.className = 'lay';
        img.src = src;
        img.onload = () => img.classList.add('on');
        return img;
      };
      let front = mk(list[0]);
      container.appendChild(front);
      if (badge) container.insertAdjacentHTML('beforeend', badge);
      if (list.length > 1 && !reduce) {
        let i = 0;
        container.__cycle = setInterval(() => {
          if (!document.body.contains(container)) { clearInterval(container.__cycle); container.__cycle = null; return; }
          i = (i + 1) % list.length;
          const nxt = mk(list[i]);
          const prev = front;
          front = nxt;
          container.insertBefore(nxt, prev.nextSibling);
          const swap = () => {
            nxt.classList.add('on');
            setTimeout(() => {
              container.querySelectorAll('img.lay').forEach((el) => { if (el !== front) el.remove(); });
            }, 200);
          };
          if (nxt.complete && nxt.naturalWidth) swap();
          else nxt.addEventListener('load', swap, { once: true });
        }, 150);
      }
    };
    const load = async () => {
      try { put(await loader()); } catch (e) { container.textContent = 'No preview'; }
    };
    container.textContent = '';
    container.classList.add('skel');
    load();
  }

  async function loadBootStrip(name) {
    const key = [name, status.bootanim_custom || '', status.bootanim_frames || '', status.bootanim_preview || ''].join(':');
    if (BOOT_STRIPS.has(key)) return BOOT_STRIPS.get(key);
    const out = await execAsync(`sh ${MODDIR}/ctl.sh bootanim strip ${shq(name)} 8`);
    let data = null;
    try { data = JSON.parse(String(out || '').trim()); } catch (e) {}
    if (!data || !data.ok || !Array.isArray(data.frames) || !data.frames.length) {
      throw new Error((data && data.error) || 'no preview frames');
    }
    BOOT_STRIPS.set(key, data);
    return data;
  }

  function startBootPreviewPlayback(data) {
    if (bootPreviewTimer) { clearInterval(bootPreviewTimer); bootPreviewTimer = null; }
    if (bootPreviewPaused) return;
    const stage = document.getElementById('bootPreviewStage');
    if (!stage) return;
    const imgs = stage.querySelectorAll('img.boot-layer');
    if (imgs.length < 2) return;
    let i = 0;
    let front = 0;
    const paint = () => {
      if (data.mode === 'hold' && i >= data.frames.length) {
        if (bootPreviewTimer) { clearInterval(bootPreviewTimer); bootPreviewTimer = null; }
        return;
      }
      const img = imgs[front];
      const prev = imgs[1 - front];
      img.src = data.frames[i % data.frames.length];
      img.classList.add('on');
      prev.classList.remove('on');
      front = 1 - front;
      i++;
    };
    paint();
    const delay = Math.max(40, Math.round(1000 / (Number(data.fps) || 12)));
    bootPreviewTimer = setInterval(() => {
      if (!document.body.contains(stage)) {
        clearInterval(bootPreviewTimer);
        bootPreviewTimer = null;
        return;
      }
      paint();
    }, delay);
  }

  function bootLabel(name) {
    if (name === 'custom') return status.bootanim_custom || 'Custom';
    const item = BOOTS.find(b => b[0] === name);
    return item ? item[1] : name;
  }

  function renderBootPreviewPanel(data, name) {
    const host = document.getElementById('bootPreview');
    if (!host) return;
    const fps = Math.max(1, Number(data.fps) || 12);
    const frames = Number(data.frameCount) || data.frames.length;
    host.innerHTML = card(title(`Boot preview · ${bootLabel(name)}`, 'Live', ICONS.pow) +
      `<div class="boot-preview-layout">` +
      `<div class="boot-preview-stage" id="bootPreviewStage"><img class="boot-layer on" alt=""><img class="boot-layer" alt=""></div>` +
      `<div class="boot-preview-info">` +
      item('Animation', `${frames} frames · ${fps} fps · ${data.mode || 'loop'}`, '<span class="metric-label">Loop</span>') +
      item('Canvas', `${data.width || 1080}×${data.height || 2400}`, '<span class="metric-label">Boot</span>') +
      `</div></div>` +
      `<div class="btn-row" style="margin-top:12px"><button class="liquid-btn" id="bootPreviewToggle" type="button">Pause</button>` +
      btn('reboot', 'Reboot', ICONS.pow) + `</div>`);
    host.querySelectorAll('.boot-layer').forEach(img => img.addEventListener('error', () => {
      const still = bootStillFor(name);
      if (still) host.innerHTML = `<img src="${esc(still)}" alt="" style="display:block;width:100%;max-height:360px;object-fit:contain;border-radius:16px;background:#000">`;
    }));
    const toggle = document.getElementById('bootPreviewToggle');
    if (toggle) toggle.onclick = () => {
      bootPreviewPaused = !bootPreviewPaused;
      toggle.textContent = bootPreviewPaused ? 'Play' : 'Pause';
      if (bootPreviewPaused) {
        if (bootPreviewTimer) { clearInterval(bootPreviewTimer); bootPreviewTimer = null; }
      } else {
        startBootPreviewPlayback(data);
      }
    };
    startBootPreviewPlayback(data);
  }

  async function initBootPreview() {
    const host = document.getElementById('bootPreview');
    const active = String(status.bootanim || '');
    if (!active && !hasCustomBoot()) return;
    const token = bootPreviewToken;
    if (active) {
      try {
        const data = await loadBootStrip(active);
        if (token !== bootPreviewToken) return;
        if (host) renderBootPreviewPanel(data, active);
        const tile = bootTile(active);
        if (tile) {
          tile.className = 'boot-tile-live';
          tile.style.backgroundImage = 'none';
          fillThumb(tile, async () => data.frames, '', '');
        }
      } catch (e) {
        if (token !== bootPreviewToken) return;
        const still = bootStillFor(active);
        if (host) {
          host.innerHTML = card(title(`Boot preview · ${bootLabel(active)}`, 'Still', ICONS.info) +
            (still
              ? `<img src="${esc(still)}" alt="" style="display:block;width:100%;max-height:360px;object-fit:contain;border-radius:16px;background:#000">`
              : `<div style="font-size:0.8rem;color:var(--text-muted)">Live preview could not read this boot ZIP. The still preview remains on the card.</div>`));
        }
      }
    }
    if (hasCustomBoot() && active !== 'custom') {
      const tile = bootTile('custom');
      if (tile) {
        try {
          const data = await loadBootStrip('custom');
          if (token !== bootPreviewToken) return;
          tile.className = 'boot-tile-live';
          tile.style.backgroundImage = 'none';
          fillThumb(tile, async () => data.frames, '', '');
        } catch (e) {}
      }
    }
  }

  function render() {
    const app = document.getElementById('app');
    if (!app) return;
    stopBootPreview();
    let h = '';

    if (activeTab === 'dashboard') {
      h = `<div class="hero-grid">` +
        metric('Active Theme', status.theme || '—', 'Installed PUI Theme', ICONS.spark) +
        metric('PUI Overlays', status.pui === '1' ? 'On' : 'Off', 'Status bar / QS', ICONS.pal) +
        metric('UI Sounds', status.sounds === '1' ? 'On' : 'Off', 'Custom sound set', ICONS.info) +
        metric('Gestural Nav', status.gestural === '1' ? 'On' : 'Off', 'Navigation overlay', ICONS.dash) +
        `</div>` +
        card(title('PUI Theme Sets', 'Reboot', ICONS.spark) +
          `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:14px">Switching copies the selected RRO APKs, then <b>reboot to apply</b>. Packs target different subsets (Settings / SystemUI / Launcher / battery) and some are partial sets, so differences may be subtle and not every theme changes every screen.</div>` +
          choiceGrid(THEMES, 'data-theme', 'theme', false, 'theme-grid') +
          `<div class="btn-row" style="margin-top:14px">` +
          btn('gacha', 'Gacha Random Theme', ICONS.gacha) + `</div>`) +
        card(title('Compatibility', 'Info', ICONS.info) +
          `<div class="control-list">` +
          item('Device', 'ColorOS 17 / SDK 37', '<span class="metric-label" style="color:var(--emerald-ok)">OK</span>') +
          item('Mountify', 'Required for RRO mounting', `<span class="metric-label" style="color:${status.mountify === '1' ? 'var(--emerald-ok)' : 'var(--red, #ff7a90)'}">${status.mountify === '1' ? 'Active' : 'Disabled'}</span>`) +
          `</div>`) +
        card(title('Quick Actions', 'Live', ICONS.dash) +
          `<div class="btn-row" style="margin-top:14px">` +
          btn('open-about', 'Open About', ICONS.info) + btn('apply', 'Apply', ICONS.apply) + btn('reboot', 'Reboot', ICONS.pow) + `</div>`);
    } else if (activeTab === 'about') {
      const customWall = String(status.wallpaper || '').startsWith('custom:');
      h = card(title('About page video', 'Instant', ICONS.play) +
        `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:14px">Pick a video; the About page reloads immediately. Use Mute / Unmute banner to silence built-in video audio.</div>` +
        choiceGrid(WALLS, 'data-live', 'wallpaper', true) +
        `<div class="btn-row" style="margin-top:14px">` +
        (customWall
          ? `<span style="font-size:0.76rem;color:var(--text-muted);align-self:center">Custom video keeps its own audio; mute applies to built-in videos.</span>`
          : (status.mute === '1'
            ? btn('mute 0', 'Unmute banner', ICONS.info)
            : btn('mute 1', 'Mute banner', ICONS.info))) +
        btn('wallpaper off', 'Disable overlay') +
        fileBtn('wallpaper', 'Import MP4', ICONS.image) + `</div>`) +
        card(title('Hold video', 'Instant', ICONS.play) +
        `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:14px" title="Built-in hold videos are silent so their audio does not mix with the banner.">Plays when you long-press the Settings banner. Built-in holds are silent so their audio does not mix with the banner.</div>` +
        choiceGrid(HOLDS, 'data-hold', 'hold', true) +
        `<div class="btn-row" style="margin-top:14px">` +
        btn('hold theme', 'Disable Hold Video') + `</div>`) +
        card(title('Hold status', 'Live', ICONS.info) +
          `<div class="control-list">` +
          item('Active Hold RRO', status.hold || 'theme', '<span class="metric-label">Enabled</span>') +
          `</div>`);
    } else if (activeTab === 'boot') {
      const bootItems = BOOTS.slice();
      const customBoot = hasCustomBoot();
      const customActive = isCustomBootActive();
      if (customBoot) {
        bootItems.unshift(['custom', 'Custom', status.bootanim_custom || 'Imported', bootPreviewStill()]);
      }
      h = card(title('Boot animation', 'Reboot', ICONS.pow) +
        `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:14px">Choose a preset, import a <b>bootanimation.zip</b>, or open the GIF editor to position and scale an animation with a live preview. Reboot to apply.</div>` +
        choiceGrid(bootItems, 'data-boot', 'bootanim', true) +
        `<div id="bootPreview"></div>` +
        `<div class="gif-import-grid" style="margin-top:12px">` +
        fileBtn('bootzip', 'Import bootanimation.zip', ICONS.zip) +
        fileBtn('bootgif', 'Import GIF', ICONS.imp) + `</div>`);
      h += `<div id="gifEditor"></div>`;
      if (customBoot) {
        h += card(title('Custom boot logo', customActive ? 'Active' : 'Imported', ICONS.ksu) +
          `<div class="control-list">` +
          item('Source', status.bootanim_custom || 'imported', '<span class="metric-label">Baked</span>') +
          item('Animation', `${status.bootanim_frames || '?'} frames · ${status.bootanim_fps || '?'} fps · ${status.bootanim_mode || 'loop'}`, '<span class="metric-label">Boot</span>') +
          `</div>`);
      }
    } else if (activeTab === 'features') {
      h = card(title('Enhancements', 'Reboot', ICONS.set) + `<div class="control-list">` +
        FEATURES.map(f => item(f[1], f[2], sw(f[0], status[f[0]] === '1'))).join('') + `</div>`) +
        (status.clock === '1' && status.clock_host === 'missing'
          ? `<div style="font-size:0.74rem;color:var(--warn,#ffb020);margin:-4px 2px 12px">C17 clock presets are saved, but <b>dev.puitheme.iosstatusbar</b> is <b>not installed</b> on this device — the status bar / QS clock won't change until that status-bar module is present.</div>`
          : '') +
        card(title('Custom UI Sounds', 'Import / Default', ICONS.info) +
          `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:12px">Each slot plays the <b>module's default sound</b>. Tap <b>Import</b> to replace it with your own audio (OGG / WAV / MP3 / M4A / FLAC / Opus), or <b>Default</b> to restore the module sound. Turn off the <b>Custom UI sounds</b> toggle above to use the ROM's original sounds instead. Changes apply after reboot.</div>` +
          `<div class="control-list">` +
          SOUND_SLOTS.map(s => {
            const isCustom = status[`sound_${s[0]}`] === 'custom';
            const stColor = isCustom ? 'var(--aqua-cyan)' : 'var(--text-muted)';
            return item(s[1], s[2],
              `<div class="btn-row" style="flex-wrap:wrap;gap:6px;align-items:center">` +
              `<span class="metric-label" style="font-weight:600;color:${stColor}">${isCustom ? 'Custom' : 'Module'}</span>` +
              btn(`sound listen ${s[0]}`, 'Play', ICONS.play) +
              fileBtn(`sound:${s[0]}`, 'Import', ICONS.image) +
              btn(`sound reset ${s[0]}`, 'Default', ICONS.apply) +
              `</div>`);
          }).join('') +
          `</div>`) +
        card(title('Material You', 'Reboot', ICONS.spark) +
          `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:12px">Switch between <b>Material You</b> (dynamic Monet colours via @android:color/system_*_light mappings) and <b>Normal</b> (stock ColorOS) RRO packs. Reboot to apply.</div>` +
          `<div class="btn-row">` + btn('my-toggle', status.theme === 'material' ? 'Switch to Normal' : 'Switch to Material You', ICONS.spark) + `</div>`);
    } else { // Advanced
      const logContent = window.cachedLogs || `<div class="skeleton" style="height:20px;width:85%;margin-bottom:8px;"></div><div class="skeleton" style="height:20px;width:65%;margin-bottom:8px;"></div><div class="skeleton" style="height:20px;width:75%;"></div>`;
      h = card(title('State', 'Tools', ICONS.ksu) +
        `<div class="control-list">` +
        item('Module', MODDIR, `<span class="metric-label">${status.webui === '1' ? 'WebUI on' : 'WebUI off'}</span>`) +
        item('Banner', 'Fixed v1 banner', `<span class="metric-label">${Number(status.banner_file || 0)} B</span>`) +
        item('Video bind', 'Wallpaper mount', `<span class="metric-label">${parseInt(status.bind) > 0 ? 'Active' : 'Inactive'}</span>`) +
        `</div><div class="btn-row" style="margin-top:14px">` +
        btn('apply', 'Apply settings', ICONS.apply) + btn('refresh', 'Refresh', ICONS.apply) + btn('logs', 'Logs', ICONS.logs) + `</div>`) +
        card(title('Service log', 'Recent', ICONS.logs) +
          `<div class="control-list">` +
          item('Auto-refresh logs', 'Update every 3 seconds', `<label class="liquid-switch"><input type="checkbox" id="autoLogsToggle" ${localStorage.getItem('autoLogs') === '1' ? 'checked' : ''}><span class="switch-track"></span></label>`) +
          `</div>` +
          `<div class="logs" id="logs" style="margin-top:10px;" data-loaded="${window.cachedLogs ? '1' : '0'}">${logContent}</div>` +
          `<div class="btn-row" style="margin-top:12px">` + btn('logs', 'Refresh logs', ICONS.logs) + btn('copylogs', 'Copy logs', ICONS.logs) + `</div>`) +
        card(title('Assets', 'Video only', ICONS.tray) +
          `<div style="font-size:0.8rem;color:var(--text-muted);margin-bottom:12px">The manager banner is fixed. Import wallpaper videos only.</div>` +
          `<div class="btn-row">` + fileBtn('wallpaper', 'Import wallpaper MP4', ICONS.image) + `</div>`);
    }

    const gifHost = document.getElementById('gifEditor');
    app.innerHTML = h;
    const gifPlaceholder = document.getElementById('gifEditor');
    if (gifHost && gifPlaceholder && gifHost !== gifPlaceholder) {
      gifPlaceholder.replaceWith(gifHost);
    } else if (gifHost && !gifPlaceholder && activeTab === 'boot') {
      app.appendChild(gifHost);
    }
    videoEngine.mount();
    if (window.updateGlassCache) window.updateGlassCache();
    if (gifHost && typeof GIF_EDITOR !== 'undefined' && GIF_EDITOR.frames.length) {
      requestAnimationFrame(() => renderGifFrame());
      if (!window._gifTimer && GIF_EDITOR.frames.length > 1) gifStartTimer();
    }
    if (activeTab === 'boot') initBootPreview();

    const logs = document.getElementById('logs');
    if (logs && logs.getAttribute('data-loaded') !== '1') {
      execAsync(`sh ${MODDIR}/ctl.sh logs`).then(out => {
        if (logs) {
          window.cachedLogs = parseFlat(out) || '(no logs)';
          logs.setAttribute('data-loaded', '1');
          logs.textContent = window.cachedLogs;
          logs.scrollTop = logs.scrollHeight;
        }
      });
    }
  }

  function renderTabs() {
    const nav = document.getElementById('tabs');
    if (!nav) return;

    // 1. Build tabs ONLY ONCE
    if (!nav.hasChildNodes() || nav.querySelectorAll('.tab-btn').length !== TABS.length) {
      nav.innerHTML = `<div class="tab-glider" id="tabGlider"></div>` +
        TABS.map(t => `<button class="tab-btn" data-tab="${t[0]}" type="button">${t[2] ? `<img class="tab-icon" src="${esc(t[2])}" alt="">` : ''}${esc(t[1])}</button>`).join('');
    }

    // 2. Update active classes
    const btns = nav.querySelectorAll('.tab-btn');
    btns.forEach(btn => {
      btn.classList.toggle('active', btn.getAttribute('data-tab') === activeTab);
    });

    // 3. Measure and Slide with exact native offsets
    requestAnimationFrame(() => {
      const glider = document.getElementById('tabGlider');
      const activeBtn = nav.querySelector('.tab-btn.active');

      if (glider && activeBtn) {
        // Inset the glider so it never crosses the tab bar border or clips its glow.
        const inset = 2;
        const w = Math.max(0, activeBtn.offsetWidth - inset * 2);
        const h = Math.max(0, activeBtn.offsetHeight - inset * 2);
        const x = activeBtn.offsetLeft + inset;
        const y = activeBtn.offsetTop + inset;

        glider.style.width = `${w}px`;
        glider.style.height = `${h}px`;
        glider.style.transform = `translate3d(${x}px, ${y}px, 0)`;
        glider.style.borderRadius = window.getComputedStyle(activeBtn).borderRadius;

        // Auto-scroll the active tab into view.
        if (nav.scrollWidth > nav.clientWidth) {
          const scrollLeft = activeBtn.offsetLeft - (nav.clientWidth / 2) + (activeBtn.offsetWidth / 2);
          nav.scrollTo({ left: scrollLeft, behavior: 'smooth' });
        }
      }
    });
  }

  function selectWall(name, live) {
    execAsync(`sh ${MODDIR}/ctl.sh wallpaper ${name}`).then(out => {
      if (backendFailed(out)) {
        toast(`Wallpaper failed: ${String(out || 'backend error')}`);
        uiLog(`Wallpaper failed: ${name}: ${String(out || 'backend error')}`);
        return;
      }
      toast((live ? 'Live banner' : 'Wallpaper') + ' set to ' + name);
      uiLog(`${live ? 'Live banner' : 'Wallpaper'} set to ${name}`);
      refresh();
    });
  }

  function onClick(e) {
    let el = e.target;
    while (el && el !== document && !(el.hasAttribute && (el.hasAttribute('data-tab') || el.hasAttribute('data-theme') || el.hasAttribute('data-live') || el.hasAttribute('data-hold') || el.hasAttribute('data-boot') || el.hasAttribute('data-cmd') || el.hasAttribute('data-file')))) el = el.parentNode;
    if (!el || el === document) return;

    if (el.hasAttribute('data-tab')) {
      activeTab = el.getAttribute('data-tab');
      try { sessionStorage.setItem('starlightTabClick', '1'); } catch (e) {}
      localStorage.removeItem('activeTab');
      location.hash = activeTab;
      renderTabs(); render();
      return;
    }
    if (el.hasAttribute('data-theme')) {
      const theme = el.getAttribute('data-theme');
      execAsync(`sh ${MODDIR}/ctl.sh theme ${theme}`).then(out => {
        if (backendFailed(out)) { toast(`Theme failed: ${String(out)}`); uiLog(`Theme failed: ${theme}: ${String(out)}`); return; }
        toast('Theme set · reboot to apply'); uiLog(`Theme set to ${theme}`); refresh();
      });
      return;
    }
    if (el.hasAttribute('data-live')) { selectWall(el.getAttribute('data-live'), true); return; }
    if (el.hasAttribute('data-hold')) {
      const hold = el.getAttribute('data-hold');
      execAsync(`sh ${MODDIR}/ctl.sh hold ${hold}`).then(out => {
        if (backendFailed(out)) { toast(`Hold video failed: ${String(out)}`); uiLog(`Hold video failed: ${hold}: ${String(out)}`); return; }
        toast('Hold video set'); uiLog(`Hold video set to ${hold}`); refresh();
      });
      return;
    }
    if (el.hasAttribute('data-boot')) {
      const boot = el.getAttribute('data-boot');
      const token = ++bootSelectToken;
      status.bootanim = boot;
      if (boot !== 'custom') status.bootanim_preview = bootStillFor(boot);
      markBootChoice(boot);
      toast(`Applying ${bootLabel(boot)}…`);
      execAsync(`sh ${MODDIR}/ctl.sh bootanim ${boot}`).then(out => {
        if (token !== bootSelectToken) return;
        if (backendFailed(out)) {
          toast(`Boot animation failed: ${String(out)}`);
          uiLog(`Boot animation failed: ${boot}: ${String(out)}`);
          refresh();
          return;
        }
        toast('Boot animation set · reboot to apply');
        uiLog(`Boot animation set to ${boot}`);
        setTimeout(() => { if (token === bootSelectToken) refresh(); }, 80);
      });
      return;
    }
    if (el.hasAttribute('data-file')) {
      const input = document.getElementById('fileInput');
      if (input) {
          input.dataset.target = el.getAttribute('data-file');
          input.click();
      }
      return;
    }

    const cmd = el.getAttribute('data-cmd');
    if (cmd === 'apply') {
      execAsync(`sh ${MODDIR}/ctl.sh apply`).then(out => {
        if (backendFailed(out)) { toast(`Apply failed: ${String(out)}`); uiLog(`Apply failed: ${String(out)}`); return; }
        toast('Settings applied'); uiLog('Settings applied'); refresh();
      });
    }
    else if (cmd === 'refresh') {
      execAsync(`sh ${MODDIR}/ctl.sh refresh`).then(out => {
        if (backendFailed(out)) { toast(`Refresh failed: ${String(out)}`); uiLog(`Refresh failed: ${String(out)}`); return; }
        uiLog('Settings refreshed'); refresh().then(() => toast('Settings refreshed'));
      });
    }
    else if (cmd === 'reboot') { execAsync(`sh ${MODDIR}/ctl.sh reboot`); toast('Rebooting…'); }
    else if (cmd === 'gifbuild') { buildGifBoot(); }
    else if (cmd === 'gifreset') {
      GIF_EDITOR.fps = 12; GIF_EDITOR.scale = 1; GIF_EDITOR.x = 0; GIF_EDITOR.y = 0;
      GIF_EDITOR.bg = '#000000'; GIF_EDITOR.mode = 'loop'; GIF_EDITOR.idx = 0; GIF_EDITOR.previewBySource = true;
      GIF_EDITOR.fit = 'cover'; GIF_EDITOR.adj = { br: 0, ct: 0, sa: 0, ex: 0 };
      GIF_EDITOR.intro = 'none'; GIF_EDITOR.outro = 'none';
      gifSyncControls(); renderGifFrame(); gifStartTimer(); toast('GIF editor reset');
    }
    else if (cmd === 'gifcancel') { closeGifEditor(); toast('GIF import cancelled'); }
    else if (cmd === 'logs') {
      execAsync(`sh ${MODDIR}/ctl.sh logs`).then(out => {
        const p = document.getElementById('logs');
        if (p) {
          window.cachedLogs = parseFlat(out) || '(no logs)';
          p.setAttribute('data-loaded', '1');
          p.textContent = window.cachedLogs;
          p.scrollTop = p.scrollHeight;
        }
        toast('Logs refreshed');
      });
    } else if (cmd === 'copylogs') {
      const txt = window.cachedLogs || ((document.getElementById('logs') || {}).textContent) || '';
      copyText(String(txt)).then(ok => toast(ok ? 'Logs copied' : 'Copy failed'));
    } else if (cmd === 'open-about') {
      execAsync("am start -n 'com.android.settings/.Settings$MyDeviceInfoActivity'");
      toast('Opened About page');
    } else if (cmd === 'mute 0' || cmd === 'mute 1') {
      const v = cmd.split(' ')[1];
      execAsync(`sh ${MODDIR}/ctl.sh mute ${v}`).then(out => {
        toast(String(out || 'Banner audio updated')); uiLog(`Banner mute set to ${v}`); refresh();
      });
    } else if (cmd === 'wallpaper off') {
      execAsync(`sh ${MODDIR}/ctl.sh wallpaper off`).then(out => {
        if (backendFailed(out)) { toast(`Disable failed: ${String(out)}`); uiLog(`Wallpaper disable failed: ${String(out)}`); return; }
        toast('Wallpaper overlay disabled'); uiLog('Wallpaper overlay disabled'); refresh();
      });
    } else if (cmd === 'hold theme') {
      execAsync(`sh ${MODDIR}/ctl.sh hold theme`).then(out => {
        if (backendFailed(out)) { toast(`Disable failed: ${String(out)}`); uiLog(`Hold disable failed: ${String(out)}`); return; }
        toast('Hold video disabled'); uiLog('Hold video disabled'); refresh();
      });
    } else if (cmd === 'gacha') {
      const randomTheme = THEMES[Math.floor(Math.random() * THEMES.length)][0];
      execAsync(`sh ${MODDIR}/ctl.sh theme ${randomTheme}`).then(out => {
        if (backendFailed(out)) { toast(`Gacha failed: ${String(out)}`); uiLog(`Gacha theme failed: ${randomTheme}: ${String(out)}`); return; }
        toast(`Gacha selected: ${randomTheme} · reboot to apply`);
        uiLog(`Gacha selected theme ${randomTheme}`);
        refresh();
      });
    } else if (cmd === 'my-toggle') {
      const next = status.theme === 'material' ? 'normal' : 'material';
      execAsync(`sh ${MODDIR}/ctl.sh theme ${next}`).then(out => {
        if (backendFailed(out)) { toast(`Theme failed: ${String(out)}`); uiLog(`Material You toggle failed: ${String(out)}`); return; }
        toast(`Material You ${next === 'material' ? 'enabled' : 'disabled'} · reboot to apply`);
        uiLog(`Material You theme set to ${next}`);
        refresh();
      });
    } else if (cmd && cmd.startsWith('sound listen ')) {
      const slot = cmd.slice(12).trim();
      execAsync(`sh ${MODDIR}/ctl.sh sound listen ${slot}`).then(out => {
        if (backendFailed(out)) { toast('Play failed: ' + String(out)); return; }
        const a = document.getElementById('soundPlayer');
        if (a) {
          a.src = `assets/sounds/current/${slot}.ogg`;
          a.load();
          a.play().catch(() => {});
        }
        toast('Previewing sound: ' + slot);
      });
    }
  }

  function onChange(e) {
    const el = e.target;
    if (!el || !el.hasAttribute || !el.hasAttribute('data-toggle')) return;
    const k = el.getAttribute('data-toggle');
    const val = el.checked ? '1' : '0';

    let cmd = `sh ${MODDIR}/ctl.sh feature ${k} ${val}`;

    execAsync(cmd).then(out => {
      if (backendFailed(out)) { toast(`${k} failed: ${String(out)}`); uiLog(`Feature ${k} failed: ${String(out)}`); return; }
      toast(`${k} ${val === '1' ? 'enabled' : 'disabled'}`);
      uiLog(`Feature ${k} ${val === '1' ? 'enabled' : 'disabled'}`);
      refresh();
    });
  }

  function readChunkAsBase64(chunk) {
    return new Promise((resolve, reject) => {
      const r = new FileReader();
      r.onload = () => {
        const s = String(r.result || '');
        const i = s.indexOf(',');
        resolve(i >= 0 ? s.slice(i + 1) : '');
      };
      r.onerror = reject;
      r.readAsDataURL(chunk);
    });
  }

  function backendFailed(out) {
    return /(failed|error|usage:|unsupported|not found|pending)/i.test(String(out || ''));
  }

  function b64ToBytes(b64) {
    const bin = atob(b64);
    const out = new Uint8Array(bin.length);
    for (let i = 0; i < bin.length; i++) out[i] = bin.charCodeAt(i);
    return out;
  }

  function bytesToB64(bytes) {
    let s = '';
    for (let i = 0; i < bytes.length; i += 0x8000) {
      s += String.fromCharCode.apply(null, bytes.subarray(i, i + 0x8000));
    }
    return btoa(s);
  }

  function concatBytes(arrays) {
    let total = 0;
    arrays.forEach(a => { total += a.length; });
    const out = new Uint8Array(total);
    let p = 0;
    arrays.forEach(a => { out.set(a, p); p += a.length; });
    return out;
  }

  let CRC_TABLE = null;
  function crc32(bytes) {
    if (!CRC_TABLE) {
      CRC_TABLE = new Uint32Array(256);
      for (let n = 0; n < 256; n++) {
        let c = n;
        for (let k = 0; k < 8; k++) c = (c & 1) ? (0xedb88320 ^ (c >>> 1)) : (c >>> 1);
        CRC_TABLE[n] = c >>> 0;
      }
    }
    let c = 0xffffffff;
    for (let i = 0; i < bytes.length; i++) c = (c >>> 8) ^ CRC_TABLE[(c ^ bytes[i]) & 0xff];
    return (c ^ 0xffffffff) >>> 0;
  }

  function zipStore(files) {
    const enc = new TextEncoder();
    const locals = [];
    const centrals = [];
    let offset = 0;
    files.forEach(f => {
      const name = enc.encode(f.name);
      const data = f.data;
      const crc = crc32(data);
      const local = new Uint8Array(30 + name.length);
      const lv = new DataView(local.buffer);
      lv.setUint32(0, 0x04034b50, true);
      lv.setUint16(4, 20, true);
      lv.setUint16(6, 0, true);
      lv.setUint16(8, 0, true);
      lv.setUint16(10, 0, true);
      lv.setUint16(12, 0x0021, true);
      lv.setUint32(14, crc, true);
      lv.setUint32(18, data.length, true);
      lv.setUint32(22, data.length, true);
      lv.setUint16(26, name.length, true);
      lv.setUint16(28, 0, true);
      local.set(name, 30);
      locals.push(local, data);

      const central = new Uint8Array(46 + name.length);
      const cv = new DataView(central.buffer);
      cv.setUint32(0, 0x02014b50, true);
      cv.setUint16(4, 20, true);
      cv.setUint16(6, 20, true);
      cv.setUint16(8, 0, true);
      cv.setUint16(10, 0, true);
      cv.setUint16(12, 0, true);
      cv.setUint16(14, 0x0021, true);
      cv.setUint32(16, crc, true);
      cv.setUint32(20, data.length, true);
      cv.setUint32(24, data.length, true);
      cv.setUint16(28, name.length, true);
      cv.setUint16(30, 0, true);
      cv.setUint16(32, 0, true);
      cv.setUint16(34, 0, true);
      cv.setUint16(36, 0, true);
      cv.setUint32(38, 0, true);
      cv.setUint32(42, offset, true);
      central.set(name, 46);
      centrals.push(central);
      offset += local.length + data.length;
    });
    const cdSize = centrals.reduce((n, c) => n + c.length, 0);
    const eocd = new Uint8Array(22);
    const ev = new DataView(eocd.buffer);
    ev.setUint32(0, 0x06054b50, true);
    ev.setUint16(4, 0, true);
    ev.setUint16(6, 0, true);
    ev.setUint16(8, files.length, true);
    ev.setUint16(10, files.length, true);
    ev.setUint32(12, cdSize, true);
    ev.setUint32(16, offset, true);
    ev.setUint16(20, 0, true);
    return concatBytes(locals.concat(centrals, [eocd]));
  }

  async function appendB64Chunk(b64, dest) {
    if (!b64) throw new Error('Empty base64 chunk');
    const out = await execAsync(`printf '%s' ${shq(b64)} | base64 -d >> ${shq(dest)} && echo __CHUNK_OK__`);
    if (!String(out).includes('__CHUNK_OK__')) {
      throw new Error(`Decode failed while writing ${dest}`);
    }
  }

  async function sendBytes(bytes, dest) {
    await execAsync(`mkdir -p ${shq(IMPORT_DIR)}`);
    await execAsync(`rm -f ${shq(dest)}`);
    const b64 = bytesToB64(bytes);
    const chunk = 49152;
    for (let i = 0; i < b64.length; i += chunk) {
      await appendB64Chunk(b64.slice(i, i + chunk), dest);
    }
    const size = parseInt(await execAsync(`stat -c%s ${shq(dest)}`), 10);
    if (size !== bytes.length) throw new Error(`Size mismatch: wrote ${size} bytes, expected ${bytes.length}`);
  }

  async function seekVideo(video, time) {
    await new Promise(resolve => {
      let done = false;
      const fin = () => { if (!done) { done = true; resolve(); } };
      video.addEventListener('seeked', fin, { once: true });
      setTimeout(fin, 800);
      try { video.currentTime = time; } catch (e) { fin(); }
    });
  }

  async function gpuBootZip(file) {
    const style = status.bootanim_style === 'oppofx' ? 'oppofx' : 'oneplus';
    const dims = style === 'oppofx'
      ? { w: 1256, h: 677, offY: 599 }
      : { w: 1272, h: 423, offY: 706 };
    const fps = 12;
    const introCount = 24;
    const loopCount = 12;
    const canvas = document.createElement('canvas');
    canvas.width = dims.w;
    canvas.height = dims.h;
    const ctx = canvas.getContext('2d');
    const url = URL.createObjectURL(file);
    const isVideo = /^video\//i.test(file.type) || /\.(mp4|webm|mkv)$/i.test(file.name);
    const media = isVideo ? document.createElement('video') : document.createElement('img');

    try {
      if (isVideo) {
        media.muted = true;
        media.playsInline = true;
        media.preload = 'auto';
        media.src = url;
        await new Promise((resolve, reject) => {
          media.onloadedmetadata = resolve;
          media.onerror = reject;
        });
      } else {
        media.src = url;
        await new Promise((resolve, reject) => {
          media.onload = resolve;
          media.onerror = reject;
        });
      }

      const frames = [];
      for (let i = 0; i < introCount + loopCount; i++) {
        if (isVideo) await seekVideo(media, i / fps);
        else await new Promise(r => setTimeout(r, 1000 / fps));
        ctx.fillStyle = '#000';
        ctx.fillRect(0, 0, dims.w, dims.h);
        const sw = media.videoWidth || media.naturalWidth || dims.w;
        const sh = media.videoHeight || media.naturalHeight || dims.h;
        const scale = Math.min(dims.w / sw, dims.h / sh);
        const dw = sw * scale;
        const dh = sh * scale;
        ctx.drawImage(media, (dims.w - dw) / 2, (dims.h - dh) / 2, dw, dh);
        frames.push(b64ToBytes(canvas.toDataURL('image/png').split(',')[1]));
      }

      const enc = new TextEncoder();
      const desc = `# global width height offsetx offsety fps\n#\ng ${dims.w} ${dims.h} 0 ${dims.offY} ${fps}\n\np 1 0 part0\np 0 0 part1\n`;
      const files = [{ name: 'desc.txt', data: enc.encode(desc) }];
      frames.forEach((png, i) => {
        const part = i < introCount ? 'part0' : 'part1';
        const n = i < introCount ? i : i - introCount;
        files.push({ name: `${part}/Frame_${String(n).padStart(3, '0')}.png`, data: png });
      });
      return zipStore(files);
    } finally {
      URL.revokeObjectURL(url);
    }
  }

  function fmtMB(b) { return (b / 1048576).toFixed(1); }

  function showImportProgress(pct, label, meta) {
    const el = document.getElementById('importProgress');
    if (!el) return;
    el.classList.remove('hidden');
    const fill = document.getElementById('importProgressFill');
    const lbl = document.getElementById('importProgressLabel');
    const mt = document.getElementById('importProgressMeta');
    if (fill) fill.style.width = Math.max(0, Math.min(100, pct)) + '%';
    if (lbl) lbl.textContent = label || 'Importing…';
    if (mt) mt.textContent = meta || '';
  }

  function hideImportProgress() {
    const el = document.getElementById('importProgress');
    if (el) el.classList.add('hidden');
  }

  let importing = false;

  async function importFile(file, target) {
    const name = String((file && file.name) || 'import');
    const CHUNK_SIZE = 64 * 1024;
    const MAX_BYTES = 64 * 1024 * 1024;

    if (target === 'boot' && !/\.(gif|mp4|webm|mkv)$/i.test(name)) {
      toast('Boot logo must be a GIF or MP4/WebM/MKV video');
      return;
    }
    if (target === 'hold' && !/\.(mp4|webm|mkv)$/i.test(name)) {
      toast('Hold videos must be MP4/WebM/MKV');
      return;
    }
    if (target === 'wallpaper' && !/\.(mp4|webm|mkv)$/i.test(name)) {
      toast('Wallpaper must be a video file');
      return;
    }
    const soundSlot = target.startsWith('sound:') ? target.slice(6) : '';
    if (soundSlot && !/\.(ogg|wav|mp3|m4a|flac|opus)$/i.test(name)) {
      toast('Audio must be OGG / WAV / MP3 / M4A / FLAC / Opus');
      return;
    }
    if (file.size > MAX_BYTES) {
      toast('File too large (max 64 MB)');
      return;
    }

    if (target === 'boot') toast('Boot logo converting with GPU...');
    else if (target === 'hold') toast('Hold video import starting (Max 15s recommended)');
    else if (soundSlot) toast('Importing custom sound...');
    uiLog(`Import started: ${name} -> ${target} (${file.size} bytes)`);

    if (importing) { toast('An import is already running'); return; }
    importing = true;
    try {
      const safe = name.replace(/[^A-Za-z0-9._-]/g, '_').replace(/\.[^.]+$/, '');

      if (window.ksu) {
        if (target === 'bootzip') {
          const dest = `${IMPORT_DIR}/${safe}.zip`;
          await execAsync(`mkdir -p ${shq(IMPORT_DIR)}`);
          await execAsync(`rm -f ${shq(dest)}`);
          const startT = Date.now();
          let transferred = 0;
          showImportProgress(0, `Uploading ${name}`, `0 / ${fmtMB(file.size)} MB`);
          for (let i = 0; i < file.size; i += CHUNK_SIZE) {
            const b64 = await readChunkAsBase64(file.slice(i, i + CHUNK_SIZE));
            await appendB64Chunk(b64, dest);
            transferred += CHUNK_SIZE;
            const pct = Math.min(100, Math.round((transferred / file.size) * 100));
            const el = (Date.now() - startT) / 1000;
            showImportProgress(pct, `Uploading ${name}`, `${fmtMB(Math.min(transferred, file.size))} / ${fmtMB(file.size)} MB · ${Math.round(el)}s`);
          }
          const applied = await execAsync(`sh ${MODDIR}/ctl.sh bootstudio zipimport ${shq(dest)} ${shq(safe)}`);
          if (backendFailed(applied)) throw new Error(String(applied || 'Apply failed'));
          hideImportProgress();
          toast(String(applied || 'Boot animation imported'));
          BOOT_STRIPS.clear();
          await refresh();
          return;
        } else if (target === 'bootgif') {
          if (!/\.(gif)$/i.test(name)) { toast('Import a GIF file'); return; }
          await openGifEditor(file);
          return;
        }
        if (target === 'boot') {
          const zip = await gpuBootZip(file);
          const dest = `${IMPORT_DIR}/${safe}_boot.zip`;
          await sendBytes(zip, dest);
          const applied = await execAsync(`sh ${MODDIR}/ctl.sh bootanim frames ${dest}`);
          if (backendFailed(applied)) throw new Error(String(applied || 'Apply failed'));
          toast(String(applied || 'GPU boot logo installed'));
          BOOT_STRIPS.clear();
          uiLog(`Boot logo imported: ${name} (${zip.length} byte zip)`);
        } else {
          const dest = `${IMPORT_DIR}/${name.replace(/[^A-Za-z0-9._-]/g, '_')}`;
          await execAsync(`mkdir -p ${shq(IMPORT_DIR)}`);
          const writeOnce = async () => {
            await execAsync(`rm -f ${shq(dest)}`);
            const startT = Date.now();
            let transferred = 0;
            showImportProgress(0, `Uploading ${name}`, `0 / ${fmtMB(file.size)} MB`);
            for (let i = 0; i < file.size; i += CHUNK_SIZE) {
              const b64 = await readChunkAsBase64(file.slice(i, i + CHUNK_SIZE));
              await appendB64Chunk(b64, dest);
              transferred += CHUNK_SIZE;
              const pct = Math.min(100, Math.round((transferred / file.size) * 100));
              const el = (Date.now() - startT) / 1000;
              const left = pct > 0 ? Math.round(el * (100 - pct) / pct) : 0;
              showImportProgress(pct, `Importing ${name}`,
                `${fmtMB(Math.min(transferred, file.size))} / ${fmtMB(file.size)} MB · ${Math.round(el)}s elapsed · ~${left}s left`);
            }
          };
          await writeOnce();
          let size = parseInt(await execAsync(`stat -c%s ${shq(dest)}`), 10);
          if (size !== file.size) {
            await writeOnce();
            size = parseInt(await execAsync(`stat -c%s ${shq(dest)}`), 10);
          }
          if (size !== file.size) throw new Error(`Size mismatch: wrote ${size} bytes, expected ${file.size} for ${name}`);
          showImportProgress(95, 'Applying…', '');
          let applied = '';
          if (target === 'wallpaper') applied = await execAsync(`sh ${MODDIR}/ctl.sh wallpaper custom ${shq(dest)}`);
          else if (target === 'hold') applied = await execAsync(`sh ${MODDIR}/ctl.sh hold custom ${shq(dest)}`);
          else if (soundSlot) applied = await execAsync(`sh ${MODDIR}/ctl.sh sound import ${shq(soundSlot)} ${shq(dest)}`);
          if (backendFailed(applied)) throw new Error(String(applied || 'Apply failed'));
          uiLog(`Import complete: ${name} -> ${target} (${size} bytes)`);
        }
      } else {
        if (target === 'wallpaper') mock.wallpaper = `custom:${safe}`;
        if (target === 'hold') mock.hold = `custom:${safe}`;
        if (target === 'boot') mock.bootanim = `custom:${safe}`;
        if (target === 'bootzip') mock.bootanim = `custom:${safe}`;
        if (target === 'bootgif') mock.bootanim = `custom:${safe}`;
        if (soundSlot) mock[`sound_${soundSlot}`] = `custom:${safe}`;
        uiLog(`Preview import: ${name} -> ${target}`);
      }

      toast(`Imported ${name} to ${target}`);
      await refresh();
      hideImportProgress();
      if (target === 'wallpaper' || target === 'hold') {
        execAsync(`am start -n com.android.settings/.Settings$MyDeviceInfoActivity`);
      }

    } catch (err) {
      hideImportProgress();
      const reason = String((err && err.message) || err);
      toast(`Import failed: ${reason}`);
      uiLog(`Import failed: ${name} -> ${target}: ${reason}`);
      if (window.ksu) execAsync(`sh ${shq(MODDIR + '/ctl.sh')} log ERROR ${shq(`Import failed: ${name} -> ${target}: ${reason}`)}`);
    } finally {
      importing = false;
    }
  }

  // ---- GIF boot editor: live preview with position/scale/fps ----
  const GIF_EDITOR = { frames: [], delays: [], previewBySource: true, fps: 12, scale: 1, x: 0, y: 0, bg: '#000000', mode: 'loop', idx: 0, name: 'gif', fit: 'cover', adj: { br: 0, ct: 0, sa: 0, ex: 0 }, intro: 'none', outro: 'none', textLayers: [] };

  const GIF_TRANS = ['none', 'slideL', 'slideR', 'slideUp', 'slideDown', 'zoomIn', 'zoomOut', 'fade', 'fadeUp', 'fadeDown'];
  const GIF_TEXTANIMS = ['fade', 'slideUp', 'slideDown', 'slideLeft', 'slideRight', 'zoom', 'type', 'wave', 'glow', 'letter', 'bounce'];
  function gifOpts(vals, sel) {
    return vals.map(v => `<option value="${v}" ${v === sel ? 'selected' : ''}>${v}</option>`).join('');
  }

  // ---- pure-JS GIF decoder (fallback when WebView ImageDecoder is flaky) ----
  function gifReadColorTable(bytes, p, n) {
    const t = new Uint8Array(n * 3);
    t.set(bytes.subarray(p, p + n * 3));
    return t;
  }

  function gifLzwDecode(minCodeSize, data, pixelCount) {
    const clear = 1 << minCodeSize;
    const eoi = clear + 1;
    let codeSize = minCodeSize + 1;
    let next = eoi + 1;
    const dict = [];
    for (let i = 0; i < clear; i++) dict[i] = [i];
    dict[clear] = []; dict[eoi] = [];
    const out = new Uint8Array(pixelCount);
    let o = 0, bitPos = 0, prev = null;
    const readCode = () => {
      let code = 0;
      for (let i = 0; i < codeSize; i++) {
        const byte = data[bitPos >> 3];
        if (byte === undefined) return -1;
        code |= ((byte >> (bitPos & 7)) & 1) << i;
        bitPos++;
      }
      return code;
    };
    while (true) {
      const code = readCode();
      if (code < 0 || code === eoi) break;
      if (code === clear) {
        codeSize = minCodeSize + 1;
        next = eoi + 1;
        prev = null;
        continue;
      }
      let entry;
      if (code < dict.length && dict[code]) entry = dict[code];
      else if (code === next && prev) entry = prev.concat(prev[0]);
      else break;
      for (let i = 0; i < entry.length && o < pixelCount; i++) out[o++] = entry[i];
      if (prev) {
        dict[next++] = prev.concat(entry[0]);
        if (next === (1 << codeSize) && codeSize < 12) codeSize++;
      }
      prev = entry;
    }
    return out;
  }

  function decodeGifJS(bytes, maxFrames) {
    maxFrames = maxFrames || 600;
    if (!bytes || bytes.length < 13) return null;
    let sig = '';
    for (let i = 0; i < 6; i++) sig += String.fromCharCode(bytes[i]);
    if (sig !== 'GIF87a' && sig !== 'GIF89a') return null;
    let p = 6;
    const W = bytes[p] | (bytes[p + 1] << 8); p += 2;
    const H = bytes[p] | (bytes[p + 1] << 8); p += 2;
    const packed = bytes[p++]; p += 2;
    let gct = null;
    if (packed & 0x80) {
      const gctSize = 1 << ((packed & 7) + 1);
      gct = gifReadColorTable(bytes, p, gctSize);
      p += gctSize * 3;
    }
    let gce = { disposal: 0, delay: 100, transparent: -1 };
    const frames = [];
    const delays = [];
    const work = document.createElement('canvas');
    work.width = W; work.height = H;
    const wctx = work.getContext('2d');
    let saved = null;
    let framesSeen = 0;
    while (p < bytes.length && framesSeen < maxFrames) {
      const block = bytes[p++];
      if (block === 0x3B) break;
      if (block === 0x21) {
        const label = bytes[p++];
        if (label === 0xF9) {
          const size = bytes[p++];
          if (size >= 4) {
            const pb = bytes[p++];
            gce.disposal = (pb >> 2) & 7;
            gce.delay = bytes[p] | (bytes[p + 1] << 8);
            gce.transparent = (pb & 1) ? bytes[p + 2] : -1;
            p += 3;
          } else { p += size; }
          while (p < bytes.length && bytes[p] !== 0) { const l = bytes[p]; p += l + 1; }
          if (p < bytes.length) p++;
        } else {
          while (p < bytes.length) { const l = bytes[p++]; if (l === 0) break; p += l; }
        }
        continue;
      }
      if (block === 0x2C) {
        const left = bytes[p] | (bytes[p + 1] << 8); p += 2;
        const top = bytes[p] | (bytes[p + 1] << 8); p += 2;
        const fw = bytes[p] | (bytes[p + 1] << 8); p += 2;
        const fh = bytes[p] | (bytes[p + 1] << 8); p += 2;
        const pb = bytes[p++];
        let lct = null;
        if (pb & 0x80) {
          const n = 1 << ((pb & 7) + 1);
          lct = gifReadColorTable(bytes, p, n);
          p += n * 3;
        }
        const interlaced = !!(pb & 0x40);
        const minCode = bytes[p++];
        const chunks = [];
        while (p < bytes.length) { const l = bytes[p++]; if (l === 0) break; chunks.push(bytes.subarray(p, p + l)); p += l; }
        let total = 0;
        for (const c of chunks) total += c.length;
        const lzw = new Uint8Array(total);
        let o = 0;
        for (const c of chunks) { lzw.set(c, o); o += c.length; }
        const idx = gifLzwDecode(minCode, lzw, fw * fh);
        const ct = lct || gct;
        if (!ct) break;
        const img = new ImageData(fw, fh);
        const d = img.data;
        const trans = gce.transparent;
        const rows = [];
        if (interlaced) {
          const passes = [[0, 8], [4, 8], [2, 4], [1, 2]];
          for (const pass of passes) for (let y = pass[0]; y < fh; y += pass[1]) rows.push(y);
        } else { for (let y = 0; y < fh; y++) rows.push(y); }
        let r = 0;
        for (let y = 0; y < fh; y++) {
          const srcRow = rows[r++];
          for (let x = 0; x < fw; x++) {
            const di = (y * fw + x) * 4;
            const ci = idx[srcRow * fw + x];
            if (ci === undefined || (trans >= 0 && ci === trans)) { d[di + 3] = 0; continue; }
            const bo = ci * 3;
            d[di] = ct[bo]; d[di + 1] = ct[bo + 1]; d[di + 2] = ct[bo + 2]; d[di + 3] = 255;
          }
        }
        if (gce.disposal === 3) saved = wctx.getImageData(0, 0, W, H);
        const fc = document.createElement('canvas');
        fc.width = fw; fc.height = fh;
        fc.getContext('2d').putImageData(img, 0, 0);
        wctx.drawImage(fc, left, top);
        const snap = document.createElement('canvas');
        snap.width = W; snap.height = H;
        snap.getContext('2d').drawImage(work, 0, 0);
        frames.push(snap);
        delays.push(gce.delay > 0 ? gce.delay * 10 : 100);
        framesSeen++;
        if (gce.disposal === 2) wctx.clearRect(left, top, fw, fh);
        else if (gce.disposal === 3 && saved) wctx.putImageData(saved, 0, 0);
        gce = { disposal: 0, delay: 100, transparent: -1 };
        continue;
      }
      break;
    }
    return { width: W, height: H, frames, delays };
  }

  async function decodeGifToFrames(file, limit = 3000) {
    // Try ImageDecoder (typed first, then untyped). Some WebViews report null
    // tracks unless the decoder sniffs the data itself.
    for (const opts of [{ type: 'image/gif' }, {}]) {
      if ('ImageDecoder' in window) {
        try {
          const buf = await file.arrayBuffer();
          const dec = new ImageDecoder(Object.assign({ data: buf }, opts));
          await dec.tracks.ready;
          const track = dec.tracks && dec.tracks.selectedTrack;
          if (!track || !track.frameCount) { if (dec.close) dec.close(); continue; }
          const frames = [];
          const delays = [];
          const n = Math.min(track.frameCount, limit);
          for (let i = 0; i < n; i++) {
            const { image } = await dec.decode({ frameIndex: i });
            delays.push(image.duration && image.duration > 0 ? image.duration / 1000 : 100);
            frames.push(await createImageBitmap(image));
            if (image.close) image.close();
          }
          if (dec.close) dec.close();
          if (frames.length) return { frames, delays };
        } catch (e) {
          console.warn('ImageDecoder gif decode failed', e);
        }
      }
    }
    // Pure-JS decoder (handles animated GIFs reliably in any WebView).
    const buf = await file.arrayBuffer();
    const dec = decodeGifJS(new Uint8Array(buf), Math.min(limit, 600));
    if (dec && dec.frames.length) {
      console.log(`[Starlight] GIF JS decoder: ${dec.frames.length} frames`);
      return { frames: dec.frames, delays: dec.delays };
    }
    // Last-resort static fallback: draw first frame via <img>.
    const img = new Image();
    img.src = URL.createObjectURL(file);
    await new Promise(res => { img.onload = res; img.onerror = () => res(); });
    URL.revokeObjectURL(img.src);
    if (!img.naturalWidth) return { frames: [], delays: [] };
    const c = document.createElement('canvas');
    c.width = img.naturalWidth; c.height = img.naturalHeight;
    c.getContext('2d').drawImage(img, 0, 0);
    return { frames: [c], delays: [1000] };
  }

  function gifStopTimer() {
    if (window._gifTimer) { cancelAnimationFrame(window._gifTimer); window._gifTimer = null; }
  }

  function gifStartTimer() {
    gifStopTimer();
    if (GIF_EDITOR.frames.length < 2) return;
    let last = 0;
    const tick = (now) => {
      if (!window._gifTimer) return;
      const cv = document.getElementById('gifCanvas');
      if (!cv || !cv.isConnected) { gifStopTimer(); return; }
      const idx = GIF_EDITOR.idx % GIF_EDITOR.frames.length;
      const srcDelay = GIF_EDITOR.delays[idx];
      const interval = GIF_EDITOR.previewBySource && srcDelay > 0
        ? Math.max(20, srcDelay)
        : 1000 / Math.max(2, GIF_EDITOR.fps);
      if (now - last >= interval) {
        const next = idx + 1;
        if (next >= GIF_EDITOR.frames.length) {
          if (GIF_EDITOR.mode === 'hold') {
            GIF_EDITOR.idx = GIF_EDITOR.frames.length - 1;
            gifStopTimer();
            renderGifFrame();
            return;
          }
          GIF_EDITOR.idx = 0;
        } else {
          GIF_EDITOR.idx = next;
        }
        last = now;
        renderGifFrame();
      }
      window._gifTimer = requestAnimationFrame(tick);
    };
    window._gifTimer = requestAnimationFrame(tick);
  }

  // ---- shared frame compositor (preview and encode use the same math) ----
  function gifAdjFilter() {
    const a = GIF_EDITOR.adj, parts = [];
    if (a.br) parts.push('brightness(' + (1 + a.br / 100) + ')');
    if (a.ct) parts.push('contrast(' + (1 + a.ct / 100) + ')');
    if (a.sa) parts.push('saturate(' + (1 + a.sa / 100) + ')');
    if (a.ex) parts.push('brightness(' + (1 + a.ex / 100) + ')');
    return parts.length ? parts.join(' ') : 'none';
  }
  function gifPlaceRect(sw, sh) {
    const E = GIF_EDITOR, W = 1080, H = 2400;
    if (E.fit === 'stretch') return [E.x, E.y, W, H];
    const s = (E.fit === 'cover' ? Math.max(W / sw, H / sh) : Math.min(W / sw, H / sh)) * E.scale;
    const dw = sw * s, dh = sh * s;
    return [(W - dw) / 2 + E.x, (H - dh) / 2 + E.y, dw, dh];
  }
  function gifTextProgress(p, anim, i, total) {
    const t = Math.max(0, Math.min(1, p));
    let alpha = 1, ox = 0, oy = 0, s = 1, rot = 0;
    const EASE = (x) => x < 0.5 ? 4 * x * x * x : 1 - Math.pow(-2 * x + 2, 3) / 2;
    const e = EASE(t);
    switch (anim) {
      case 'fade': alpha = t; break;
      case 'slideUp': oy = (1 - e) * 300; alpha = t; break;
      case 'slideDown': oy = -(1 - e) * 300; alpha = t; break;
      case 'slideLeft': ox = (1 - e) * 500; alpha = t; break;
      case 'slideRight': ox = -(1 - e) * 500; alpha = t; break;
      case 'zoom': s = 0.4 + 0.6 * e; alpha = t; break;
      case 'type': alpha = t < 0.2 ? t / 0.2 : 1; break;
      case 'wave': oy = Math.sin(t * Math.PI * 4) * 40 * (1 - t); alpha = t; break;
      case 'glow': alpha = 0.55 + 0.45 * Math.sin(t * Math.PI * 3); break;
      case 'letter': { const step = total ? 1 / total : 1; alpha = t >= i * step ? Math.min(1, (t - i * step) / step) : 0; break; }
      case 'bounce': oy = -Math.abs(Math.sin(t * Math.PI * 2)) * 60 * (1 - t); alpha = t; break;
      default: alpha = 1;
    }
    return { alpha, ox, oy, s, rot };
  }
  function gifDrawTextLayers(ctx, cw, ch, p) {
    const k = cw / 1080, layers = GIF_EDITOR.textLayers;
    if (!layers.length) return;
    layers.forEach((L, idx) => {
      if (!L.text) return;
      const { alpha, ox, oy, s, rot } = gifTextProgress(p, L.anim || 'fade', idx, layers.length);
      ctx.save();
      ctx.globalAlpha = Math.max(0, Math.min(1, alpha));
      const fontPx = (L.size || 90) * k * (GIF_EDITOR.scale || 1);
      ctx.font = '900 ' + fontPx + 'px ' + (L.font || 'system-ui, Roboto, sans-serif');
      ctx.textAlign = 'center'; ctx.textBaseline = 'middle';
      ctx.fillStyle = L.color || '#ffffff';
      const cx = cw / 2 + ox * k + GIF_EDITOR.x * k;
      const cy = ch / 2 + oy * k + GIF_EDITOR.y * k;
      ctx.translate(cx, cy); ctx.scale(s, s); ctx.rotate(rot || 0);
      if (L.anim === 'glow') { ctx.shadowColor = L.color || '#fff'; ctx.shadowBlur = 30 * k; }
      ctx.fillText(L.text, 0, 0);
      ctx.restore();
    });
  }
  function gifRenderFrame(ctx, cw, ch, source, prog) {
    const E = GIF_EDITOR, k = cw / 1080;
    const p = (typeof prog === 'number') ? prog : 1;
    ctx.save();
    ctx.fillStyle = E.bg; ctx.fillRect(0, 0, cw, ch);
    const fx = E.intro === 'none' ? 0 : p < 0.2 ? 1 - p / 0.2 : 0;
    const fxOut = E.outro === 'none' ? 0 : p > 0.8 ? (p - 0.8) / 0.2 : 0;
    let tx = 0, ty = 0, ts = 1;
    const act = fx > 0 ? E.intro : fxOut > 0 ? E.outro : 'none';
    const f = Math.max(fx, fxOut);
    if (act === 'slideL') tx = -f * cw;
    else if (act === 'slideR') tx = f * cw;
    else if (act === 'slideUp') ty = -f * ch;
    else if (act === 'slideDown') ty = f * ch;
    else if (act === 'zoomIn') ts = 0.6 + 0.4 * (1 - f);
    else if (act === 'zoomOut') ts = 1 + 0.35 * f;
    else if (act === 'fade') ctx.globalAlpha = 1 - f;
    else if (act === 'fadeUp') { ctx.globalAlpha = 1 - f; ty = -f * ch * 0.6; }
    else if (act === 'fadeDown') { ctx.globalAlpha = 1 - f; ty = f * ch * 0.6; }
    if (tx || ty || ts !== 1) { ctx.translate(cw / 2, ch / 2); if (ts !== 1) ctx.scale(ts, ts); ctx.translate(-cw / 2 + tx, -ch / 2 + ty); }
    if (source) {
      const sw = source.videoWidth || source.width, sh = source.videoHeight || source.height;
      const rect = gifPlaceRect(sw, sh);
      ctx.imageSmoothingEnabled = true; ctx.imageSmoothingQuality = 'high';
      const flt = gifAdjFilter(); if (flt !== 'none') ctx.filter = flt;
      ctx.drawImage(source, rect[0] * k, rect[1] * k, rect[2] * k, rect[3] * k);
      if (flt !== 'none') ctx.filter = 'none';
    }
    gifDrawTextLayers(ctx, cw, ch, p);
    ctx.restore();
  }

  // ---- GPU frame engine (progressive enhancement; CPU fallback) ----
  let GIF_GPU = null;
  function gifWorkerEncode(api, planes) {
    return new Promise((resolve, reject) => {
      const q = api.quant();
      let wk = null, done = false;
      const timer = setTimeout(() => {
        if (done) return; done = true;
        try { wk && wk.terminate(); } catch (e) {}
        reject(new Error('worker timeout'));
      }, 20000);
      try { wk = new Worker(BASE + 'sl-jpegw.js'); } catch (e) { clearTimeout(timer); reject(e); return; }
      wk.onmessage = (e) => {
        if (done) return; done = true; clearTimeout(timer);
        try { wk.terminate(); } catch (e) {}
        if (e.data.error) reject(new Error(e.data.error)); else resolve({ jpg: new Uint8Array(e.data.jpg) });
      };
      wk.onerror = (e) => {
        if (done) return; done = true; clearTimeout(timer);
        try { wk.terminate(); } catch (e) {}
        reject(new Error(String(e.message || 'worker error')));
      };
      wk.postMessage({ id: 1, y: planes.y.buffer, cb: planes.cb.buffer, cr: planes.cr.buffer, qy: q.y, qc: q.c }, [planes.y.buffer, planes.cb.buffer, planes.cr.buffer]);
    });
  }
  async function gifGpuInit() {
    if (GIF_GPU) return GIF_GPU;
    if (!window.StarlightGpu) { GIF_GPU = { mode: 'cpu', why: 'gpu.js missing' }; return GIF_GPU; }
    try {
      const cv = document.createElement('canvas'); cv.width = 270; cv.height = 600;
      const api = window.StarlightGpu.create(cv);
      if (!api) throw new Error('WebGL2 float render targets unavailable');
      // self-test: encode a known test card and require PSNR > 30
      const t = document.createElement('canvas'); t.width = 540; t.height = 1200;
      const x = t.getContext('2d');
      const gr = x.createLinearGradient(0, 0, 540, 1200); gr.addColorStop(0, '#e4ff3c'); gr.addColorStop(0.5, '#3d7bff'); gr.addColorStop(1, '#ff5a5f');
      x.fillStyle = gr; x.fillRect(0, 0, 540, 1200);
      api.setQuality(0.85); api.setLayout([0, 0, 1080, 2400], '#000000', null); api.composite(t);
      const enc = await gifWorkerEncode(api, api.transform());
      const bmp = await createImageBitmap(new Blob([enc.jpg], { type: 'image/jpeg' }));
      const c = document.createElement('canvas'); c.width = 1080; c.height = 2400;
      const cx = c.getContext('2d', { willReadFrequently: true }); cx.drawImage(bmp, 0, 0); bmp.close();
      const got = cx.getImageData(0, 0, 1080, 2400).data;
      const ref = api.pixels();
      let se = 0;
      for (let i = 0; i < ref.length; i += 4) for (let cc = 0; cc < 3; cc++) { const d = ref[i + cc] - got[i + cc]; se += d * d; }
      const psnr = 10 * Math.log10(255 * 255 / (se / (1080 * 2400 * 3)));
      if (!(psnr > 30)) throw new Error('self-test PSNR ' + psnr.toFixed(1));
      GIF_GPU = { mode: 'gpu', api, psnr };
      uiLog(`GPU engine: ${api.renderer} · self-test PSNR ${psnr.toFixed(1)} dB`);
    } catch (e) {
      GIF_GPU = { mode: 'cpu', why: e.message };
    }
    return GIF_GPU;
  }

  function renderGifFrame() {
    const cv = document.getElementById('gifCanvas');
    if (!cv || !cv.isConnected || !GIF_EDITOR.frames.length) return;
    const wrap = cv.parentElement && cv.parentElement.getBoundingClientRect ? cv.parentElement.getBoundingClientRect() : null;
    const cssW = Math.max(80, wrap && wrap.width ? wrap.width : 180);
    const cssH = Math.max(120, wrap && wrap.height ? wrap.height : cssW * (2400 / 1080));
    const dpr = window.devicePixelRatio || 1;
    const w = Math.max(80, Math.round(cssW * dpr));
    const h = Math.max(120, Math.round(cssH * dpr));
    if (cssW < 1 || cssH < 1) return;
    const ctx = cv.getContext('2d', { alpha: false });
    if (!ctx) return;
    if (cv.width !== w || cv.height !== h) { cv.width = w; cv.height = h; }
    cv.style.width = '100%'; cv.style.height = '100%';
    ctx.setTransform(1, 0, 0, 1, 0, 0);
    ctx.globalAlpha = 1;
    ctx.globalCompositeOperation = 'source-over';
    ctx.filter = 'none';
    ctx.imageSmoothingEnabled = true;
    ctx.imageSmoothingQuality = 'high';
    ctx.fillStyle = GIF_EDITOR.bg;
    ctx.fillRect(0, 0, w, h);
    const n = GIF_EDITOR.frames.length;
    const prog = n > 1 ? (GIF_EDITOR.idx % n) / (n - 1) : 1;
    gifRenderFrame(ctx, w, h, GIF_EDITOR.frames[GIF_EDITOR.idx % n], prog);
  }

  function gifSetLabel(id, text) {
    const el = document.getElementById(id);
    if (el) el.textContent = text;
  }

  function gifSyncControls() {
    const vals = { gifX: GIF_EDITOR.x, gifY: GIF_EDITOR.y, gifScale: Math.round(GIF_EDITOR.scale * 100), gifFps: GIF_EDITOR.fps, gifFit: GIF_EDITOR.fit, gifIntro: GIF_EDITOR.intro, gifOutro: GIF_EDITOR.outro };
    Object.keys(vals).forEach(id => { const el = document.getElementById(id); if (el) el.value = vals[id]; });
    const bg = document.getElementById('gifBg'); if (bg) bg.value = GIF_EDITOR.bg;
    const mode = document.getElementById('gifMode'); if (mode) mode.value = GIF_EDITOR.mode;
    [['gifBr', 'br'], ['gifCt', 'ct'], ['gifSa', 'sa'], ['gifEx', 'ex']].forEach(([id, key]) => {
      const el = document.getElementById(id); if (el) el.value = GIF_EDITOR.adj[key];
      gifSetLabel(id + 'Val', GIF_EDITOR.adj[key]);
    });
    gifSetLabel('gifXVal', `${GIF_EDITOR.x}px`);
    gifSetLabel('gifYVal', `${GIF_EDITOR.y}px`);
    gifSetLabel('gifScaleVal', `${Math.round(GIF_EDITOR.scale * 100)}%`);
    gifSetLabel('gifFpsVal', `${GIF_EDITOR.fps} fps`);
  }

  function closeGifEditor() {
    gifStopTimer();
    GIF_EDITOR.frames = [];
    GIF_EDITOR.delays = [];
    const host = document.getElementById('gifEditor');
    if (host) host.innerHTML = '';
  }

  async function openGifEditor(file) {
    gifStopTimer();
    const decoded = await decodeGifToFrames(file);
    const frames = (decoded && decoded.frames) || [];
    const delays = (decoded && decoded.delays) || [];
    uiLog(`GIF decoded frames: ${frames.length} for ${file.name}`);
    if (!frames.length) { toast('Could not decode GIF (0 frames)'); return; }
    GIF_EDITOR.frames = frames;
    GIF_EDITOR.delays = delays.length === frames.length ? delays : frames.map(() => 100);
    GIF_EDITOR.previewBySource = true;
    GIF_EDITOR.idx = 0;
    GIF_EDITOR.fps = 12;
    GIF_EDITOR.scale = 1;
    GIF_EDITOR.x = 0;
    GIF_EDITOR.y = 0;
    GIF_EDITOR.bg = '#000000';
    GIF_EDITOR.mode = 'loop';
    GIF_EDITOR.fit = 'cover';
    GIF_EDITOR.adj = { br: 0, ct: 0, sa: 0, ex: 0 };
    GIF_EDITOR.intro = 'none';
    GIF_EDITOR.outro = 'none';
    GIF_EDITOR.textLayers = [];
    GIF_EDITOR.name = (file.name || 'gif').replace(/[^A-Za-z0-9._-]/g, '_').replace(/\.[^.]+$/, '');
    const host = document.getElementById('gifEditor');
    if (!host) return;
    const totalMs = GIF_EDITOR.delays.reduce((a, b) => a + b, 0);
    const frameNote = frames.length > 1 ? `${frames.length} frames · ${(totalMs / 1000).toFixed(1)} s` : 'static image';
    host.innerHTML = card(title('GIF importer', 'Live preview', ICONS.imp) +
      `<div class="gif-editor-shell">` +
      `<aside class="gif-preview-panel">` +
      `<div class="gif-stage"><canvas id="gifCanvas"></canvas></div>` +
      `<div class="gif-preview-meta"><b>${esc(GIF_EDITOR.name)}</b><span>${frameNote}</span><span>1080×2400</span></div>` +
      `</aside>` +
      `<div class="gif-controls-panel">` +
      `<div class="gif-section-label">Playback</div><div class="control-list">` +
      item('Frame rate', 'Output playback speed (preview follows source timing until changed)', `<div class="gif-control"><input class="gif-slider" type="range" id="gifFps" min="5" max="60" value="12"><span class="gif-value" id="gifFpsVal">12 fps</span></div>`) +
      item('Playback', 'Hold the last frame or loop until boot finishes', `<select class="gif-select" id="gifMode"><option value="hold">Hold last frame</option><option value="loop">Loop</option></select>`) +
      `</div>` +
      `<div class="gif-section-label">Fit &amp; position</div><div class="control-list">` +
      item('Fit', 'How the artwork fits the boot canvas', `<select class="gif-select" id="gifFit"><option value="cover">Cover</option><option value="contain">Contain</option><option value="stretch">Stretch</option></select>`) +
      item('Scale', 'Artwork size on the boot canvas', `<div class="gif-control"><input class="gif-slider" type="range" id="gifScale" min="10" max="300" value="100"><span class="gif-value" id="gifScaleVal">100%</span></div>`) +
      item('Position X', 'Horizontal offset', `<div class="gif-control"><input class="gif-slider" type="range" id="gifX" min="-600" max="600" value="0"><span class="gif-value" id="gifXVal">0px</span></div>`) +
      item('Position Y', 'Vertical offset', `<div class="gif-control"><input class="gif-slider" type="range" id="gifY" min="-1200" max="1200" value="0"><span class="gif-value" id="gifYVal">0px</span></div>`) +
      `</div>` +
      `<div class="gif-section-label">Colour</div><div class="control-list">` +
      item('Background', 'Fill behind transparent GIFs', `<input class="gif-color" type="color" id="gifBg" value="#000000">`) +
      item('Brightness', 'Adjust overall brightness', `<div class="gif-control"><input class="gif-slider" type="range" id="gifBr" min="-100" max="100" value="0"><span class="gif-value" id="gifBrVal">0</span></div>`) +
      item('Contrast', 'Adjust contrast', `<div class="gif-control"><input class="gif-slider" type="range" id="gifCt" min="-100" max="100" value="0"><span class="gif-value" id="gifCtVal">0</span></div>`) +
      item('Saturation', 'Adjust colour saturation', `<div class="gif-control"><input class="gif-slider" type="range" id="gifSa" min="-100" max="100" value="0"><span class="gif-value" id="gifSaVal">0</span></div>`) +
      item('Exposure', 'Adjust exposure', `<div class="gif-control"><input class="gif-slider" type="range" id="gifEx" min="-100" max="100" value="0"><span class="gif-value" id="gifExVal">0</span></div>`) +
      `</div>` +
      `<div class="gif-section-label">Transitions</div><div class="control-list">` +
      item('Intro', 'Entry transition into the animation', `<select class="gif-select" id="gifIntro">${gifOpts(GIF_TRANS, GIF_EDITOR.intro)}</select>`) +
      item('Outro', 'Exit transition at the end', `<select class="gif-select" id="gifOutro">${gifOpts(GIF_TRANS, GIF_EDITOR.outro)}</select>`) +
      `</div></div></div>` +
      `<div class="btn-row gif-action-row">` +
      btn('gifreset', 'Reset') + btn('gifcancel', 'Cancel') + `</div>` +
      `<div class="btn-row" style="margin-top:10px">` +
      btn('gifbuild', 'Build & set boot logo', ICONS.apply) + `</div>`);
    const bind = (id, ev, fn) => { const el = document.getElementById(id); if (el) el.addEventListener(ev, fn); };
    bind('gifFps', 'input', e => { GIF_EDITOR.fps = +e.target.value; GIF_EDITOR.previewBySource = false; gifSetLabel('gifFpsVal', `${GIF_EDITOR.fps} fps`); gifStartTimer(); });
    bind('gifScale', 'input', e => { GIF_EDITOR.scale = (+e.target.value) / 100; gifSetLabel('gifScaleVal', `${e.target.value}%`); renderGifFrame(); });
    bind('gifX', 'input', e => { GIF_EDITOR.x = +e.target.value; gifSetLabel('gifXVal', `${GIF_EDITOR.x}px`); renderGifFrame(); });
    bind('gifY', 'input', e => { GIF_EDITOR.y = +e.target.value; gifSetLabel('gifYVal', `${GIF_EDITOR.y}px`); renderGifFrame(); });
    bind('gifBg', 'input', e => { GIF_EDITOR.bg = e.target.value; renderGifFrame(); });
    bind('gifMode', 'change', e => { GIF_EDITOR.mode = e.target.value; if (GIF_EDITOR.mode === 'loop') GIF_EDITOR.idx = 0; gifStartTimer(); renderGifFrame(); });
    bind('gifFit', 'change', e => { GIF_EDITOR.fit = e.target.value; renderGifFrame(); });
    [['gifBr', 'br'], ['gifCt', 'ct'], ['gifSa', 'sa'], ['gifEx', 'ex']].forEach(([id, key]) => {
      bind(id, 'input', e => { GIF_EDITOR.adj[key] = +e.target.value; gifSetLabel(id + 'Val', e.target.value); renderGifFrame(); });
    });
    bind('gifIntro', 'change', e => { GIF_EDITOR.intro = e.target.value; renderGifFrame(); });
    bind('gifOutro', 'change', e => { GIF_EDITOR.outro = e.target.value; renderGifFrame(); });
    renderGifFrame();
    gifStartTimer();
    gifSyncControls();
    if (host.scrollIntoView) host.scrollIntoView({ behavior: 'smooth', block: 'start' });
  }

  async function buildGifBoot() {
    if (!GIF_EDITOR.frames.length) { toast('No GIF loaded'); return; }
    const fps = Math.max(1, Math.min(120, GIF_EDITOR.fps));
    const mode = GIF_EDITOR.mode;
    const total = GIF_EDITOR.frames.length;
    const W = 1080, H = 2400;
    showImportProgress(6, 'Preparing engine…', '');
    const fe = await gifGpuInit();
    const hasFx = Object.values(GIF_EDITOR.adj).some(v => v) || GIF_EDITOR.intro !== 'none' || GIF_EDITOR.outro !== 'none' || GIF_EDITOR.textLayers.length;
    const gpu = fe.mode === 'gpu' ? fe.api : null;
    let engineLabel = gpu ? 'GPU · ' + (gpu.renderer || 'WebGL2') + (hasFx ? ' + fx' : '') : 'CPU · ' + (fe.why || 'canvas');
    showImportProgress(8, 'Encoding GIF frames…', engineLabel);
    // Render each edited frame to a 1080x2400 JPEG (GPU DCT/Huffman when available).
    const jpegs = [];
    const fxCanvas = document.createElement('canvas'); fxCanvas.width = W; fxCanvas.height = H;
    const fxCtx = fxCanvas.getContext('2d');
    const cpuEncodeOne = async (f, prog) => {
      const cv = document.createElement('canvas'); cv.width = W; cv.height = H;
      gifRenderFrame(cv.getContext('2d'), W, H, f, prog);
      const blob = await new Promise(res => cv.toBlob(res, 'image/jpeg', 0.85));
      return new Uint8Array(await blob.arrayBuffer());
    };
    let gpuActive = !!gpu;
    for (let i = 0; i < total; i++) {
      const f = GIF_EDITOR.frames[i];
      const prog = total > 1 ? i / (total - 1) : 1;
      let jpgBuf = null;
      if (gpuActive) {
        try {
          if (hasFx) {
            gifRenderFrame(fxCtx, W, H, f, prog);
            gpu.setLayout([0, 0, W, H], '#000000', null);
            gpu.composite(fxCanvas);
          } else {
            const fr = gifPlaceRect(f.width || f.videoWidth, f.height || f.videoHeight);
            gpu.setLayout(fr, GIF_EDITOR.bg, null);
            gpu.composite(f);
          }
          jpgBuf = (await gifWorkerEncode(gpu, gpu.transform())).jpg;
        } catch (e) {
          gpuActive = false;
          engineLabel = 'CPU · ' + String((e && e.message) || e);
        }
      }
      if (!jpgBuf) jpgBuf = await cpuEncodeOne(f, prog);
      jpegs.push(jpgBuf);
      showImportProgress(8 + Math.round((i + 1) / total * 55), 'Encoding GIF frames…', `${i + 1}/${total} · ${engineLabel}`);
    }
    // Assemble the final boot zip in-browser (fast, single upload).
    const enc = new TextEncoder();
    const desc = mode === 'hold'
      ? `g ${W} ${H} 0 0 ${fps}\nc 1 0 part0\np 0 0 part1\n`
      : `g ${W} ${H} 0 0 ${fps}\nc 1 0 part0\np 0 0 part1\n`;
    const files = [{ name: 'desc.txt', data: enc.encode(desc) }];
    for (let i = 0; i < total; i++) {
      files.push({ name: `part0/${String(i).padStart(5, '0')}.jpg`, data: jpegs[i] });
    }
    if (mode === 'hold') files.push({ name: 'part1/00000.jpg', data: jpegs[total - 1] });
    if (mode === 'loop') for (let i = 0; i < total; i++) files.push({ name: `part1/${String(i).padStart(5, '0')}.jpg`, data: jpegs[i] });
    const zip = zipStore(files);
    showImportProgress(70, 'Uploading boot zip…', '');
    const safeName = (GIF_EDITOR.name || 'gif_import').replace(/[^A-Za-z0-9._-]/g, '_');
    const dest = `${IMPORT_DIR}/${safeName}_gif.zip`;
    await execAsync(`mkdir -p ${shq(IMPORT_DIR)}`);
    await execAsync(`rm -f ${shq(dest)}`);
    await sendBytes(zip, dest);
    showImportProgress(92, 'Installing…', '');
    let applied;
    if (window.ksu) {
      applied = await execAsync(`sh ${MODDIR}/ctl.sh bootanim frames ${shq(dest)}`);
    } else {
      mock.bootanim = `custom:${safeName}`;
      applied = 'GIF boot logo built (preview)';
    }
    hideImportProgress();
    if (backendFailed(applied)) { toast('Build failed: ' + applied); return; }
    gifStopTimer();
    BOOT_STRIPS.clear();
    toast(String(applied || 'GIF boot logo set'));
    await refresh();
  }

  async function refresh() {
    const out = await execAsync(`sh ${MODDIR}/ctl.sh status`);
    status = parseStatus(out);

    const badge = document.getElementById('rebootBadge');
    if (badge) badge.classList.toggle('hidden', status.reboot_needed !== '1');

    const v = document.getElementById('footerVersion');
    if (v) {
      const ver = status.version || '2.0';
      v.textContent = `${ver.startsWith('v') ? ver : 'v' + ver} · ${window.ksu ? 'KernelSU' : 'Preview'}`;
    }

    render();
  }

  function init() {
    const savedMode = localStorage.getItem('glassMode') || 'liquid';
    document.documentElement.setAttribute('data-glass', savedMode);

    // Always open on Dashboard. A valid hash is only honoured after an
    // explicit tab click in this browser session; stale localStorage or a
    // leftover #boot hash must not hijack the first screen.
    let tabClicked = false;
    try { tabClicked = sessionStorage.getItem('starlightTabClick') === '1'; } catch (e) {}
    const hashTab = location.hash.replace(/^#/, '');
    activeTab = 'dashboard';
    if (tabClicked && hashTab && TABS.some(t => t[0] === hashTab)) {
      activeTab = hashTab;
    } else if (location.hash !== '#dashboard') {
      try { history.replaceState(null, '', '#dashboard'); } catch (e) { location.hash = 'dashboard'; }
    }
    localStorage.removeItem('activeTab');

    videoEngine.init();
    renderTabs();
    render();
    refresh();

    document.addEventListener('click', onClick);
    document.addEventListener('change', onChange);

    let logInterval = null;
    function refreshLogs() {
      execAsync(`sh ${MODDIR}/ctl.sh logs`).then(out => {
        const p = document.getElementById('logs');
        if (p && p.offsetParent !== null) {
          p.textContent = parseFlat(out) || '(no logs)';
          p.setAttribute('data-loaded', '1');
          p.scrollTop = p.scrollHeight;
        }
      });
    }
    function toggleAutoLogs() {
      const toggle = document.getElementById('autoLogsToggle');
      if (!toggle) return;
      if (toggle.checked) {
        localStorage.setItem('autoLogs', '1');
        if (!logInterval) logInterval = setInterval(refreshLogs, 3000);
      } else {
        localStorage.setItem('autoLogs', '0');
        if (logInterval) clearInterval(logInterval);
        logInterval = null;
      }
    }
    document.addEventListener('change', function (e) {
      if (e.target && e.target.id === 'autoLogsToggle') toggleAutoLogs();
    });
    if (localStorage.getItem('autoLogs') === '1') setTimeout(toggleAutoLogs, 500);

    document.addEventListener('keydown', function (e) {
      if (e.key !== 'Enter' && e.key !== ' ') return;
      const el = e.target;
      if (el && el.hasAttribute && (el.hasAttribute('data-theme') || el.hasAttribute('data-live') || el.hasAttribute('data-hold') || el.hasAttribute('data-boot'))) {
        e.preventDefault();
        el.click();
      }
    });

    function restoreGifPreview() {
      if (!GIF_EDITOR.frames.length) return;
      const cv = document.getElementById('gifCanvas');
      if (!cv || !cv.isConnected) return;
      requestAnimationFrame(() => renderGifFrame());
    }
    window.addEventListener('scroll', restoreGifPreview, { passive: true, capture: true });
    window.addEventListener('resize', restoreGifPreview, { passive: true });
    document.addEventListener('visibilitychange', () => { if (!document.hidden) restoreGifPreview(); });

    const fileInput = document.getElementById('fileInput');
    if (fileInput) {
      fileInput.addEventListener('change', () => {
        if (fileInput.files && fileInput.files[0]) {
            const target = fileInput.dataset.target || 'wallpaper';
            importFile(fileInput.files[0], target);
        }
        fileInput.value = '';
      });
    }

    const badge = document.getElementById('rebootBadge');
    if (badge) badge.addEventListener('click', () => {
      execAsync(`sh ${MODDIR}/ctl.sh reboot`);
      toast('Rebooting…');
    });

    const modeBadge = document.getElementById('modeBadge');
    if (modeBadge) {
      const modes = ['liquid', 'crystal', 'solid'];
      let modeIdx = Math.max(0, modes.indexOf(savedMode));
      modeBadge.textContent = modes[modeIdx].charAt(0).toUpperCase() + modes[modeIdx].slice(1);
      modeBadge.addEventListener('click', () => {
        modeIdx = (modeIdx + 1) % modes.length;
        document.documentElement.setAttribute('data-glass', modes[modeIdx]);
        localStorage.setItem('glassMode', modes[modeIdx]);
        modeBadge.textContent = modes[modeIdx].charAt(0).toUpperCase() + modes[modeIdx].slice(1);
        toast(`Glass mode: ${modes[modeIdx]}`);
      });
    }

    // OPTIMIZED THROTTLED LIGHT TRACKER (Prevents lag)
    let pointerX = 0, pointerY = 0, needsLightUpdate = false, isLooping = false;
    let glassElements = [];

    window.updateGlassCache = function () {
      glassElements = Array.from(document.querySelectorAll('.glass, .liquid-card'));
    };

    function doLightUpdate() {
      if (!needsLightUpdate) { isLooping = false; return; }
      glassElements.forEach(el => {
        const rect = el.getBoundingClientRect();
        el.style.setProperty('--mx', `${pointerX - rect.left}px`);
        el.style.setProperty('--my', `${pointerY - rect.top}px`);
      });
      needsLightUpdate = false;
      requestAnimationFrame(doLightUpdate);
    }

    function queueLightUpdate(cx, cy) {
      pointerX = cx;
      pointerY = cy;
      needsLightUpdate = true;
      if (!isLooping) {
        isLooping = true;
        requestAnimationFrame(doLightUpdate);
      }
    }

    window.addEventListener('pointermove', e => queueLightUpdate(e.clientX, e.clientY), { passive: true });
    window.addEventListener('touchmove', e => { if (e.touches[0]) queueLightUpdate(e.touches[0].clientX, e.touches[0].clientY); }, { passive: true });

    let angle = 0;
    function ambientShimmer() {
      if (!needsLightUpdate) {
        angle += 0.015;
        queueLightUpdate(window.innerWidth * 0.5 + Math.cos(angle) * (window.innerWidth * 0.35), window.innerHeight * 0.35 + Math.sin(angle * 0.8) * (window.innerHeight * 0.25));
      }
      requestAnimationFrame(ambientShimmer);
    }
    ambientShimmer();
  }

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', init);
  else init();

})();
