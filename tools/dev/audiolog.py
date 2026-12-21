"""Build an instrumented copy of FreeJ2ME's PlatformPlayer that logs AUDIO_* lines to stderr.

Output: work/audiolog/org/recompile/mobile/PlatformPlayer.class (put the directory first on the class path).
Events: AUDIO_NEW <content type> <bytes available>, AUDIO_START/STOP/CLOSE <content type>.
"""
import re, subprocess, sys, zipfile
sys.path.insert(0, 'tools')
from ssasr_tools import paths, toolchain, emu

OUT = paths.WORK / 'audiolog'
CLS = 'org/recompile/mobile/PlatformPlayer'


def build() -> 'Path':
    OUT.mkdir(parents=True, exist_ok=True)
    cls = OUT / (CLS + '.class')
    if cls.exists():
        return OUT
    work = OUT / 'src'; work.mkdir(exist_ok=True)
    with zipfile.ZipFile(emu.emulator_jar()) as z:
        (work / 'PlatformPlayer.class').write_bytes(z.read(CLS + '.class'))
    k = toolchain.find_krak2()
    subprocess.run([k, 'dis', str(work / 'PlatformPlayer.class'), '-o', str(work / 'pp.j')], check=True, capture_output=True)
    lines = (work / 'pp.j').read_text().split('\n')
    out, cur = [], None
    P = "getstatic Field java/lang/System err Ljava/io/PrintStream;"
    for ln in lines:
        m = re.match(r"\.method (?:\w+ )*?(<init>|start|stop|close) : (\S+)", ln)
        if m:
            cur = (m.group(1), m.group(2))
        out.append(ln)
        if cur and ln.strip().startswith('.code stack'):
            out[-1] = re.sub(r"stack (\d+)", lambda mm: "stack %d" % max(int(mm.group(1)), 5), ln)
            name, desc = cur
            if name == '<init>' and desc == '(Ljava/io/InputStream;Ljava/lang/String;)V':
                out += [P, 'ldc "AUDIO_NEW"', 'invokevirtual Method java/io/PrintStream println (Ljava/lang/String;)V',
                        P, 'aload_2', 'invokevirtual Method java/io/PrintStream println (Ljava/lang/String;)V',
                        P, 'aload_1', 'invokevirtual Method java/io/InputStream available ()I',
                        'invokevirtual Method java/io/PrintStream println (I)V']
            elif name in ('start', 'stop', 'close') and desc == '()V':
                out += [P, 'ldc "AUDIO_%s"' % name.upper(), 'invokevirtual Method java/io/PrintStream println (Ljava/lang/String;)V',
                        P, 'aload_0', 'getfield Field org/recompile/mobile/PlatformPlayer contentType Ljava/lang/String;',
                        'invokevirtual Method java/io/PrintStream println (Ljava/lang/String;)V']
            cur = None
    (work / 'pp2.j').write_text('\n'.join(out))
    cls.parent.mkdir(parents=True, exist_ok=True)
    subprocess.run([k, 'asm', str(work / 'pp2.j'), '-o', str(cls)], check=True, capture_output=True)
    return OUT


if __name__ == '__main__':
    print(build())
