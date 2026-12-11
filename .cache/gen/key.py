from PIL import Image, ImageFilter
import numpy as np, sys
src=np.asarray(Image.open('hand_c.png').convert('RGB')).astype(np.float32)
r,g,b=src[...,0],src[...,1],src[...,2]
mrb=np.maximum(r,b)
gd=g-mrb
ag=np.clip((95-gd)/(95-35),0,1)
ms=(np.minimum(r,b)-g)/np.maximum(mrb,1)
darkmag=(mrb<70)&(g<0.45*mrb)&(mrb>6)
am=np.clip((0.30-ms)/(0.30-0.06),0,1)
am=np.where(darkmag,0,am)
a=np.minimum(ag,am)
phone=(ms>0.15)|darkmag
# phone rim: inside the phone rect (+4 px) only skin coloured pixels stay
H,W=a.shape
yy,xx=np.mgrid[0:H,0:W]
inrect=(xx>=273)&(xx<=475)&(yy>=227)&(yy<=717)
skin=(r>g*1.02)&(r>b*1.1)&(r>45)
a=np.where(inrect&~skin,np.minimum(a,0.0),a)
# despill: skin never has more green than red, nor more blue than green
out=src.copy()
g2=np.minimum(g,r*0.97)
g2=np.where(g>r*0.97,g2,g)
out[...,1]=g2
out[...,2]=np.minimum(b,np.maximum(g2*1.02,b*0.0+g2))
A=Image.fromarray((a*255).astype(np.uint8)).filter(ImageFilter.MinFilter(3)).filter(ImageFilter.GaussianBlur(0.7))
a2=np.minimum(np.asarray(A).astype(np.float32)/255,a)
fade=np.clip((H-1-np.arange(H))/70.0,0,1)[:,None]
a2=a2*fade
lum=mrb
ref=np.percentile(lum[phone],95)
shade=np.where(phone,np.clip(lum/ref,0,1),1.0)
shade=np.asarray(Image.fromarray((shade*255).astype(np.uint8)).filter(ImageFilter.GaussianBlur(1.5))).astype(np.float32)/255
x0,x1,y0,y1=204,716,219,H
rgba=np.dstack([out,a2*255]).clip(0,255).astype(np.uint8)[y0:y1,x0:x1]
Image.fromarray(rgba,'RGBA').save('hand_rgba.png',optimize=True)
Image.fromarray((shade*255).astype(np.uint8)[y0:y1,x0:x1],'L').save('hand_shade.png',optimize=True)
bg=np.zeros_like(rgba[...,:3],dtype=np.float32)+np.array([30,36,40])
al=rgba[...,3:4]/255
Image.fromarray((rgba[...,:3]*al+bg*(1-al)).astype(np.uint8)).save('hand_prev.png')
