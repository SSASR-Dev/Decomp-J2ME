"""usage: patchswap.py <code build key> <target key> field=0|1 ...  -> dist/<target>.jar with <code> classes (config patched) + target resources"""
import sys,re,zipfile,subprocess,os,shutil
sys.path.insert(0,'tools')
from ssasr_tools import paths, classfile, toolchain
code_k,tgt_k=sys.argv[1],sys.argv[2]
patches=dict(a.split('=') for a in sys.argv[3:])
src=next(x for x in paths.list_builds() if code_k in x); tgt=next(x for x in paths.list_builds() if tgt_k in x)
zs=zipfile.ZipFile(paths.jar_path(src)); zt=zipfile.ZipFile(paths.jar_path(tgt))
cfg=None
for n in zs.namelist():
    if n.endswith('.class'):
        ci=classfile.parse(zs.read(n))
        if len(ci.fields)>=150 and len(ci.methods)<=3: cfg=ci.name
work=paths.WORK/'np'/'patch'; shutil.rmtree(work,ignore_errors=True); work.mkdir(parents=True)
(work/(cfg+'.class')).write_bytes(zs.read(cfg+'.class'))
k=toolchain.find_krak2()
subprocess.run([k,'dis',str(work/(cfg+'.class')),'-o',str(work/'cfg.j')],check=True)
lines=open(work/'cfg.j').read().split('\n')
done=[]
for i,l in enumerate(lines):
    m=re.search(r'putstatic Field %s (\w+) Z'%cfg,l)
    if m and m.group(1) in patches:
        j=i-1
        while not re.search(r'iconst_[01]',lines[j]): j-=1
        lines[j]=re.sub(r'iconst_[01]','iconst_%s'%patches[m.group(1)],lines[j]); done.append(m.group(1))
print('patched',done)
open(work/'cfg2.j','w').write('\n'.join(lines))
subprocess.run([k,'asm',str(work/'cfg2.j'),'-o',str(work/'out.jar')],check=True)
newcls=zipfile.ZipFile(work/'out.jar').read(cfg+'.class')
out=paths.ROOT/'dist'/(tgt+'.jar')
with zipfile.ZipFile(out,'w',zipfile.ZIP_DEFLATED) as zo:
    for n in zt.namelist():
        if not n.endswith('/') and not n.endswith('.class'): zo.writestr(n,zt.read(n))
    for n in zs.namelist():
        if n.endswith('.class'): zo.writestr(n, newcls if n==cfg+'.class' else zs.read(n))
print('wrote',out.name)
