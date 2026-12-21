// Shared helpers: progress storage, theme, header, markdown.
(function () {
  const K = "ja.";
  const get = (k, d) => { try { const v = localStorage.getItem(K + k); return v == null ? d : JSON.parse(v); } catch (e) { return d; } };
  const set = (k, v) => { try { localStorage.setItem(K + k, JSON.stringify(v)); } catch (e) {} };

  const Store = {
    status: () => get("status", {}),
    setStatus(id, s) {
      const st = Store.status();
      if (st[id] === "solved" && s !== "solved") return; // never downgrade
      st[id] = s; set("status", st);
    },
    code: (id) => get("code." + id, null),
    setCode: (id, c) => set("code." + id, c),
    subs: (id) => get("subs." + id, []),
    addSub(id, sub) {
      const s = Store.subs(id); s.unshift(sub); set("subs." + id, s.slice(0, 30));
      if (sub.verdict === "Accepted") {
        const days = get("days", []); const d = new Date().toISOString().slice(0, 10);
        if (!days.includes(d)) { days.push(d); set("days", days); }
      }
    },
    streak() {
      const days = new Set(get("days", []));
      let n = 0; const d = new Date();
      if (!days.has(d.toISOString().slice(0, 10))) d.setDate(d.getDate() - 1); // today not done yet is fine
      while (days.has(d.toISOString().slice(0, 10))) { n++; d.setDate(d.getDate() - 1); }
      return n;
    },
    theme: () => get("theme", "dark"),
    setTheme: (t) => set("theme", t),
    export() {
      const out = {};
      for (let i = 0; i < localStorage.length; i++) { const k = localStorage.key(i); if (k.startsWith(K)) out[k] = localStorage.getItem(k); }
      return out;
    },
    import(obj) { Object.keys(obj).forEach((k) => { if (k.startsWith(K)) localStorage.setItem(k, obj[k]); }); },
  };

  function applyTheme() { document.documentElement.dataset.theme = Store.theme(); }
  applyTheme();

  function header(active) {
    const el = document.createElement("header");
    el.className = "topbar";
    el.innerHTML = `
      <a class="brand" href="index.html"><span class="logo">{J}</span><span>JAVA<b>Arena</b></span></a>
      <nav>
        <a href="index.html" class="${active === "problems" ? "on" : ""}">Problems</a>
        <a href="learn.html" class="${active === "learn" ? "on" : ""}">Learn</a>
        <a href="plan.html" class="${active === "plan" ? "on" : ""}">Study Plan</a>
        <a href="cp.html" class="${active === "cp" ? "on" : ""}">🏆 Road to tourist</a>
      </nav>
      <div class="spacer"></div>
      <span class="streak" title="Days in a row with an accepted submission">🔥 <b>${Store.streak()}</b></span>
      <button class="iconbtn" id="themeBtn" title="Toggle theme">${Store.theme() === "dark" ? "☀" : "☾"}</button>`;
    document.body.prepend(el);
    el.querySelector("#themeBtn").onclick = () => {
      Store.setTheme(Store.theme() === "dark" ? "light" : "dark"); applyTheme();
      el.querySelector("#themeBtn").textContent = Store.theme() === "dark" ? "☀" : "☾";
      document.dispatchEvent(new Event("themechange"));
    };
  }

  function md(text) {
    if (!window.marked) return "<pre>" + esc(text) + "</pre>";
    const html = marked.parse(text, { mangle: false, headerIds: false });
    return html;
  }
  function highlightIn(el) {
    if (!window.hljs) return;
    el.querySelectorAll("pre code").forEach((c) => { if (!c.className) c.className = "language-java"; hljs.highlightElement(c); });
  }
  function esc(s) { return String(s).replace(/[&<>"']/g, (c) => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[c])); }

  const diffClass = (d) => ({ Easy: "easy", Medium: "medium", Hard: "hard" }[d] || "");
  const CO = {
    1: "CO1 · Fundamentals & OOP",
    2: "CO2 · Exceptions, Threads & Files",
    3: "CO3 · Collections & Generics",
  };
  const CO_LONG = {
    1: "Develop basic Java programs utilizing fundamental programming constructs, object-oriented principles such as classes, objects, inheritance, and polymorphism",
    2: "Implement robust and efficient Java applications by applying exception handling techniques, managing concurrent execution using threads, and performing file input/output operations",
    3: "Utilize the Java Collection Framework, including Lists and Maps, along with generic programming concepts to effectively manage and manipulate data within Java applications",
  };

  const TIERS = ["Newbie", "Pupil", "Specialist", "Expert", "Candidate Master", "Master", "Grandmaster", "Legendary Grandmaster"];
  const TIER_RANGE = ["< 1200", "1200–1399", "1400–1599", "1600–1899", "1900–2099", "2100–2399", "2400–2999", "3000+"];
  const TIER_COLORS = ["#9aa3b2", "#2cbb5d", "#03a89e", "#5aa9ff", "#c25bd9", "#ff9f1a", "#ef4743", "#ef4743"];
  window.JA = { Store, header, md, highlightIn, esc, diffClass, CO, CO_LONG, TIERS, TIER_RANGE, TIER_COLORS };
})();
