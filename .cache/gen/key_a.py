from PIL import Image, ImageFilter
import numpy as np
src=np.asarray(Image.open('hand_a.png').convert('RGB')).astype(np.float32)
H,W,_=src.shape
r,g,b=src[...,0],src[...,1],src[...,2]
mrb=np.maximum(r,b)
gd=g-mrb
ag=np.clip((90-gd)/(90-30),0,1)
ms=(np.minimum(r,b)-g)/np.maximum(mrb,1)
darkmag=(mrb<70)&(g<0.45*mrb)&(mrb>6)&(b>0.22*r)
am=np.clip((0.28-ms)/(0.28-0.06),0,1)
yy,xx=np.mgrid[0:H,0:W]
inrect=(xx>=468)&(xx<=680)&(yy>=102)&(yy<=575)
am=np.where(darkmag&inrect,0,am)
a=np.minimum(ag,am)
skin=(r>g*1.02)&(r>b*1.1)&(r>40)
phonek=(ms>0.15)|darkmag
from PIL import ImageFilter as IF
pk=np.asarray(Image.fromarray((phonek&inrect).astype(np.uint8)*255).filter(IF.MaxFilter(3)))>0
a=np.where(pk&~skin,0,a)
# spill: where green exceeds what skin would have, rebuild colour from red with skin chroma
skinc=np.array([0.62,0.45,0.36])  # rgb ratios normalised to r=1 below
ratio_g=0.70; ratio_b=0.55
spill=np.clip((g-r*0.85)/40.0,0,1)
out=src.copy()
out[...,1]=g*(1-spill)+r*ratio_g*spill
out[...,2]=b*(1-spill)+r*ratio_b*spill
out[...,1]=np.minimum(out[...,1],r*0.92)
A=Image.fromarray((a*255).astype(np.uint8)).filter(ImageFilter.MinFilter(3)).filter(ImageFilter.GaussianBlur(0.7))
a2=np.minimum(np.asarray(A).astype(np.float32)/255,a)
# premultiply-friendly: colour bleed outward to avoid dark fringes under linear filtering
x0,x1,y0,y1=400,W,90,H
rgba=np.dstack([out,a2*255]).clip(0,255).astype(np.uint8)[y0:y1,x0:x1]
im=Image.fromarray(rgba,'RGBA')
# bleed colours into transparent area
rgb=Image.fromarray(rgba[...,:3]); m=Image.fromarray((rgba[...,3]>8).astype(np.uint8)*255)
acc=np.asarray(rgb).astype(np.float32); mk=np.asarray(m)>0
for i in range(6):
    blurred=np.asarray(Image.fromarray(np.where(mk[...,None],acc,0).astype(np.uint8)).filter(ImageFilter.BoxBlur(2))).astype(np.float32)
    cnt=np.asarray(Image.fromarray((mk*255).astype(np.uint8)).filter(ImageFilter.BoxBlur(2))).astype(np.float32)/255
    fill=blurred/np.maximum(cnt[...,None],1e-3)
    newmk=cnt>0.01
    acc=np.where(mk[...,None],acc,np.where(newmk[...,None],fill,acc))
    mk=mk|newmk
rgba[...,:3]=acc.clip(0,255).astype(np.uint8)
Image.fromarray(rgba,'RGBA').save('hand_rgba.png',optimize=True)
print('crop',x0,y0,x1-x0,y1-y0,'phone',(472-x0),(106-y0),(676-x0),(571-y0))
bg=np.zeros_like(rgba[...,:3],dtype=np.float32)+np.array([30,36,40])
al=rgba[...,3:4]/255
Image.fromarray((rgba[...,:3]*al+bg*(1-al)).astype(np.uint8)).save('hand_prev.png')
