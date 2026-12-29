/* Десять динамичных дизайнов одного ClickGUI «Папки».
   Разметка везде одна — меняются палитра, шрифт заголовков и живая графика:
   дымка, волны, глоу, разлёт, стекло, шторка, перспектива.
   css — стили дизайна (вставляются <style data-skin-id>), dynamic(screen, host, ctx) — его движение. */
(() => {
  const hp = (hex, k) => {
    hex = String(hex || '#000000').replace('#', '');
    if (hex.length !== 6) return '#000000';
    return '#' + [0, 2, 4].map(i => Math.round(parseInt(hex.slice(i, i + 2), 16) * k).toString(16).padStart(2, '0')).join('');
  };
  const FONT = {
    ui: '"Manrope", "Plex Sans", system-ui, sans-serif',
    thin: '"Raleway", "Manrope", sans-serif',
    wide: '"Unbounded", "Manrope", sans-serif',
    uncial: '"Tenor Sans", "Manrope", sans-serif',
    serif: '"Playfair Display", "Raleway", serif',
    mono: '"JetBrains Mono", "Plex Mono", ui-monospace, monospace',
  };

  // общие куски css
  const HEAD = (font, size, weight, spacing, extra = '') => `
    .fld-card-name, .fld-brand, .fld-pop-name, .gui-modal-head b { font-family: ${font}; font-weight: ${weight}; }
    .fld-card-name { font-size: ${size}; letter-spacing: ${spacing}; line-height: 1.12; ${extra} }
    .fld-brand { letter-spacing: ${spacing}; }
    .fld-pop-name { letter-spacing: ${spacing}; }
  `;
  const NO_PSEUDO = '';

  const SKINS = [
    // ================================================================= 01 · Папки (база)
    {
      id: 'base', name: 'Папки', dot: '#F0442E',
      about: 'База: тёмный графит, тонкие линии, один акцент, ровные 120–180 мс. Точка отсчёта, с которой сравниваем остальные.',
    },

    // ================================================================= 02 · Дымка
    {
      id: 'mist', name: 'Дымка', dot: '#9FB4C8',
      about: 'Дымка: три размытых облака дрейфуют под окном, окно и панель — матовое стекло. Заголовки — Raleway 300 в разрядку, тонкие и широкие. Включённая карточка мягко светится, над ней поднимается пар.',
      head: [FONT.thin, 14.5, 300, '.09em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fld-frame { position: absolute; inset: 4px; border: 1px solid var(--line); pointer-events: none; border-radius: 14px; }
        .fx .mist-a, .fx .mist-b, .fx .mist-c {
          position: absolute; border-radius: 50%; filter: blur(52px); mix-blend-mode: screen; will-change: transform;
        }
        .fx .mist-a { left: -14%; top: -22%; width: 70%; height: 120%; background: radial-gradient(closest-side, color-mix(in srgb, var(--accent) 34%, transparent), transparent 72%); animation: drift1 26s ease-in-out infinite; }
        .fx .mist-b { right: -18%; top: 12%; width: 64%; height: 110%; background: radial-gradient(closest-side, color-mix(in srgb, var(--accent-2) 36%, transparent), transparent 72%); animation: drift2 32s ease-in-out infinite; }
        .fx .mist-c { left: 22%; bottom: -34%; width: 62%; height: 90%; background: radial-gradient(closest-side, color-mix(in srgb, var(--text) 16%, transparent), transparent 70%); animation: drift3 38s ease-in-out infinite; }
        .lab-screen.light .fx .mist-a, .lab-screen.light .fx .mist-b { mix-blend-mode: multiply; opacity: .55; }
        .lab-screen.light .fx .mist-c { opacity: .35; }
        .fx .shield { position: absolute; inset: 0; background: radial-gradient(120% 90% at 50% 40%, transparent 40%, color-mix(in srgb, var(--bg) 70%, transparent) 100%); }

        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          background: color-mix(in srgb, var(--panel) 66%, transparent);
          -webkit-backdrop-filter: blur(22px) saturate(140%); backdrop-filter: blur(22px) saturate(140%);
          border-color: color-mix(in srgb, var(--text) 14%, transparent); border-radius: 16px;
          box-shadow: 0 34px 80px -36px var(--shadow), inset 0 1px 0 color-mix(in srgb, var(--text) 22%, transparent);
          transition: left .3s cubic-bezier(0.22, 1, 0.36, 1), box-shadow .3s, border-radius .3s, background-color .3s, transform .3s cubic-bezier(0.22, 1, 0.36, 1);
        }
        .fld-tabs { background: transparent; border-bottom: 1px solid var(--line); padding: 10px 12px 0; }
        .fld-tab { border-radius: 10px; padding: 0 12px; font-weight: 300; letter-spacing: .05em; }
        .fld-tab-ic { opacity: .7; }
        .fld-tab.on { background: color-mix(in srgb, var(--text) 12%, transparent); box-shadow: inset 0 0 0 1px color-mix(in srgb, var(--text) 12%, transparent); }
        .fld-card {
          background: color-mix(in srgb, var(--text) 7%, transparent); border-radius: 14px; min-height: 104px;
          border: 1px solid transparent; overflow: hidden; isolation: isolate;
          transition: transform .3s cubic-bezier(0.22, 1, 0.36, 1), background .25s, box-shadow .3s, border-color .25s;
        }
        .fld-card::after {
          content: ""; position: absolute; left: 10%; right: 10%; top: -14px; height: 26px; border-radius: 50%;
          background: radial-gradient(closest-side, color-mix(in srgb, var(--text) 40%, transparent), transparent);
          filter: blur(12px); opacity: 0; transition: opacity .5s, transform .6s; transform: translateY(10px); pointer-events: none; z-index: -1;
        }
        .fld-card:hover { background: color-mix(in srgb, var(--text) 11%, transparent); transform: translateY(-2px); border-color: var(--line); }
        .fld-card.is-on {
          background: color-mix(in srgb, var(--accent) 15%, transparent);
          border-color: color-mix(in srgb, var(--accent) 40%, transparent);
          box-shadow: 0 0 0 1px color-mix(in srgb, var(--accent) 16%, transparent), 0 18px 40px -24px var(--accent);
        }
        .fld-card.is-on::after { opacity: 1; transform: translateY(-6px); animation: mistSteam 5.5s ease-in-out infinite; }
        @keyframes mistSteam { 0%, 100% { opacity: .35; transform: translateY(-4px) scaleX(.92); } 50% { opacity: .8; transform: translateY(-16px) scaleX(1.08); } }
        .fld-card.is-on .fld-card-name { color: var(--text); }
        .fld-card.is-on .fld-card-desc { color: color-mix(in srgb, var(--text) 62%, transparent); }
        .fld-card.is-open { border-color: color-mix(in srgb, var(--accent) 64%, transparent); }
        .fld-card::before { display: none; }
        .fld-card-name { text-transform: none; }
        .sw { background: color-mix(in srgb, var(--text) 18%, transparent); }
        .field, .mt-row, .row, .th, .btn { border-radius: 12px; background: color-mix(in srgb, var(--text) 7%, transparent); }
        .chip { border-radius: 999px; }
        .mt-fill { background: color-mix(in srgb, var(--text) 13%, transparent); border-radius: 12px; transition: width .22s cubic-bezier(0.22, 1, 0.36, 1); }
        .fld-pop { box-shadow: 0 34px 80px -36px var(--shadow), inset 0 1px 0 color-mix(in srgb, var(--text) 22%, transparent); }
        .fld[data-pop="left"] .fld-win, .fld[data-pop="right"] .fld-win { box-shadow: 0 34px 80px -36px var(--shadow), inset 0 1px 0 color-mix(in srgb, var(--text) 22%, transparent), 0 0 90px -40px var(--accent); }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const fx = host.gui.ownerDocument.createElement('div');
        fx.className = 'fx mist-fx';
        fx.innerHTML = '<i class="mist-a"></i><i class="mist-b"></i><i class="mist-c"></i><i class="shield"></i>';
        gui.append(fx);
        // тонкая рамка, которая дышит вместе с открытой панелью
        const frame = host.gui.ownerDocument.createElement('div');
        frame.className = 'fld-frame';
        const fld = host.gui.querySelector('.fld');
        if (fld) fld.append(frame);
        const anim = (el, shift) => {
          if (el && el.animate) el.animate([{ transform: 'none' }, { transform: 'translateY(' + shift + 'px) scale(1.01)' }, { transform: 'none' }], { duration: 900, easing: 'cubic-bezier(0.22, 1, 0.36, 1)', delay: shift });
        };
        const mo = new MutationObserver(() => {
          const win = gui.querySelector('.fld-win');
          const cards = gui.querySelectorAll('.fld-card');
          if (win && win.animate) win.animate([{ opacity: .6, transform: 'translateY(6px) scale(.995)' }, { opacity: 1, transform: 'none' }], { duration: 260, easing: 'cubic-bezier(0.22, 1, 0.36, 1)' });
          cards.forEach((c, i) => {
            if (c.animate && c.__seen === undefined) { c.__seen = 1; }
          });
        });
        mo.observe(gui, { childList: true, subtree: true });
        return () => mo.disconnect();
      },
    },

    // ================================================================= 03 · Глоу
    {
      id: 'glow', name: 'Глоу', dot: '#FF6A3D',
      about: 'Глоу: чёрная ночь, свет под карточками реагирует на курсор, под окном медленно вращается тёплый ореол. Заголовки — Unbounded 300, широкие и плоские. Включённое горит, курсор оставляет световой шлейф.',
      head: [FONT.wide, 13, 300, '.02em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .orb {
          position: absolute; left: 50%; top: 50%; width: 78%; height: 92%; margin: -46% 0 0 -39%;
          background: conic-gradient(from var(--turn, 0deg), color-mix(in srgb, var(--accent) 60%, transparent), color-mix(in srgb, var(--accent-2) 50%, transparent), transparent 62%, color-mix(in srgb, var(--accent) 60%, transparent));
          filter: blur(64px) saturate(160%); opacity: .62; border-radius: 50%;
          animation: orgSpin 34s linear infinite; will-change: transform;
        }
        .fx .orb2 { position: absolute; inset: 0; background: radial-gradient(90% 70% at 50% 45%, transparent 30%, var(--bg) 92%); }
        @keyframes orgSpin { to { transform: rotate(360deg); } }
        .fx .sheen {
          position: absolute; inset: 0; pointer-events: none;
          background: radial-gradient(280px circle at var(--mx, 50%) var(--my, 40%), color-mix(in srgb, var(--accent) 26%, transparent), transparent 70%);
          mix-blend-mode: screen; opacity: .9;
        }
        .lab-screen.light .fx .orb { opacity: .3; filter: blur(70px) saturate(120%); }
        .lab-screen.light .fx .sheen { mix-blend-mode: multiply; opacity: .35; }

        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          background: color-mix(in srgb, var(--panel) 94%, #000); border-radius: 14px;
          border-color: color-mix(in srgb, var(--accent) 22%, transparent);
          box-shadow: 0 0 0 1px color-mix(in srgb, var(--accent) 10%, transparent), 0 26px 70px -30px color-mix(in srgb, var(--accent) 46%, transparent), inset 0 1px 0 color-mix(in srgb, var(--text) 12%, transparent);
          transition: left .3s cubic-bezier(0.22, 1, 0.36, 1), box-shadow .3s, transform .3s cubic-bezier(0.22, 1, 0.36, 1), background-color .3s;
        }
        .fld-tabs { background: var(--well); border-bottom: 1px solid color-mix(in srgb, var(--accent) 16%, transparent); }
        .fld-tab { font-weight: 300; letter-spacing: .04em; }
        .fld-tab.on {
          color: var(--accent); background: transparent;
          text-shadow: 0 0 18px color-mix(in srgb, var(--accent) 70%, transparent);
          box-shadow: inset 0 -2px 0 var(--accent), 0 10px 28px -12px var(--accent);
        }
        .fld-tab.on .fld-tab-ic { color: var(--accent); filter: drop-shadow(0 0 6px var(--accent)); }
        .fld-grid { background: radial-gradient(600px circle at var(--mx, 50%) var(--my, 45%), color-mix(in srgb, var(--accent) 9%, transparent), transparent 62%); }
        .fld-card {
          background: color-mix(in srgb, var(--panel-2) 76%, transparent); border-radius: 12px;
          border: 1px solid color-mix(in srgb, var(--text) 7%, transparent);
          transition: transform .3s cubic-bezier(0.22, 1, 0.36, 1), border-color .25s, box-shadow .3s, background .25s;
        }
        .fld-card:hover { border-color: color-mix(in srgb, var(--accent) 42%, transparent); box-shadow: 0 0 26px -8px color-mix(in srgb, var(--accent) 44%, transparent); transform: translateY(-2px); }
        .fld-card.is-on {
          background: color-mix(in srgb, var(--accent) 9%, var(--panel-2));
          border-color: color-mix(in srgb, var(--accent) 58%, transparent);
          box-shadow: 0 0 30px -8px color-mix(in srgb, var(--accent) 60%, transparent), inset 0 0 24px -14px var(--accent);
        }
        .fld-card.is-on .fld-card-name { color: var(--accent); text-shadow: 0 0 16px color-mix(in srgb, var(--accent) 60%, transparent); }
        .fld-card.is-on::before { display: none; }
        .fld-card.is-open { border-color: var(--accent); box-shadow: 0 0 34px -6px var(--accent); }
        .sw.on { box-shadow: 0 0 16px -2px var(--accent); }
        .mt-row { border-radius: 9px; background: color-mix(in srgb, var(--text) 6%, transparent); }
        .mt-fill { background: linear-gradient(90deg, color-mix(in srgb, var(--accent) 30%, transparent), color-mix(in srgb, var(--accent) 8%, transparent)); }
        .mt-row[data-type="bool"].on .mt-fill { background: color-mix(in srgb, var(--accent) 18%, transparent); }
        .field, .row, .th, .btn { border-radius: 9px; }
        .scene { filter: brightness(.45) saturate(1.2); }
        .fld-mark { box-shadow: 0 0 14px var(--accent); }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = host.gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx glow-fx';
        fx.innerHTML = '<i class="orb"></i><i class="orb2"></i><i class="sheen"></i>';
        gui.insertBefore(fx, gui.firstChild && gui.firstChild.classList && gui.firstChild.classList.contains('scene') ? gui.firstChild.nextSibling : gui.firstChild);
        const grid = gui.querySelector('.fld-grid');
        let raf = 0, target = { x: 50, y: 45 }, now = { x: 50, y: 45 };
        const onMove = (e) => {
          const r = gui.getBoundingClientRect();
          const k = gui.__k || 1;
          target.x = ((e.clientX - r.left) / k) / 960 * 100;
          target.y = ((e.clientY - r.top) / k) / 540 * 100;
        };
        const tick = () => {
          now.x += (target.x - now.x) * 0.14; now.y += (target.y - now.y) * 0.14;
          fx.style.setProperty('--mx', now.x.toFixed(2) + '%');
          fx.style.setProperty('--my', now.y.toFixed(2) + '%');
          gui.style.setProperty('--mx', now.x.toFixed(2) + '%');
          gui.style.setProperty('--my', now.y.toFixed(2) + '%');
          if (grid) { grid.style.setProperty('--mx', now.x.toFixed(2) + '%'); grid.style.setProperty('--my', now.y.toFixed(2) + '%'); }
          raf = requestAnimationFrame(tick);
        };
        gui.addEventListener('pointermove', onMove);
        raf = requestAnimationFrame(tick);
        return () => { cancelAnimationFrame(raf); gui.removeEventListener('pointermove', onMove); };
      },
    },

    // ================================================================= 04 · Волна
    {
      id: 'wave', name: 'Волна', dot: '#5AD39A',
      about: 'Волна: под окном катятся концентрические дуги, активная категория — акцентная пилюля. Карточки выезжают волной (столбец за столбцом), при наведении приподнимаются, тумблеры на пружинке, шкалы догоняют значение.',
      head: [FONT.thin, 14, 400, '.06em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .waves { position: absolute; inset: 0; }
        .fx .waves i {
          position: absolute; left: 50%; top: 54%; width: 240px; height: 240px; margin: -120px 0 0 -120px;
          border-radius: 50%; border: 1px solid color-mix(in srgb, var(--accent) 46%, transparent);
          opacity: 0; animation: waveRipple 5.2s cubic-bezier(0.22, 1, 0.36, 1) infinite;
        }
        .fx .waves i:nth-child(2) { animation-delay: 1.3s; }
        .fx .waves i:nth-child(3) { animation-delay: 2.6s; }
        .fx .waves i:nth-child(4) { animation-delay: 3.9s; }
        @keyframes waveRipple {
          0% { transform: scale(.2); opacity: 0; }
          18% { opacity: .8; }
          100% { transform: scale(4.6); opacity: 0; }
        }
        .fx .wash { position: absolute; inset: 0; background: linear-gradient(180deg, transparent 40%, color-mix(in srgb, var(--accent) 10%, transparent) 100%); }
        .lab-screen.light .fx .waves i { border-color: color-mix(in srgb, var(--accent) 60%, transparent); }
        .fx .waves i + i { filter: blur(1px); }

        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          border-radius: 24px; border-color: transparent;
          box-shadow: 0 34px 78px -36px var(--shadow), inset 0 0 0 1px var(--line), inset 0 1px 0 color-mix(in srgb, var(--text) 16%, transparent);
          transition: left .32s cubic-bezier(0.22, 1, 0.36, 1), transform .32s cubic-bezier(0.22, 1, 0.36, 1), box-shadow .3s, background-color .3s;
        }
        .fld-tabs { background: transparent; border-bottom: 1px solid var(--line); padding: 12px 12px 0; gap: 5px; }
        .fld-tab { height: 32px; padding: 0 15px; border-radius: 999px; top: 0; font-weight: 400; letter-spacing: .03em; }
        .fld-tab.on { height: 32px; background: var(--accent); color: var(--on-accent); box-shadow: 0 12px 26px -12px var(--accent); }
        .fld-tab.on .fld-tab-ic { color: var(--on-accent); }
        .fld-card {
          border-radius: 20px; background: var(--panel-2); border: 1px solid transparent;
          transition: transform .34s cubic-bezier(0.22, 1, 0.36, 1), background .22s, border-color .22s, box-shadow .3s;
        }
        .fld-card:hover { transform: translateY(-4px); box-shadow: 0 20px 32px -24px var(--shadow); border-color: var(--line-strong); }
        .fld-card.is-on { background: color-mix(in srgb, var(--accent) 14%, var(--panel-2)); box-shadow: 0 16px 32px -22px var(--accent); }
        .fld-card.is-on::before { display: none; }
        .fld-card.is-open { border-color: color-mix(in srgb, var(--accent) 60%, transparent); }
        .fld-card-name { transition: color .18s, letter-spacing .3s cubic-bezier(0.22, 1, 0.36, 1); }
        .fld-card:hover .fld-card-name { letter-spacing: .09em; }
        .sw { width: 32px; height: 18px; border-radius: 9px; }
        .sw i { width: 14px; height: 14px; transition: transform .3s cubic-bezier(0.34, 1.56, 0.64, 1), background .2s; }
        .sw.on i { transform: translateX(14px); }
        .sw.sm { width: 26px; height: 15px; border-radius: 8px; }
        .sw.sm i { width: 11px; height: 11px; }
        .sw.sm.on i { transform: translateX(11px); }
        .mt-row, .row, .field, .th { border-radius: 14px; }
        .chip { border-radius: 999px; }
        .mt-fill { border-radius: 14px; background: color-mix(in srgb, var(--text) 13%, transparent); transition: width .3s cubic-bezier(0.22, 1, 0.36, 1); }
        .fld-card { animation: waveIn .52s cubic-bezier(0.22, 1, 0.36, 1) both; animation-delay: calc(var(--i, 0) * 82ms); }
        @keyframes waveIn { from { opacity: 0; transform: translateY(22px) scale(.94); } to { opacity: 1; transform: none; } }
        .fld-pop.in { animation: popWave .42s cubic-bezier(0.22, 1, 0.36, 1) both; }
        @keyframes popWave { from { opacity: 0; transform: translateY(12px) scale(.96); } to { opacity: 1; transform: none; } }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx wave-fx';
        fx.innerHTML = '<i class="waves"><i></i><i></i><i></i><i></i></i><i class="wash"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // волна по клику: от нажатой карточки расходится круг
        const grid = gui.querySelector('.fld-grid');
        if (grid) {
          grid.addEventListener('pointerdown', (e) => {
            const card = e.target.closest('.fld-card');
            if (!card) return;
            const r = card.getBoundingClientRect();
            const ring = doc.createElement('span');
            ring.className = 'rip';
            const cs = getComputedStyle(card).backgroundColor;
            ring.style.cssText = 'position:absolute;left:' + (e.clientX - r.left) + 'px;top:' + (e.clientY - r.top) + 'px;width:' + Math.max(r.width, r.height) + 'px;height:' + Math.max(r.width, r.height) + 'px;color:' + cs + ';opacity:1;background:color-mix(in srgb, var(--accent) 30%, transparent);z-index:0;';
            card.append(ring);
            setTimeout(() => ring.remove(), 520);
          });
        }
        return null;
      },
    },

    // ================================================================= 05 · Редакционное
    {
      id: 'editorial', name: 'Редакционное', dot: '#D4A24C',
      about: 'Журнальная вёрстка: волосяные линии вместо карточек, заголовки — Playfair Display 500, 18 px, с отрицательным трекингом. Кадр виньетирован, панель настроек — форма-таблица.',
      head: [FONT.serif, 18, 500, '-.02em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .vig { position: absolute; inset: 0; background: radial-gradient(120% 100% at 50% 45%, transparent 52%, color-mix(in srgb, #000 46%, transparent) 100%); }
        .lab-screen.light .fx .vig { background: radial-gradient(120% 100% at 50% 45%, transparent 52%, color-mix(in srgb, #6b5a3c 26%, transparent) 100%); }
        .fx .rule { position: absolute; left: 8%; right: 8%; top: 0; height: 1px; background: linear-gradient(90deg, transparent, color-mix(in srgb, var(--accent) 70%, transparent), transparent); }
        .fld-win, .fld-pop, .gui-modal, .gui-menu { border-radius: 2px; border-color: var(--line-strong); box-shadow: 0 30px 70px -34px var(--shadow); }
        .fld-top { height: 58px; border-bottom: 1px solid var(--line-strong); }
        .fld-mark { border-radius: 0; width: 8px; height: 18px; }
        .fld-tabs { background: transparent; padding: 12px 14px 0; gap: 0; border-bottom: 1px solid var(--line-strong); }
        .fld-tab { height: 28px; padding: 0 10px; border-radius: 0; top: 0; font: 400 12px/1 ${FONT.ui}; letter-spacing: .04em; color: var(--faint); }
        .fld-tab.on { height: 28px; background: transparent; color: var(--text); font-weight: 500; box-shadow: inset 0 -1px 0 var(--text); }
        .fld-tab-ic { display: none; }
        .fld-cards { gap: 0; border-top: 1px solid var(--line); }
        .fld-card { border-radius: 0; background: transparent; border: 0; border-bottom: 1px solid var(--line); padding: 16px 14px 14px 22px; min-height: 106px; transition: background .2s, padding-left .3s cubic-bezier(0.22, 1, 0.36, 1); }
        .fld-card:hover { background: color-mix(in srgb, var(--text) 4%, transparent); padding-left: 28px; }
        .fld-card.is-on { background: transparent; }
        .fld-card.is-open { border-color: var(--line); background: color-mix(in srgb, var(--text) 5%, transparent); }
        .fld-card-name { color: var(--text); }
        .fld-card-desc { font-size: 11.5px; line-height: 1.5; color: var(--dim); -webkit-line-clamp: 3; }
        .fld-card::before { left: 6px; border-radius: 0; width: 2px; }
        .fld-card.is-on::before { height: 56%; margin-top: -28%; }
        .fld-card-top { gap: 12px; align-items: flex-start; }
        .fld-card-foot { margin-top: 4px; }
        .mt-row, .row, .field, .th, .btn, .chip { border-radius: 2px; font-family: ${FONT.ui}; }
        .mt-row { background: transparent; box-shadow: inset 0 -1px 0 var(--line); padding: 0 2px; height: 34px; }
        .mt-row:hover { background: color-mix(in srgb, var(--text) 4%, transparent); }
        .mt-fill { background: color-mix(in srgb, var(--text) 7%, transparent); }
        .mt-row[data-type="bool"].on .mt-fill { background: color-mix(in srgb, var(--accent) 12%, transparent); }
        .mt-row.is-multi { padding: 12px 2px; }
        .mt-name { font-size: 12.5px; }
        .fld-pop-head { padding: 14px 12px 12px 14px; }
        .gui-modal-head b { font-size: 18px; }
        .fld-card { animation: edIn .46s cubic-bezier(0.22, 1, 0.36, 1) both; animation-delay: calc(var(--i, 0) * 66ms); }
        @keyframes edIn { from { opacity: 0; transform: translateY(12px); } to { opacity: 1; transform: none; } }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx';

        fx.innerHTML = '<i class="vig"></i><i class="rule"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // тонкая линия-акцент под курсором текущей карточки
        const rule = fx.querySelector('.rule');
        const move = (e) => {
          const card = e.target.closest && e.target.closest('.fld-card');
          if (!card) { rule.style.opacity = '0'; return; }
          const r = card.getBoundingClientRect();
          const g = gui.getBoundingClientRect();
          const k = gui.__k || 1;
          rule.style.opacity = '.9';
          rule.style.top = (((r.bottom - g.top) / k) - 1) + 'px';
          rule.style.left = (((r.left - g.left) / k) + 14) + 'px';
          rule.style.right = 'auto';
          rule.style.width = Math.max(0, ((r.width / k) - 28)) + 'px';
        };
        gui.addEventListener('pointermove', move);
        return () => gui.removeEventListener('pointermove', move);
      },
    },

    // ================================================================= 06 · Неон
    {
      id: 'neon', name: 'Неон', dot: '#39FFB0',
      about: 'Ночной неон: почти чёрная база, контуры и включённое светятся акцентом, фон притемнён. Заголовки — Unbounded 300, широкие. Всегда тёмный.',
      forceDark: true,
      head: [FONT.wide, 13, 300, '.015em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .ray { position: absolute; left: 50%; top: 52%; width: 120%; height: 120%; margin: -60% 0 0 -60%; background: conic-gradient(from 0deg, transparent 0 70%, color-mix(in srgb, var(--accent) 16%, transparent) 80%, transparent 90%, color-mix(in srgb, var(--accent-2) 14%, transparent) 96%, transparent 100%); filter: blur(40px); animation: orgSpin 44s linear infinite; opacity: .8; }
        .fx .dark { position: absolute; inset: 0; background: radial-gradient(90% 80% at 50% 50%, transparent 40%, #05060a 100%); }
        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          border-radius: 10px; background: color-mix(in srgb, var(--panel) 92%, #000);
          border-color: color-mix(in srgb, var(--accent) 26%, transparent);
          box-shadow: 0 0 0 1px color-mix(in srgb, var(--accent) 10%, transparent), 0 26px 70px -30px color-mix(in srgb, var(--accent) 40%, transparent);
        }
        .fld-tabs { background: var(--well); border-bottom: 1px solid color-mix(in srgb, var(--accent) 18%, transparent); }
        .fld-tab { font-weight: 300; letter-spacing: .04em; }
        .fld-tab.on { color: var(--accent); background: transparent; text-shadow: 0 0 14px color-mix(in srgb, var(--accent) 70%, transparent); box-shadow: inset 0 -2px 0 var(--accent), 0 8px 24px -10px var(--accent); }
        .fld-tab.on .fld-tab-ic { color: var(--accent); filter: drop-shadow(0 0 6px var(--accent)); }
        .fld-card { background: color-mix(in srgb, var(--panel-2) 80%, transparent); border: 1px solid color-mix(in srgb, var(--text) 8%, transparent); border-radius: 10px; transition: transform .28s cubic-bezier(0.22, 1, 0.36, 1), border-color .22s, box-shadow .3s; }
        .fld-card:hover { border-color: color-mix(in srgb, var(--accent) 45%, transparent); box-shadow: 0 0 22px -6px color-mix(in srgb, var(--accent) 45%, transparent); transform: translateY(-1px); }
        .fld-card.is-on { background: color-mix(in srgb, var(--accent) 8%, var(--panel-2)); border-color: color-mix(in srgb, var(--accent) 60%, transparent); box-shadow: 0 0 26px -8px var(--accent), inset 0 0 22px -14px var(--accent); }
        .fld-card.is-on .fld-card-name { color: var(--accent); text-shadow: 0 0 12px color-mix(in srgb, var(--accent) 55%, transparent); }
        .fld-card::before { display: none; }
        .sw.on { box-shadow: 0 0 14px -2px var(--accent); }
        .mt-row { border-radius: 8px; }
        .mt-fill { background: linear-gradient(90deg, color-mix(in srgb, var(--accent) 26%, transparent), color-mix(in srgb, var(--accent) 8%, transparent)); }
        .mt-row[data-type="bool"].on .mt-fill { background: color-mix(in srgb, var(--accent) 16%, transparent); }
        .scene { filter: brightness(.4) saturate(1.2); }
        .fld-mark { box-shadow: 0 0 12px var(--accent); }
        .fld-card { animation: neonIn .38s ease-out both; animation-delay: calc(var(--i, 0) * 76ms); }
        @keyframes neonIn { from { opacity: 0; transform: scale(.955); filter: saturate(.4); } to { opacity: 1; transform: none; filter: none; } }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx';
        fx.innerHTML = '<i class="ray"></i><i class="dark"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // при включении по карточке пробегает свечение
        const grid = gui.querySelector('.fld-grid');
        if (grid) {
          grid.addEventListener('click', (e) => {
            const sw = e.target.closest && e.target.closest('.sw');
            if (!sw) return;
            const card = sw.closest('.fld-card');
            if (!card || !card.animate) return;
            setTimeout(() => {
              card.animate([
                { boxShadow: '0 0 0 0 color-mix(in srgb, var(--accent) 0%, transparent)' },
                { boxShadow: '0 0 0 6px color-mix(in srgb, var(--accent) 16%, transparent), 0 0 46px -4px var(--accent)' },
                { boxShadow: '0 0 26px -8px var(--accent)' },
              ], { duration: 640, easing: 'cubic-bezier(0.22, 1, 0.36, 1)' });
            }, 10);
          });
        }
        return null;
      },
    },

    // ================================================================= 07 · Дрейф (фоновые волны)
    {
      id: 'drift', name: 'Дрейф', dot: '#6C8CFF',
      about: 'Дрейф: по сцене постоянно бегут мягкие волны — три ленты разной ширины, чуть повёрнутые и размытые, они живут своей жизнью. Окно почти матовое, категории — текстовые с полосой-волной под активной. Заголовки — Tenor Sans.',
      head: [FONT.uncial, 15, 400, '.02em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .band { position: absolute; left: -40%; right: -40%; height: 34%; border-radius: 50%; filter: blur(46px); opacity: .85; will-change: transform; }
        .fx .band.b1 { top: 8%; background: linear-gradient(90deg, transparent, color-mix(in srgb, var(--accent) 88%, transparent), transparent); animation: driftBand1 18s ease-in-out infinite; }
        .fx .band.b2 { top: 42%; background: linear-gradient(90deg, transparent, color-mix(in srgb, var(--accent-2) 84%, transparent), transparent); animation: driftBand2 24s ease-in-out infinite; }
        .fx .band.b3 { top: 72%; background: linear-gradient(90deg, transparent, color-mix(in srgb, var(--text) 46%, transparent), transparent); animation: driftBand3 21s ease-in-out infinite; }
        @keyframes driftBand1 { 0%, 100% { transform: translate3d(-8%, 0, 0) rotate(-6deg) scaleY(1); } 50% { transform: translate3d(8%, 6%, 0) rotate(4deg) scaleY(1.25); } }
        @keyframes driftBand2 { 0%, 100% { transform: translate3d(8%, 0, 0) rotate(5deg) scaleY(1.1); } 50% { transform: translate3d(-8%, -4%, 0) rotate(-4deg) scaleY(.9); } }
        @keyframes driftBand3 { 0%, 100% { transform: translate3d(-4%, 2%, 0) rotate(2deg); } 50% { transform: translate3d(6%, -4%, 0) rotate(-3deg); } }
        .fx .fade { position: absolute; inset: 0; background: radial-gradient(110% 90% at 50% 45%, transparent 38%, color-mix(in srgb, var(--bg) 82%, transparent) 100%); }
        .lab-screen.light .fx .band { opacity: .38; filter: blur(52px); }
        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          background: color-mix(in srgb, var(--panel) 80%, transparent);
          -webkit-backdrop-filter: blur(18px); backdrop-filter: blur(18px);
          border-radius: 18px; border-color: color-mix(in srgb, var(--text) 14%, transparent);
          box-shadow: 0 36px 80px -38px var(--shadow), inset 0 1px 0 color-mix(in srgb, var(--text) 20%, transparent);
        }
        .fld-tabs { background: transparent; border-bottom: 1px solid var(--line); padding: 12px 14px 0; gap: 2px; }
        .fld-tab { height: 32px; padding: 0 12px; border-radius: 8px; top: 0; letter-spacing: .03em; position: relative; }
        .fld-tab-ic { display: none; }
        .fld-tab.on { height: 32px; background: transparent; color: var(--text); }
        .fld-tab.on::after {
          content: ""; position: absolute; left: 8px; right: 8px; bottom: 2px; height: 2px; border-radius: 2px;
          background: linear-gradient(90deg, transparent, var(--accent), var(--accent-2), transparent);
          background-size: 200% 100%; animation: tabWave 3.4s linear infinite;
        }
        @keyframes tabWave { to { background-position: 200% 0; } }
        .fld-card { background: color-mix(in srgb, var(--text) 7%, transparent); border-radius: 16px; border: 1px solid transparent; overflow: hidden; transition: transform .34s cubic-bezier(0.22, 1, 0.36, 1), background .25s, border-color .25s; }
        .fld-card:hover { transform: translateY(-3px); background: color-mix(in srgb, var(--text) 11%, transparent); border-color: var(--line); }
        .fld-card.is-on { background: color-mix(in srgb, var(--accent) 13%, transparent); border-color: color-mix(in srgb, var(--accent) 42%, transparent); }
        .fld-card.is-on::after {
          content: ""; position: absolute; left: -30%; right: -30%; bottom: -46%; height: 80%;
          background: radial-gradient(closest-side, color-mix(in srgb, var(--accent) 45%, transparent), transparent);
          filter: blur(16px); animation: cardWave 6s ease-in-out infinite; pointer-events: none;
        }
        @keyframes cardWave { 0%, 100% { transform: translateX(-12%) scaleY(.9); } 50% { transform: translateX(12%) scaleY(1.15); } }
        .fld-card::before { display: none; }
        .mt-row, .row, .field, .th { border-radius: 13px; background: color-mix(in srgb, var(--text) 6%, transparent); }
        .chip { border-radius: 999px; }
        .mt-fill { background: linear-gradient(90deg, color-mix(in srgb, var(--accent) 26%, transparent), color-mix(in srgb, var(--text) 10%, transparent)); border-radius: 13px; transition: width .34s cubic-bezier(0.22, 1, 0.36, 1); }
        .fld-pop.in { animation: driftPop .44s cubic-bezier(0.22, 1, 0.36, 1) both; }
        @keyframes driftPop { from { opacity: 0; transform: translateX(18px) scale(.97); } to { opacity: 1; transform: none; } }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx drift-fx';
        fx.innerHTML = '<i class="band b1"></i><i class="band b2"></i><i class="band b3"></i><i class="fade"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // волна идёт и по сетке: лёгкий сдвиг карточек в такт фонам
        const cards = [...gui.querySelectorAll('.fld-card')];
        cards.forEach((c, i) => { c.style.setProperty('--i', i % 12); });
        return null;
      },
    },

    // ================================================================= 08 · Терминал
    {
      id: 'crt', name: 'Терминал', dot: '#57F28A',
      about: 'Экран терминала: моно-шрифт JetBrains Mono, строки-карточки «./Имя», категории в скобках, скан-линии поверх окна. Включённое светится и мигает курсором, шкалы мгновенные. Всегда тёмный.',
      forceDark: true,
      head: [FONT.mono, 12.5, 400, '0'],
      css: `
        .fld { font-family: ${FONT.mono}; }
        .fx .scan { position: absolute; inset: 0; background: repeating-linear-gradient(180deg, rgba(0, 0, 0, 0) 0 2px, rgba(0, 0, 0, .26) 2px 3px); opacity: .5; mix-blend-mode: multiply; }
        .fx .sweep { position: absolute; left: 0; right: 0; top: 0; height: 140px; background: linear-gradient(180deg, transparent, color-mix(in srgb, var(--accent) 14%, transparent), transparent); animation: crtSweep 6.4s linear infinite; }
        @keyframes crtSweep { from { transform: translateY(-160px); } to { transform: translateY(560px); } }
        .fx .flick { position: absolute; inset: 0; background: color-mix(in srgb, var(--accent) 4%, transparent); animation: crtFlick 2.6s steps(2, jump-none) infinite; }
        @keyframes crtFlick { 0%, 100% { opacity: .3; } 50% { opacity: .7; } }
        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          border-radius: 4px; border-color: var(--line-strong);
          box-shadow: inset 0 0 90px -40px var(--accent), 0 24px 60px -30px #000;
        }
        .fld-brand { letter-spacing: .1em; text-transform: lowercase; }
        .fld-brand::before { content: "> "; color: var(--accent); }
        .fld-mark { display: none; }
        .fld-tabs { background: transparent; gap: 0; padding: 6px 10px 0; border-bottom: 1px solid var(--line); }
        .fld-tab { border-radius: 0; padding: 0 8px; top: 0; height: 28px; font-family: inherit; font-weight: 400; }
        .fld-tab::before { content: "["; opacity: .45; }
        .fld-tab::after { content: "]"; opacity: .45; }
        .fld-tab.on { height: 28px; background: var(--accent); color: var(--well); }
        .fld-tab.on::before, .fld-tab.on::after { opacity: 0; }
        .fld-tab-ic { display: none; }
        .fld-card { border-radius: 2px; background: transparent; border: 1px solid var(--line); box-shadow: none; }
        .fld-card:hover { border-color: var(--line-strong); }
        .fld-card.is-on { background: color-mix(in srgb, var(--accent) 10%, transparent); border-color: var(--accent); }
        .fld-card-name { font-family: inherit; font-weight: 400; letter-spacing: 0; }
        .fld-card-name::before { content: "./"; opacity: .4; }
        .fld-card-desc { -webkit-line-clamp: 2; font-size: 10.5px; }
        .fld-card.is-on .fld-card-name::after { content: "▍"; color: var(--accent); animation: crtCaret 1s steps(2, jump-none) infinite; }
        @keyframes crtCaret { 50% { opacity: 0; } }
        .fld-card::before { display: none; }
        .sw { border-radius: 2px; background: transparent; box-shadow: inset 0 0 0 1px var(--accent); }
        .sw i { border-radius: 1px; background: var(--accent); }
        .sw.on { background: color-mix(in srgb, var(--accent) 22%, transparent); }
        .mt-row, .row, .field, .th, .btn, .chip { border-radius: 2px; font-family: inherit; }
        .mt-name::before { content: "> "; opacity: .5; }
        .mt-fill { background: color-mix(in srgb, var(--accent) 22%, transparent); transition: width .06s linear; }
        .fld-pop-head { border-bottom-style: dashed; }
        .scene { filter: grayscale(1) brightness(.45) contrast(1.2); }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx crt-fx';
        fx.innerHTML = '<i class="flick"></i><i class="sweep"></i><i class="scan"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // печать строки: новая карточка проявляется строчками
        const grid = gui.querySelector('.fld-grid');
        if (grid) {
          const mo = new MutationObserver(() => {
            gui.querySelectorAll('.fld-card').forEach((c, i) => {
              if (c.__typed) return;
              c.__typed = 1;
              if (c.animate) c.animate([
                { clipPath: 'inset(0 0 100% 0)', opacity: 0 },
                { clipPath: 'inset(0 0 0% 0)', opacity: 1 },
              ], { duration: 260, delay: (i % 12) * 26, easing: 'steps(6, end)', fill: 'backwards' });
            });
          });
          mo.observe(grid, { childList: true, subtree: true });
          return () => mo.disconnect();
        }
        return null;
      },
    },

    // ================================================================= 09 · Контур
    {
      id: 'outline', name: 'Контур', dot: '#E8E8E2',
      about: 'Только контуры: окно прозрачное, фон просвечивает сквозь размытие, всё обведено 1 px, углы прямые, шкалы — штриховка. Заголовки — Raleway 300 в разрядку, включённая карточка обведена акцентом и мягко пульсирует.',
      head: [FONT.thin, 14, 300, '.08em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .grid { position: absolute; inset: 0; background-image: linear-gradient(color-mix(in srgb, var(--text) 7%, transparent) 1px, transparent 1px), linear-gradient(90deg, color-mix(in srgb, var(--text) 7%, transparent) 1px, transparent 1px); background-size: 60px 60px; mask-image: radial-gradient(90% 80% at 50% 50%, #000 30%, transparent 100%); }
        .fx .breath { position: absolute; inset: 0; background: radial-gradient(70% 60% at 50% 50%, transparent 40%, color-mix(in srgb, var(--accent) 12%, transparent) 100%); animation: outlineBreath 8s ease-in-out infinite; }
        @keyframes outlineBreath { 0%, 100% { opacity: .4; } 50% { opacity: 1; } }
        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          background: color-mix(in srgb, var(--panel) 46%, transparent); border: 1px solid var(--text); border-radius: 0;
          -webkit-backdrop-filter: blur(4px); backdrop-filter: blur(4px); box-shadow: none;
        }
        .fld-tabs { background: transparent; border-top: 1px solid var(--text); border-bottom: 1px solid var(--line-strong); padding: 6px 0 0; gap: 0; }
        .fld-tab { border-radius: 0; top: 0; height: 30px; padding: 0 14px; font-weight: 400; letter-spacing: .05em; }
        .fld-tab.on { height: 30px; background: var(--text); color: var(--bg); }
        .fld-tab.on .fld-tab-ic { color: var(--bg); }
        .fld-tab-ic { opacity: .6; }
        .fld-card { background: transparent; border: 1px solid var(--line-strong); border-radius: 0; }
        .fld-card:hover { border-color: var(--text); background: color-mix(in srgb, var(--text) 5%, transparent); }
        .fld-card.is-on { background: transparent; border-color: var(--accent); }
        .fld-card.is-open { border-color: var(--accent); box-shadow: 0 0 0 1px var(--text); animation: outlineBlink .9s steps(2, jump-none) infinite alternate; }
        @keyframes outlineBlink { from { box-shadow: 0 0 0 1px var(--text); } to { box-shadow: 0 0 0 2px var(--accent); } }
        .fld-card::before { display: none; }
        .fld-card.is-on .fld-card-name { color: var(--accent); }
        .sw { background: transparent; box-shadow: inset 0 0 0 1px var(--text); border-radius: 3px; }
        .sw i { border-radius: 1px; background: var(--text); }
        .sw.on { background: var(--accent); box-shadow: none; }
        .sw.on i { background: var(--bg); }
        .mt-row, .row, .field, .th, .btn, .chip { border-radius: 0; background: transparent; box-shadow: inset 0 0 0 1px var(--line-strong); }
        .mt-row:hover { box-shadow: inset 0 0 0 1px var(--text); background: transparent; }
        .mt-fill { background: repeating-linear-gradient(45deg, color-mix(in srgb, var(--text) 22%, transparent) 0 3px, transparent 3px 6px); transition: none; }
        .mt-row[data-type="bool"].on .mt-fill { background: repeating-linear-gradient(45deg, color-mix(in srgb, var(--accent) 40%, transparent) 0 3px, transparent 3px 6px); }
        .scene { filter: grayscale(1) brightness(.55); }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx';
        fx.innerHTML = '<i class="grid"></i><i class="breath"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // штрих-волна по шкалам: при движении ползунка по строке пробегает светлый штрих
        const grid = gui.querySelector('.fld-grid');
        if (grid) {
          grid.addEventListener('pointermove', (e) => {
            const row = e.target.closest && e.target.closest('.mt-row');
            if (!row) return;
            row.style.setProperty('--k', (e.clientX - row.getBoundingClientRect().left) + 'px');
          });
        }
        return null;
      },
    },

    // ================================================================= 10 · Материя
    {
      id: 'soft', name: 'Материя', dot: '#F2A08C',
      about: 'Мягкие формы: радиусы 16–26 px, пружинные тумблеры, панель въезжает с овершутом, карточки всплывают каскадом. Заголовки — Raleway 400, без засечек, мягкие. Ноль острых углов.',
      head: [FONT.thin, 14.5, 400, '.04em'],
      css: `
        .fld { font-family: ${FONT.ui}; }
        .fx .blob { position: absolute; border-radius: 50%; filter: blur(64px); opacity: .55; }
        .fx .blob.a { left: -12%; top: -18%; width: 62%; height: 110%; background: radial-gradient(closest-side, color-mix(in srgb, var(--accent) 46%, transparent), transparent 70%); animation: drift1 30s ease-in-out infinite; }
        .fx .blob.b { right: -14%; bottom: -22%; width: 60%; height: 100%; background: radial-gradient(closest-side, color-mix(in srgb, var(--accent-2) 42%, transparent), transparent 70%); animation: drift2 36s ease-in-out infinite; }
        .lab-screen.light .fx .blob { opacity: .34; }
        .fld-win, .fld-pop, .gui-modal, .gui-menu {
          border-radius: 26px; border-color: transparent;
          background: color-mix(in srgb, var(--panel) 93%, #000);
          box-shadow: 0 46px 96px -42px var(--shadow), 0 0 90px -34px color-mix(in srgb, var(--accent) 26%, transparent), inset 0 1px 0 color-mix(in srgb, var(--text) 12%, transparent);
          transition: left .34s cubic-bezier(0.34, 1.4, 0.64, 1), transform .34s cubic-bezier(0.34, 1.4, 0.64, 1), box-shadow .3s;
        }
        .fld-tabs { background: transparent; border-bottom: 1px solid var(--line); padding: 10px 14px 0; gap: 6px; }
        .fld-tab { height: 32px; padding: 0 14px; border-radius: 14px; top: 0; font-weight: 400; letter-spacing: .03em; }
        .fld-tab.on { height: 32px; background: color-mix(in srgb, var(--text) 10%, transparent); }
        .fld-card { border-radius: 20px; background: var(--panel-2); border: 1px solid transparent; box-shadow: 0 3px 0 color-mix(in srgb, var(--text) 5%, transparent), 0 14px 26px -22px var(--shadow); }
        .fld-card:hover { transform: translateY(-2px) scale(1.01); box-shadow: 0 16px 34px -24px var(--shadow); }
        .fld-card.is-on { background: color-mix(in srgb, var(--accent) 12%, var(--panel-2)); }
        .fld-card.is-open { border-color: var(--line-strong); }
        .fld-card::before { display: none; }
        .field, .mt-row, .row, .th, .btn { border-radius: 16px; }
        .chip { border-radius: 999px; }
        .sw { border-radius: 999px; }
        .sw i { transition: transform .3s cubic-bezier(0.34, 1.56, 0.64, 1); }
        .mt-fill { border-radius: 16px; background: color-mix(in srgb, var(--text) 12%, transparent); transition: width .28s cubic-bezier(0.34, 1.4, 0.64, 1); }
        .fld-pop.in { animation: popSoft .46s cubic-bezier(0.34, 1.25, 0.64, 1) both; }
        @keyframes popSoft { from { opacity: 0; transform: translateX(24px) scale(.93); } to { opacity: 1; transform: none; } }
        .fld-card { animation: softIn .5s cubic-bezier(0.34, 1.4, 0.64, 1) both; animation-delay: calc(var(--i, 0) * 76ms); }
        @keyframes softIn { from { opacity: 0; transform: translateY(20px) scale(.9); } to { opacity: 1; transform: none; } }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx';
        fx.innerHTML = '<i class="blob a"></i><i class="blob b"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        const grid = gui.querySelector('.fld-grid');
        if (grid) {
          grid.addEventListener('pointerdown', (e) => {
            const card = e.target.closest && e.target.closest('.fld-card');
            if (!card || !card.animate) return;
            card.animate([
              { transform: 'scale(1)' }, { transform: 'scale(.975)' }, { transform: 'scale(1.012)' }, { transform: 'scale(1)' },
            ], { duration: 460, easing: 'cubic-bezier(0.34, 1.4, 0.64, 1)' });
          });
        }
        return null;
      },
    },

    // ================================================================= 11 · Глубина
    {
      id: 'depth', name: 'Глубина', dot: '#8FB6FF',
      about: 'Пространство: экран — сцена в перспективе, окно развёрнуто на 6°, активный язычок выступает вперёд, карточки при наведении вылетают на 26 px к зрителю, панель настроек — отдельный слой впереди. Заголовки — Unbounded 200.',
      head: [FONT.wide, 13, 200, '.01em'],
      css: `
        .fld { font-family: ${FONT.ui}; perspective: 1200px; perspective-origin: 55% 42%; }
        .fx .stars { position: absolute; inset: -10%; background-image: radial-gradient(1px 1px at 12% 18%, color-mix(in srgb, var(--text) 70%, transparent) 50%, transparent 51%), radial-gradient(1px 1px at 42% 62%, color-mix(in srgb, var(--text) 50%, transparent) 50%, transparent 51%), radial-gradient(1px 1px at 68% 28%, color-mix(in srgb, var(--text) 60%, transparent) 50%, transparent 51%), radial-gradient(1px 1px at 84% 72%, color-mix(in srgb, var(--text) 46%, transparent) 50%, transparent 51%), radial-gradient(1px 1px at 22% 84%, color-mix(in srgb, var(--text) 44%, transparent) 50%, transparent 51%); background-size: 340px 300px; animation: starFloat 40s linear infinite; opacity: .8; }
        @keyframes starFloat { to { transform: translate3d(-34px, 30px, 0); } }
        .fx .haze { position: absolute; inset: 0; background: radial-gradient(80% 70% at 50% 50%, transparent 40%, color-mix(in srgb, var(--bg) 86%, transparent) 100%); }
        .fld-win {
          border-radius: 14px; border-color: var(--line-strong);
          transform: translateZ(-34px) rotateY(-6deg) rotateX(2deg);
          transform-style: preserve-3d; transform-origin: 70% 50%;
          box-shadow: 28px 34px 60px -34px var(--shadow), 0 0 0 1px var(--line);
          transition: transform .4s cubic-bezier(0.22, 1, 0.36, 1), left .3s cubic-bezier(0.22, 1, 0.36, 1), box-shadow .3s;
        }
        .fld-win:hover { transform: translateZ(-16px) rotateY(-3deg) rotateX(1deg); }
        .fld[data-pop="right"] .fld-win { transform: translateZ(-34px) rotateY(6deg) rotateX(2deg); transform-origin: 30% 50%; }
        .fld[data-pop="right"] .fld-win:hover { transform: translateZ(-16px) rotateY(3deg) rotateX(1deg); }
        .fld-pop {
          border-radius: 14px; transform: translateZ(34px) translateX(26px) rotateY(8deg); transform-origin: 0 50%; opacity: 0;
          box-shadow: 0 44px 76px -32px var(--shadow);
        }
        .fld-pop[data-side="left"] { transform: translateZ(34px) translateX(-26px) rotateY(-8deg); transform-origin: 100% 50%; }
        .fld-pop.in { opacity: 1; transform: translateZ(34px); }
        .fld-tabs { background: var(--well); }
        .fld-tab { transform: translateZ(0); transition: transform .22s cubic-bezier(0.22, 1, 0.36, 1), background .16s, color .16s, height .18s, top .18s; letter-spacing: .04em; }
        .fld-tab.on { transform: translateZ(18px); }
        .fld-card { transform: translateZ(0); transition: transform .3s cubic-bezier(0.22, 1, 0.36, 1), border-color .2s, box-shadow .3s; }
        .fld-card:hover { transform: translateZ(26px); border-color: var(--line-strong); box-shadow: 0 22px 30px -26px var(--shadow); }
        .fld-card.is-on { transform: translateZ(12px); }
        .fld-card.is-on:hover { transform: translateZ(32px); }
        .fld-card::before { display: none; }
        .mt-fill { transition: width .12s linear; }
        .scene { filter: brightness(.55) saturate(1.1); }
        .fld-card { animation: depthIn .46s cubic-bezier(0.22, 1, 0.36, 1) both; animation-delay: calc(var(--i, 0) * 70ms); }
        @keyframes depthIn { from { opacity: 0; transform: translateZ(-46px) translateY(8px); } to { opacity: 1; transform: translateZ(0); } }
        .fld-card.is-on { animation-name: depthInOn; }
        @keyframes depthInOn { from { opacity: 0; transform: translateZ(-46px); } to { opacity: 1; transform: translateZ(12px); } }
      `,
      dynamic(screen, host) {
        const gui = host.gui;
        const doc = gui.ownerDocument;
        const fx = doc.createElement('div');
        fx.className = 'fx';
        fx.innerHTML = '<i class="stars"></i><i class="haze"></i>';
        gui.insertBefore(fx, gui.querySelector('.fld'));
        // параллакс: окно слегка доворачивается за курсором
        const fld = gui.querySelector('.fld');
        let raf = 0, tx = 0, ty = 0, cx = 0, cy = 0;
        const onMove = (e) => {
          const r = gui.getBoundingClientRect();
          tx = ((e.clientX - r.left) / r.width - 0.5) * 2;
          ty = ((e.clientY - r.top) / r.height - 0.5) * 2;
        };
        const tick = () => {
          cx += (tx - cx) * 0.08; cy += (ty - cy) * 0.08;
          gui.style.setProperty('--px', cx.toFixed(3));
          gui.style.setProperty('--py', cy.toFixed(3));
          raf = requestAnimationFrame(tick);
        };
        gui.addEventListener('pointermove', onMove);
        raf = requestAnimationFrame(tick);
        return () => { cancelAnimationFrame(raf); gui.removeEventListener('pointermove', onMove); };
      },
    },
  ];

  // ---------------------------------------------------------------- изоляция css по дизайну
  // Каждый блок стилей получает префикс .lab-screen[data-skin="id"], включая все селекторы в списке.
  function scope(id, css) {
    const pre = '.lab-screen[data-skin="' + id + '"] ';
    let out = '', i = 0;
    while (i < css.length) {
      while (i < css.length && /\s/.test(css[i])) i++;
      // ключевые кадры — глобальные имена, не трогаем внутренности
      if (css.startsWith('@keyframes', i)) {
        const open = css.indexOf('{', i);
        let depth = 0, j = open;
        for (; j < css.length; j++) { if (css[j] === '{') depth++; else if (css[j] === '}') { depth--; if (!depth) break; } }
        out += css.slice(i, j + 1);
        i = j + 1;
        continue;
      }
      const open = css.indexOf('{', i);
      if (open < 0) break;
      let depth = 0, j = open;
      for (; j < css.length; j++) { if (css[j] === '{') depth++; else if (css[j] === '}') { depth--; if (!depth) break; } }
      const sel = css.slice(i, open).trim();
      const body = css.slice(open, j + 1);
      if (sel.startsWith('@')) {
        out += sel + body;
      } else {
        const prefixed = sel.split(',').map(x => pre + x.trim()).join(',\n') + ' ';
        out += prefixed + body + '\n';
      }
      i = j + 1;
    }
    return out;
  }

  function headCss(id, head) {
    const [font, size, weight, spacing] = head;
    return scope(id, `
      .fld-card-name, .fld-brand, .fld-pop-name, .gui-modal-head b { font-family: ${font}; font-weight: ${weight}; letter-spacing: ${spacing}; }
      .fld-card-name { font-size: ${size}px; line-height: 1.12; }
      .fld-brand { font-size: 13.5px; }
      .fld-pop-name { font-size: 16px; }
      .gui-modal-head b { font-size: 16px; }
    `);
  }

  // ---------------------------------------------------------------- палитры
  const PAL = {
    mist: (t) => t.dark ? {
      '--bg': '#0e1116', '--panel': 'rgba(24,29,38,0.66)', '--panel-2': 'rgba(255,255,255,0.07)', '--well': 'rgba(0,0,0,0.2)',
      '--text': '#eef1f6', '--dim': 'rgba(232,238,246,0.68)', '--faint': 'rgba(232,238,246,0.42)',
      '--line': 'rgba(255,255,255,0.10)', '--line-strong': 'rgba(255,255,255,0.22)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#0b0e13', '--shadow': 'rgba(0,0,0,0.8)',
    } : {
      '--bg': '#eef1f4', '--panel': 'rgba(255,255,255,0.66)', '--panel-2': 'rgba(20,26,36,0.06)', '--well': 'rgba(20,26,36,0.05)',
      '--text': '#161b22', '--dim': '#4f5660', '--faint': '#858c96',
      '--line': 'rgba(20,26,36,0.10)', '--line-strong': 'rgba(20,26,36,0.24)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#ffffff', '--shadow': 'rgba(30,40,60,0.22)',
    },
    glow: (t) => t.dark ? {
      '--bg': '#06070a', '--panel': '#0d0f14', '--panel-2': '#141720', '--well': '#050608',
      '--text': '#f2f4f9', '--dim': '#9aa2b3', '--faint': '#5e6576',
      '--line': 'rgba(240,244,250,0.09)', '--line-strong': 'rgba(240,244,250,0.2)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#08090c', '--shadow': 'rgba(0,0,0,0.9)',
    } : null,
    editorial: (t) => t.dark ? {
      '--bg': '#0e0e0f', '--panel': '#151516', '--panel-2': '#1b1b1d', '--well': '#0a0a0b',
      '--text': '#f2f0ea', '--dim': '#a9a6a0', '--faint': '#706d68',
      '--line': 'rgba(242,240,234,0.10)', '--line-strong': 'rgba(242,240,234,0.28)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#0e0e0f', '--shadow': 'rgba(0,0,0,0.6)',
    } : {
      '--bg': '#f4f1ea', '--panel': '#fbf9f4', '--panel-2': '#efebe2', '--well': '#e6e2d7',
      '--text': '#191817', '--dim': '#5b5852', '--faint': '#8a867e',
      '--line': 'rgba(25,24,23,0.12)', '--line-strong': 'rgba(25,24,23,0.30)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#ffffff', '--shadow': 'rgba(40,30,20,0.25)',
    },
    neon: (t) => ({
      '--bg': '#050609', '--panel': '#0b0d12', '--panel-2': '#11141c', '--well': '#040507',
      '--text': '#eef2fa', '--dim': '#9aa3b5', '--faint': '#5d6577',
      '--line': 'rgba(237,242,250,0.09)', '--line-strong': 'rgba(237,242,250,0.20)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#06070a', '--shadow': 'rgba(0,0,0,0.85)',
    }),
    drift: (t) => t.dark ? {
      '--bg': '#0a0d14', '--panel': 'rgba(21,25,36,0.80)', '--panel-2': 'rgba(255,255,255,0.07)', '--well': 'rgba(0,0,0,0.2)',
      '--text': '#eef0f7', '--dim': 'rgba(232,236,248,0.68)', '--faint': 'rgba(232,236,248,0.42)',
      '--line': 'rgba(255,255,255,0.10)', '--line-strong': 'rgba(255,255,255,0.22)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#0a0d14', '--shadow': 'rgba(0,0,0,0.8)',
    } : {
      '--bg': '#eff1f6', '--panel': 'rgba(255,255,255,0.80)', '--panel-2': 'rgba(16,20,32,0.06)', '--well': 'rgba(16,20,32,0.05)',
      '--text': '#141824', '--dim': '#4e5566', '--faint': '#858b9a',
      '--line': 'rgba(16,20,32,0.10)', '--line-strong': 'rgba(16,20,32,0.24)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#ffffff', '--shadow': 'rgba(30,34,50,0.22)',
    },
    crt: () => ({
      '--bg': '#070b07', '--panel': '#0a100a', '--panel-2': '#0e160e', '--well': '#040704',
      '--text': '#c9f5cd', '--dim': '#84c28c', '--faint': '#4f7f56',
      '--line': 'rgba(120,240,140,0.10)', '--line-strong': 'rgba(120,240,140,0.28)',
      '--accent': '#57f28a', '--accent-2': '#a8f24a', '--on-accent': '#041007', '--shadow': 'rgba(0,0,0,0.9)',
    }),
    outline: (t) => t.dark ? {
      '--bg': '#0b0b0c', '--panel': 'rgba(11,11,12,0.46)', '--panel-2': 'rgba(255,255,255,0.04)', '--well': 'rgba(0,0,0,0.22)',
      '--text': '#f4f4f2', '--dim': '#a9a9a4', '--faint': '#6e6e69',
      '--line': 'rgba(244,244,242,0.16)', '--line-strong': 'rgba(244,244,242,0.44)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#0b0b0c', '--shadow': 'rgba(0,0,0,0.5)',
    } : {
      '--bg': '#f6f5f1', '--panel': 'rgba(255,255,255,0.46)', '--panel-2': 'rgba(20,20,20,0.04)', '--well': 'rgba(20,20,20,0.05)',
      '--text': '#141414', '--dim': '#55554f', '--faint': '#86867f',
      '--line': 'rgba(20,20,20,0.16)', '--line-strong': 'rgba(20,20,20,0.46)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#ffffff', '--shadow': 'rgba(20,20,20,0.18)',
    },
    soft: (t) => t.dark ? {
      '--bg': '#121218', '--panel': '#1b1b22', '--panel-2': '#25252e', '--well': '#0f0f13',
      '--text': t.text, '--dim': '#a7a7b2', '--faint': '#6a6a76',
      '--line': 'rgba(237,237,237,0.08)', '--line-strong': 'rgba(237,237,237,0.18)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#101014', '--shadow': 'rgba(0,0,0,0.75)',
    } : {
      '--bg': '#f2f1ec', '--panel': '#fbfaf7', '--panel-2': '#eeece6', '--well': '#e7e5de',
      '--text': t.text, '--dim': '#5f5c56', '--faint': '#8d8a83',
      '--line': 'rgba(30,28,24,0.09)', '--line-strong': 'rgba(30,28,24,0.20)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#ffffff', '--shadow': 'rgba(40,36,28,0.28)',
    },
    depth: (t) => t.dark ? {
      '--bg': '#0c0d10', '--panel': '#15161b', '--panel-2': '#1d1f26', '--well': '#08090b',
      '--text': t.text, '--dim': '#9fa3ae', '--faint': '#666a75',
      '--line': 'rgba(237,237,237,0.09)', '--line-strong': 'rgba(237,237,237,0.20)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#0b0c10', '--shadow': 'rgba(0,0,0,0.8)',
    } : {
      '--bg': '#f1f2f5', '--panel': '#fbfbfd', '--panel-2': '#ecedf2', '--well': '#e4e6ec',
      '--text': t.text, '--dim': '#5a5d66', '--faint': '#8a8d96',
      '--line': 'rgba(20,22,30,0.10)', '--line-strong': 'rgba(20,22,30,0.22)',
      '--accent': t.a1, '--accent-2': t.a2, '--on-accent': '#ffffff', '--shadow': 'rgba(30,34,50,0.30)',
    },
  };

  SKINS.forEach((s) => {
    if (PAL[s.id]) s.palette = PAL[s.id];
    if (s.css) {
      s._css = headCss(s.id, s.head || [FONT.ui, 13, 500, '0']) + scope(s.id, s.css);
    }
  });

  window.SKINS = SKINS;
})();
