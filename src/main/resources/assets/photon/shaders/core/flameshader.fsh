#version 150
in vec2 vUV;
out vec4 fragColor;

uniform float GameTime;

uniform vec3 Color1;
uniform vec3 Color2;
uniform vec3 Color3;
uniform vec3 Color4;

uniform float Bloom1;
uniform float Bloom2;
uniform float Bloom3;
uniform float Bloom4;

uniform float NoiseScale;
uniform float NoiseSpeed;
uniform float DistortionStrength;
uniform float DistortionSpeed;

uniform sampler2D SamplerCurve;
uniform sampler2D SamplerGradient;
uniform float UseCurve; // 0/1
uniform float UseGradient; // 0/1

// Новые
uniform float MoveAngle; // градусы, 0=вправо, 90=вверх
uniform float MoveSpeed; // скорость скролла (UV/сек)
uniform vec2 MoveOrigin; // 0..1
uniform float UseSweep; // 0/1 — включить волну от точки
uniform float SweepWidth; // ширина мягкого фронта (0..1)
uniform float UseTarget; // 0/1 — брать направление на цель
uniform vec2 MoveTarget; // 0..1 — цель

float hash(vec2 p){ return fract(sin(dot(p, vec2(127.1,311.7))) * 43758.5453); }

float noise2D(vec2 p){
vec2 i = floor(p);
vec2 f = fract(p);
float a = hash(i);
float b = hash(i + vec2(1.0,0.0));
float c = hash(i + vec2(0.0,1.0));
float d = hash(i + vec2(1.0,1.0));
vec2 u = f * f * (3.0 - 2.0 * f); // сглаживание
return mix(mix(a,b,u.x), mix(c,d,u.x), u.y);
}

float fbm(vec2 p){
float a = 0.5;
float v = 0.0;
mat2 m = mat2(0.8, -0.6, 0.6, 0.8);
for(int i=0;i<5;i++){
v += a * noise2D(p);
p = m * p * 2.02;
a *= 0.5;
}
return v;
}

void main(){
// Направление движения из угла или из цели
float ang = radians(MoveAngle);
vec2 dir = vec2(cos(ang), sin(ang));
if (UseTarget > 0.5) {
vec2 d = MoveTarget - MoveOrigin;
float L = max(length(d), 1e-6);
dir = d / L;
}
// Базовые координаты нойза + скролл по dir
vec2 p = vUV * NoiseScale;
float tMove = GameTime * MoveSpeed;
p += dir * tMove; // простой скролл узора

// Доменный варп (как было)
float tD = GameTime * (DistortionSpeed * 0.05);
vec2 warp = vec2(
    fbm(p + vec2( 1.7, 9.2) + tD),
    fbm(p + vec2(-8.3, 2.1) - tD)
);
float dAmp = DistortionStrength * 0.01;
p += warp * (dAmp * 2.0);

// Основной огонь
float tN = GameTime * (NoiseSpeed * 0.005);
float n = fbm(p + vec2(tN, -tN*0.6));
n = clamp(n, 0.0, 1.0);

if (UseCurve > 0.5) {
    n = texture(SamplerCurve, vec2(n, 0.5)).r;
    n = clamp(n, 0.0, 1.0);
}

vec3 col;
if (UseGradient > 0.5){
    col = texture(SamplerGradient, vec2(n, 0.5)).rgb;
} else {
    float a = smoothstep(0.00, 0.33, n);
    float b = smoothstep(0.33, 0.66, n);
    vec3 c12 = mix(Color1, Color2, a);
    vec3 c34 = mix(Color3, Color4, smoothstep(0.66, 1.00, n));
    col = mix(c12, c34, b);
}

float gain = Bloom1 + Bloom2*n + Bloom3*(n*n) + Bloom4*(n*n*n);

// Маска "волна от точки" (если включено)
float mask = 1.0;
if (UseSweep > 0.5) {
    float along = dot(vUV - MoveOrigin, dir);  // проекция на ось
    float front = tMove;                       // позиция фронта
    mask = smoothstep(front - SweepWidth, front, along);
}

fragColor = vec4(col * gain * mask, 1.0);
}