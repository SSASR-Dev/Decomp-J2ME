"""Run control (original) and a hybrid with the compiled method bodies of one class, tracing GameEngine draw calls to stderr."""
import sys, re, shutil, subprocess
sys.path.insert(0, 'tools')
from ssasr_tools import paths, package, headless, smoke, toolchain, devices, unify
key, cls, upto = sys.argv[1], sys.argv[2], int(sys.argv[3])
b = next(x for x in paths.list_builds() if key in x)
orig_dir = paths.WORK / 'named' / (b + '.classes'); new_dir = paths.WORK / 'built' / b
k = toolchain.find_krak2(); mm = paths.WORK / 'np' / 'mm'; mm.mkdir(parents=True, exist_ok=True)
def dis(d, c, out): subprocess.run([k, 'dis', str(d / (c + '.class')), '-o', str(out)], capture_output=True, check=True)
TRACE = {  # method name -> (descriptor, label, int arg slots)
    'um_c_292': ('(Ljavax/microedition/lcdui/Graphics;IIII)V', 'FILLRECT', [1, 2, 3, 4]),
    'um_d_306': ('(IIII)V', 'DRAWRECT', [0, 1, 2, 3]),
    'fillRectTranslucent': ('(Ljavax/microedition/lcdui/Graphics;IIII)V', 'TRANSRECT', [1, 2, 3, 4]),
    'um_a_172': ('(Ljavax/microedition/lcdui/Graphics;[IIIIIIIZZI)V', 'GE_DRAWRGB', [2, 3, 4, 5, 6, 7, 10]),
    'um_a_212': ('([IIIZ)Ljavax/microedition/lcdui/Image;', 'GE_MKIMG', [1, 2]),
    'setTranslucentFillColor': ('(I)V', 'TRANSCOLOR', [0]),
}
def instrument(text):
    out = []; lines = text.split('\n'); i = 0
    cur = None
    for ln in lines:
        out.append(ln)
        m = re.match(r"\.method .*?(\S+) : (\S+)", ln)
        if m: cur = m.group(1) if m.group(1) in TRACE and TRACE[m.group(1)][0] == m.group(2) else None
        if cur and ln.strip().startswith('.code stack'):
            out[-1] = re.sub(r"stack (\d+)", lambda mm_: "stack %d" % max(int(mm_.group(1)), 6), ln)
            lab = TRACE[cur][1]
            out.append("getstatic Field java/lang/System err Ljava/io/PrintStream;")
            out.append('ldc "%s"' % lab)
            out.append("invokevirtual Method java/io/PrintStream println (Ljava/lang/String;)V")
            if lab == 'GE_DRAWRGB':
                out.append("new java/lang/Throwable")
                out.append("dup")
                out.append("invokespecial Method java/lang/Throwable <init> ()V")
                out.append("invokevirtual Method java/lang/Throwable printStackTrace ()V")
            for s in TRACE[cur][2]:
                out.append("getstatic Field java/lang/System err Ljava/io/PrintStream;")
                out.append("iload %d" % s)
                out.append("invokevirtual Method java/io/PrintStream println (I)V")
            cur = None
    return '\n'.join(out)
cfg = {n: v for t, n, v in devices.load(unify.device_key(b))['fields']}
size = (int(cfg['screenWidth']), int(cfg['screenHeight']))
steps = []; c = 0
for st in smoke.SCRIPTS.get(b, smoke.KEYPAD):
    steps.append(st)
    if st[0] == 'shot':
        c += 1
        if c == upto: break
def stage(jar, tag):
    d = paths.WORK / 'np' / 'stg' / tag; shutil.rmtree(d, ignore_errors=True); d.mkdir(parents=True)
    shutil.copy(jar, d / 'a.jar'); return d / 'a.jar'
GFX = re.compile(r"invokevirtual Method javax/microedition/lcdui/Graphics (\w+) \(([^)]*)\)(\S+)")
WANT = {'setColor', 'fillRect', 'drawRect', 'drawLine', 'fillTriangle', 'drawArc', 'fillArc', 'drawImage', 'drawRegion', 'drawRGB'}
def redirect(text):
    def rep(m):
        if m.group(1) not in WANT: return m.group(0)
        return "invokestatic Method T %s (Ljavax/microedition/lcdui/Graphics;%s)%s" % (m.group(1), m.group(2), m.group(3))
    return GFX.sub(rep, text)
def build(tag, use_new_cls):
    h = paths.WORK / 'np' / 'hybrid' / ('tr_' + tag); shutil.rmtree(h, ignore_errors=True); shutil.copytree(orig_dir, h)
    dis(orig_dir, 'GameEngine', mm / 'ge.j')
    (mm / 'ge2.j').write_text(instrument((mm / 'ge.j').read_text()))
    r = subprocess.run([k, 'asm', str(mm / 'ge2.j'), '-o', str(h / 'GameEngine.class')], capture_output=True, text=True)
    if r.returncode: raise SystemExit(r.stderr[-500:])
    dis(new_dir if use_new_cls else orig_dir, cls, mm / 'cls.j')
    (mm / 'cls2.j').write_text(redirect((mm / 'cls.j').read_text()))
    r = subprocess.run([k, 'asm', str(mm / 'cls2.j'), '-o', str(h / (cls + '.class'))], capture_output=True, text=True)
    if r.returncode: raise SystemExit(r.stderr[-500:])
    shutil.copy(paths.ROOT / 'tools' / 'dev' / 'T' / 'T.class', h / 'T.class')
    package.package(b, classes=h)
    out = paths.WORK / 'np' / 'stg' / tag
    headless.run_script(stage(paths.ROOT / 'dist' / (b + '.jar'), tag), size, steps, out)
    return (out / 'driver.log').read_text()
a = build('trc_ctl', False); n = build('trc_new', True) if len(sys.argv) < 5 else ''
open(paths.WORK / 'np' / 'trace_ctl.txt', 'w').write(a); open(paths.WORK / 'np' / 'trace_new.txt', 'w').write(n)
print(len(a.split('\n')), len(n.split('\n')))
