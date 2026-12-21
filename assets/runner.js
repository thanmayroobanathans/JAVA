// In-browser Java judge.
// Uses CheerpJ (a JVM compiled to WebAssembly) to run javac 8 and then judge/Harness.java,
// so code is compiled and executed entirely inside your browser tab. Nothing is sent to a server.
(function () {
  const LOADER = "https://cjrtnc.leaningtech.com/5.0/loader.js";
  let ready = null;
  let busy = Promise.resolve();

  function loadScript(src) {
    return new Promise((res, rej) => {
      const s = document.createElement("script");
      s.src = src; s.onload = res; s.onerror = () => rej(new Error("Could not load " + src));
      document.head.appendChild(s);
    });
  }

  function appBase() {
    // /app/ in CheerpJ is the web server root. On GitHub Pages the site lives under /JAVA/.
    const dir = location.pathname.replace(/[^/]*$/, "");
    return "/app" + dir;
  }

  function init(onStatus) {
    if (!ready) {
      ready = (async () => {
        onStatus && onStatus("Starting the Java runtime in your browser…");
        if (!window.cheerpjInit) await loadScript(LOADER);
        await cheerpjInit({ status: "none", version: 8 });
      })().catch((e) => { ready = null; throw e; });
    }
    return ready;
  }

  function addFile(path, text) {
    const bytes = new TextEncoder().encode(text);
    if (window.cheerpOSAddStringFile) cheerpOSAddStringFile(path, bytes);
    else cheerpjAddStringFile(path, bytes);
  }

  function dec(b64) {
    if (!b64 || b64 === "-") return "";
    const bin = atob(b64);
    const bytes = new Uint8Array(bin.length);
    for (let i = 0; i < bin.length; i++) bytes[i] = bin.charCodeAt(i);
    return new TextDecoder().decode(bytes);
  }

  // Normalise like the judge: trailing spaces per line and trailing blank lines don't count.
  function norm(s) {
    return s.replace(/\r\n?/g, "\n").split("\n").map((l) => l.replace(/\s+$/, "")).join("\n").replace(/\n+$/, "");
  }

  async function judgeNow(code, inputs, opts) {
    const onStatus = opts.onStatus;
    await init(onStatus);
    const id = "r" + Date.now() + Math.floor(Math.random() * 1000);
    addFile(`/str/${id}.Main.java`, code);
    inputs.forEach((s, i) => addFile(`/str/${id}.${i}.in`, s));
    onStatus && onStatus(firstRun ? "Compiling (the first compile downloads javac, ~20 s)…" : "Compiling and running…");
    const base = appBase();
    const cp = `${base}runner/tools.jar:${base}runner/harness-v3.jar`;
    const t0 = performance.now();
    const exit = await cheerpjRunMain("Harness", cp, "web", `/str/${id}.`, `/files/jj/${id}/`, String(inputs.length), String(opts.timeout || 4000), window.JUDGE_LOG ? "log" : "-");
    firstRun = false;
    const blob = await cjFileBlob(`/files/jj/${id}/report.txt`);
    if (!blob) throw new Error("The Java runtime stopped before finishing (exit code " + exit + "). Try again, or reload the page.");
    const text = await blob.text();
    const res = { compileError: null, cases: [], wall: Math.round(performance.now() - t0) };
    for (const line of text.split("\n")) {
      const p = line.split(" ");
      if (p[0] === "COMPILE" && p[1] === "ERROR") res.compileError = dec(p[2]);
      if (p[0] === "CASE") res.cases.push({ index: +p[1], status: p[2], ms: +p[3], out: dec(p[4]), err: dec(p[5]) });
    }
    return res;
  }
  let firstRun = true;

  // Queue runs so two clicks don't overlap inside one JVM.
  function judge(code, inputs, opts = {}) {
    const p = busy.then(() => judgeNow(code, inputs, opts));
    busy = p.catch(() => {});
    return p;
  }

  window.JavaRunner = { init, judge, norm };
})();
