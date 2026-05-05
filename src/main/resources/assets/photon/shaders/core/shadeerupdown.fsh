#version 150
uniform float GameTime;
uniform float BoundsRadius;

uniform vec3 ColorCore;
uniform vec3 ColorFire;
uniform vec3 ColorSmoke;

uniform float FrontMax;
uniform float RingWidth;
uniform float RingSharp;

uniform float FireNoiseScale;
uniform float FireNoiseAmp;
uniform float SmokeAmp;
uniform float FadeOut;

in vec3 vPosLocal;
in float vProg;

out vec4 fragColor;

float hash13(vec3 p){ return fract(sin(dot(p, vec3(127.1,311.7,74.7))) * 43758.5453123); }
float noise3(vec3 p){
vec3 i = floor(p), f = fract(p);
float n000 = hash13(i + vec3(0,0,0));
float n100 = hash13(i + vec3(1,0,0));
float n010 = hash13(i + vec3(0,1,0));
float n110 = hash13(i + vec3(1,1,0));
float n001 = hash13(i + vec3(0,0,1));
float n101 = hash13(i + vec3(1,0,1));
float n011 = hash13(i + vec3(0,1,1));
float n111 = hash13(i + vec3(1,1,1));
vec3 u = smoothstep(vec3(0.0), vec3(1.0), f);
float x00 = mix(n000, n100, u.x);
float x10 = mix(n010, n110, u.x);
float x01 = mix(n001, n101, u.x);
float x11 = mix(n011, n111, u.x);
float y0 = mix(x00, x10, u.y);
float y1 = mix(x01, x11, u.y);
return mix(y0, y1, u.z);
}

void main(){
float r = length(vPosLocal) / max(0.0001, BoundsRadius);
float front = vProg * FrontMax;
float w = max(0.001, RingWidth * (0.7 + 0.3*(1.0 - vProg)));
float d = (r - front) / w;
float ring = exp(-abs(d) * RingSharp);
float t = GameTime;
float fireN = noise3(vPosLocal * FireNoiseScale + vec3(t*0.7, t*0.5, t*0.9));
float fire = ring * (1.0 + (fireN - 0.5) * FireNoiseAmp);

float core  = exp(-r * 8.0) * (1.0 - vProg);
float smokeBand = smoothstep(front - w*2.0, front + w*1.5, r) * (1.0 - smoothstep(front + w*1.5, front + w*7.0, r));
float smoke = smokeBand * SmokeAmp * (0.4 + 0.6*(1.0 - vProg));

vec3 color = ColorFire * fire + ColorCore * core + ColorSmoke * smoke;
float alpha = clamp(fire * 0.8 + core * 0.6 + smoke * 0.3, 0.0, 1.0) * (1.0 - FadeOut);

fragColor = vec4(color, alpha);
}